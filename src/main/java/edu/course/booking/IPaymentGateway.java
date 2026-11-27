package main.java.edu.course.booking;

public interface IPaymentGateway {

    String processPayment(
            String customerId,
            long amountInCents) throws PaymentFailedException;

}