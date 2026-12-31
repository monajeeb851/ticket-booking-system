package edu.course.booking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DiscountCalculatorFocusedTest {
    private final DiscountCalculator calculator = new DiscountCalculator();

    @Test
    void shouldRejectNegativeOrderCount() {
        assertThrows(IllegalArgumentException.class,
            () -> calculator.calculateDiscount(CustomerType.REGULAR, -1, false));
    }

    @Test
    void shouldRejectNullCustomerType() {
        assertThrows(IllegalArgumentException.class,
            () -> calculator.calculateDiscount(null, 0, false));
    }

    @Test
    void shouldRejectNewCustomerWithLoyaltyOrders() {
        assertThrows(IllegalArgumentException.class,
            () -> calculator.calculateDiscount(CustomerType.NEW, 10, false));
    }

    @Test
    void shouldCapDiscountAtFifteenPercent() {
        assertEquals(15, calculator.calculateDiscount(CustomerType.PREMIUM, 11, true));
    }

    @Test
    void shouldAllowExactlyFifteenPercent() {
        assertEquals(15, calculator.calculateDiscount(CustomerType.PREMIUM, 10, false));
    }
}
