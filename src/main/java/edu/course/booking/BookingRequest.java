package edu.course.booking;

public record BookingRequest(
        String customerName,
        String customerEmail,
        String eventName,
        int numberOfTickets
) {
}