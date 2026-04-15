package com.restaurant.service;

import com.restaurant.data.DataStore;
import com.restaurant.model.Bill;
import com.restaurant.model.Order;
import com.restaurant.model.Payment;

public class BillingService {

    public void generateBill(int orderId) {
        Order selectedOrder = null;

        for (Order order : DataStore.orders) {
            if (order.getOrderId() == orderId) {
                selectedOrder = order;
                break;
            }
        }

        if (selectedOrder == null) {
            System.out.println("❌ Order not found.");
            return;
        }

        for (Bill bill : DataStore.bills) {
            if (bill.getOrder().getOrderId() == orderId) {
                System.out.println("❌ Bill already exists for this order.");
                System.out.println(bill);
                return;
            }
        }

        int billId = DataStore.bills.size() + 1;
        Bill bill = new Bill(billId, selectedOrder);
        DataStore.bills.add(bill);

        System.out.println("✅ Bill generated successfully.");
        System.out.println(bill);
    }

    public void showBills() {
        if (DataStore.bills.isEmpty()) {
            System.out.println("No bills found.");
            return;
        }

        System.out.println("\n💵 BILLS:");
        for (Bill bill : DataStore.bills) {
            System.out.println(bill);
        }
    }

    public void makePayment(int billId, String method) {
        for (Bill bill : DataStore.bills) {
            if (bill.getBillId() == billId) {
                bill.setPaid(true);

                // update order status
                bill.getOrder().setStatus("PAID");

                // free the table
                bill.getOrder().getTable().setOccupied(false);

                System.out.println("Payment successful using " + method);
                return;
            }
        }

        System.out.println("Bill not found.");
    }
}