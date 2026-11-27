package edu.course.booking;

/**
 * Indicates that a payment could not be completed.
 */
public class PaymentFailedException extends Exception {

    public PaymentFailedException(String message) {
        super(message);
    }

}
