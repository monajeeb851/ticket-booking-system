
package edu.course.booking;

public class BookingManager {

    private final IPaymentGateway paymentGateway;
    private final INotificationService notificationService;
    private final IEventRepository eventRepository;
    private final DiscountCalculator discountCalculator = new DiscountCalculator();
       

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

    if (isInvalid(request)) {
        return new BookingResult(
            BookingResult.Status.INVALID_REQUEST,
            null
        );
    }

    if (eventRepository.isSoldOut(request.eventId())) {
        return new BookingResult(
            BookingResult.Status.SOLD_OUT,
            null
        );
    }

    long totalAmountInCents =
    calculateFinalAmount(request);

    try {

        String transactionId =
            paymentGateway.processPayment(
                request.customerId(),
                totalAmountInCents
            );

        return completeBooking(request, totalAmountInCents, transactionId);

        } catch (PaymentFailedException e) {
            return new BookingResult(
                BookingResult.Status.PAYMENT_FAILED,
                null
            );
        }
}

    private long calculateFinalAmount(
            BookingRequest request
    ) {

        long subtotalInCents =
            (long) request.ticketQuantity()
            * request.pricePerTicketInCents();

        int discountPercentage =
            discountCalculator.calculateDiscount(
                request.customerType(),
                request.totalOrdersInLastYear(),
                request.subscribedToNewsletter()
            );

        long discountInCents =
            subtotalInCents * discountPercentage / 100L;

        return subtotalInCents - discountInCents;
    }

    private BookingResult completeBooking(BookingRequest request, long totalAmountInCents, String transactionId) {
        Booking booking = new Booking(
            request,
            totalAmountInCents,
            transactionId
        );

        eventRepository.saveBooking(booking);

        notificationService.sendConfirmation(booking);

        return new BookingResult(
            BookingResult.Status.SUCCESS,
            transactionId
        );
    }


    private boolean isInvalid(BookingRequest request) {

        return request == null ||
            isMissing(request.customerId()) ||
            isMissing(request.eventId()) ||
            request.ticketQuantity() < 1 ||
            request.ticketQuantity() > 5 ||
            request.pricePerTicketInCents() <= 0 ||
            request.customerType() == null ||
            request.totalOrdersInLastYear() < 0 ||
            (request.customerType() == CustomerType.NEW && request.totalOrdersInLastYear() >= 10);
    }

    private boolean isMissing(String value) {

        return value == null || value.isBlank();
    }
}
