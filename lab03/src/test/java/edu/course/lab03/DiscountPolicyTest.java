package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DiscountPolicyTest {
    @Test void noDiscountReturnsOriginalPrice() {
        assertEquals(100.0, new PriceCalculator(new NoDiscount()).calculate(100), 1e-9);
    }
    @Test void percentDiscountReducesPrice() {
        assertEquals(80.0, new PriceCalculator(new PercentDiscount(20)).calculate(100), 1e-9);
    }
    @Test void calculatorAcceptsDifferentPolicies() {
        assertEquals(100, new PriceCalculator(new NoDiscount()).calculate(100), 1e-9);
        assertEquals(90, new PriceCalculator(new PercentDiscount(10)).calculate(100), 1e-9);
    }
    @Test void rejectsInvalidPercentAndPrice() {
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(-1));
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(101));
        assertThrows(IllegalArgumentException.class, () -> new PriceCalculator(new NoDiscount()).calculate(-1));
    }
}