package edu.course.booking;

public class BookingManager {

    private final IPaymentGateway paymentGateway;

    private final INotificationService notificationService;

    private final IEventRepository eventRepository;

    public BookingManager(
            IPaymentGateway paymentGateway,
            INotificationService notificationService,
            IEventRepository eventRepository) {
        this.paymentGateway = paymentGateway;
        this.notificationService = notificationService;
        this.eventRepository = eventRepository;
    }

    public BookingResult processBooking(
            BookingRequest request) {
        throw new UnsupportedOperationException(
                "Booking workflow not implemented yet");
    }

}