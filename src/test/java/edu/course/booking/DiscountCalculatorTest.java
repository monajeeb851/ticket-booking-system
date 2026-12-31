package edu.course.booking;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DiscountCalculatorTest {
    private final DiscountCalculator calculator = new DiscountCalculator();

    @ParameterizedTest(name = "P{index} {0} orders={1} newsletter={2} expected={3}")
    @CsvSource({
            "NEW, 0, false, 5",
            "NEW, 9, true, 7",
            "REGULAR, 9, true, 10",
            "REGULAR, 10, false, 13",
            "PREMIUM, 0, false, 10",
            "PREMIUM, 10, true, 15"
    })
    void shouldCalculateDiscountForFeasiblePairs(
            CustomerType type, int orders, boolean subscribed, int expected) {
        assertEquals(expected,
                calculator.calculateDiscount(type, orders, subscribed));
    }
}