package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class OrderCalculatorTest {

    private OrderCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new OrderCalculator();
    }

    @ParameterizedTest(name = "price={0}, qty={1}, discount={2}% -> expected={3}")
    @CsvSource({
            "50.0, 2, 0.0, 100.0",
            "100.0, 1, 10.0, 90.0",
            "25.0, 4, 20.0, 80.0",
            "10.0, 3, 50.0, 15.0"
    })
    void calculateTotal_withVariousInputs_returnsExpectedTotal(
            double price, int quantity, double discount, double expected) {
        double actual = calculator.calculateTotal(price, quantity, discount);
        assertEquals(expected, actual, 0.0001);
    }

    @Test
    void calculateTotal_negativePrice_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateTotal(-10.0, 1, 0.0));
    }

    @Test
    void isEligibleForFreeShipping_thresholdCheck_returnsExpectedResult() {
        assertFalse(calculator.isEligibleForFreeShipping(99.99));
        assertTrue(calculator.isEligibleForFreeShipping(100.0));
        assertTrue(calculator.isEligibleForFreeShipping(150.0));
    }
}