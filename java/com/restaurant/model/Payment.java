package com.restaurant.model;

public class Payment {
    private int paymentId;
    private double amount;
    private String method;

    public Payment(int paymentId, double amount, String method) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.method = method;
    }

    @Override
    public String toString() {
        return "Payment ID: " + paymentId +
                " | Amount: $" + amount +
                " | Method: " + method;
    }
}