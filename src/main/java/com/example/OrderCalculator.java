package com.example;

public class OrderCalculator {

    public double calculateTotal(double price, int quantity, double discountPercent) {
        if (price < 0 || quantity < 0) {
            throw new IllegalArgumentException("Price and quantity must be non-negative");
        }
        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100");
        }

        double subtotal = price * quantity;
        return subtotal - (subtotal * discountPercent / 100.0);
    }

    public boolean isEligibleForFreeShipping(double totalAmount) {
        return totalAmount >= 100.0;
    }
}