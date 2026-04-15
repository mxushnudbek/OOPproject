package com.restaurant.model;

public class Bill {
    private int billId;
    private Order order;
    private double totalAmount;
    private boolean paid;

    public Bill(int billId, Order order) {
        this.billId = billId;
        this.order = order;
        this.totalAmount = order.getManualTotal();
        this.paid = false;
    }

    public int getBillId() {
        return billId;
    }

    public Order getOrder() {
        return order;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    @Override
    public String toString() {
        return "Bill ID: " + billId +
                " | Order ID: " + order.getOrderId() +
                " | Total: $" + totalAmount +
                " | Paid: " + (paid ? "Yes" : "No");
    }
}