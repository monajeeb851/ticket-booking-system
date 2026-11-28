
package edu.course.booking;

public class BookingManager {

    private final IPaymentGateway paymentGateway;
    private final INotificationService notificationService;
    private final IEventRepository eventRepository;

    public BookingManager(
        IPaymentGateway paymentGateway,
        INotificationService notificationService,
        IEventRepository eventRepository
    ) {
        this.paymentGateway = paymentGateway;
        this.notificationService = notificationService;
        this.eventRepository = eventRepository;
    }

    public BookingResult processBooking(BookingRequest request) {

        if (
            request == null ||
            request.customerId() == null ||
            request.customerId().isBlank() ||
            request.eventId() == null ||
            request.eventId().isBlank() ||
            request.ticketQuantity() < 1 ||
            request.ticketQuantity() > 5 ||
            request.pricePerTicketInCents() <= 0
        ) {
            return new BookingResult(
                BookingResult.Status.INVALID_REQUEST,
                null
            );
        }

        throw new UnsupportedOperationException(
            "Booking workflow not implemented yet"
        );
    }
}
