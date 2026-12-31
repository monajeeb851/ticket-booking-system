package edu.course.booking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OmarEncodingTest {

    @Mock
    private IPaymentGateway paymentGateway;

    @Mock
    private INotificationService notificationService;

    @Mock
    private IEventRepository eventRepository;

    private BookingManager bookingManager;

    @BeforeEach
    void setUp() {
        bookingManager = new BookingManager(
                paymentGateway,
                notificationService,
                eventRepository);
    }

    private BookingRequest request(
            CustomerType customerType,
            int totalOrdersInLastYear,
            boolean subscribedToNewsletter) {
        return new BookingRequest(
                "C001",
                "E001",
                2,
                2500,
                customerType,
                totalOrdersInLastYear,
                subscribedToNewsletter);
    }

    @DisplayName("Valid feasible ISP rows (C1/C2/C3, O2/O3 except C1+O3, N1/N2)")
    @ParameterizedTest(name = "type={0}, orders={1}, newsletter={2}")
    @CsvSource({
            "NEW, 0, true",
            "NEW, 9, false",
            "REGULAR, 0, false",
            "REGULAR, 9, true",
            "REGULAR, 10, true",
            "REGULAR, 11, false",
            "PREMIUM, 0, true",
            "PREMIUM, 9, false",
            "PREMIUM, 10, false",
            "PREMIUM, 11, true"
    })
    void validFeasibleIspPartitions(
            CustomerType customerType,
            int totalOrdersInLastYear,
            boolean subscribedToNewsletter) throws PaymentFailedException {

        BookingRequest req = request(customerType, totalOrdersInLastYear, subscribedToNewsletter);

        when(eventRepository.isSoldOut("E001")).thenReturn(false);
        when(paymentGateway.processPayment("C001", 5000L)).thenReturn("TXN-ISP");

        BookingResult result = bookingManager.processBooking(req);

        assertEquals(BookingResult.Status.SUCCESS, result.status());
        assertEquals("TXN-ISP", result.transactionId());

        verify(eventRepository, times(1)).isSoldOut("E001");
        verify(paymentGateway, times(1)).processPayment("C001", 5000L);
        verify(eventRepository, times(1)).saveBooking(new Booking(req, 5000L, "TXN-ISP"));
        verify(notificationService, times(1)).sendConfirmation(new Booking(req, 5000L, "TXN-ISP"));
        verifyNoMoreInteractions(eventRepository, paymentGateway, notificationService);
    }

    @Test
    @DisplayName("C4: null customerType is checked separately")
    void invalidCustomerC4Null() {
        BookingResult result = bookingManager.processBooking(request(null, 0, true));

        assertFailure(BookingResult.Status.INVALID_REQUEST, result);
        verifyNoInteractions(paymentGateway, notificationService, eventRepository);
    }

    @Test
    @DisplayName("O1: negative totalOrdersInLastYear (-1) is checked separately")
    void invalidOrdersO1Negative() {
        BookingResult result = bookingManager.processBooking(request(CustomerType.REGULAR, -1, true));

        assertFailure(BookingResult.Status.INVALID_REQUEST, result);
        verifyNoInteractions(paymentGateway, notificationService, eventRepository);
    }

    @Test
    @DisplayName("Infeasible C1 + O3 + N1 is checked separately")
    void infeasibleC1O3N1() {
        BookingResult result = bookingManager.processBooking(request(CustomerType.NEW, 10, true));

        assertFailure(BookingResult.Status.INVALID_REQUEST, result);
        verifyNoInteractions(paymentGateway, notificationService, eventRepository);
    }

    @Test
    @DisplayName("Infeasible C1 + O3 + N2 is checked separately")
    void infeasibleC1O3N2() {
        BookingResult result = bookingManager.processBooking(request(CustomerType.NEW, 11, false));

        assertFailure(BookingResult.Status.INVALID_REQUEST, result);
        verifyNoInteractions(paymentGateway, notificationService, eventRepository);
    }

    private void assertFailure(BookingResult.Status expectedStatus, BookingResult result) {
        assertEquals(expectedStatus, result.status());
        assertNull(result.transactionId());
    }
}
