package edu.course.booking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookingManagerTest {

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

        static Stream<BookingRequest> invalidRequests() {

                return Stream.of(
                                new BookingRequest(null, "E001", 2, 2500),
                                new BookingRequest("", "E001", 2, 2500),
                                new BookingRequest(" ", "E001", 2, 2500),

                                new BookingRequest("C001", null, 2, 2500),
                                new BookingRequest("C001", "", 2, 2500),
                                new BookingRequest("C001", " ", 2, 2500),

                                new BookingRequest("C001", "E001", 0, 2500),
                                new BookingRequest("C001", "E001", -1, 2500),
                                new BookingRequest("C001", "E001", 6, 2500),

                                new BookingRequest("C001", "E001", 2, 0),
                                new BookingRequest("C001", "E001", 2, -1));
        }

        @ParameterizedTest
        @MethodSource("invalidRequests")
        void shouldRejectInvalidRequest(BookingRequest request) {

                BookingResult result = bookingManager.processBooking(request);

                assertFailure(
                                BookingResult.Status.INVALID_REQUEST,
                                result);

                verifyNoInteractions(
                                paymentGateway,
                                notificationService,
                                eventRepository);
        }

        @Test
        void shouldRejectSoldOutEvent() {

                BookingRequest request = new BookingRequest("C001", "E001", 2, 2500);

                when(eventRepository.isSoldOut("E001"))
                                .thenReturn(true);

                BookingResult result = bookingManager.processBooking(request);

                assertFailure(
                                BookingResult.Status.SOLD_OUT,
                                result);

                verify(eventRepository, times(1))
                                .isSoldOut("E001");

                verify(eventRepository, never())
                                .saveBooking(any());

                verifyNoInteractions(
                                paymentGateway,
                                notificationService);
        }

        private void assertFailure(
                        BookingResult.Status expectedStatus,
                        BookingResult result) {
                assertEquals(expectedStatus, result.status());
                assertNull(result.transactionId());
        }
}