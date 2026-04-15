package com.restaurant.model;

public class Reservation {
    private int reservationId;
    private Customer customer;
    private DiningTable table;
    private int numberOfPeople;
    private String reservationTime;
    private String status;

    public Reservation(int reservationId, Customer customer, DiningTable table, int numberOfPeople, String reservationTime, String status) {
        this.reservationId = reservationId;
        this.customer = customer;
        this.table = table;
        this.numberOfPeople = numberOfPeople;
        this.reservationTime = reservationTime;
        this.status = status;
    }

    public int getReservationId() {
        return reservationId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public DiningTable getTable() {
        return table;
    }

    public int getNumberOfPeople() {
        return numberOfPeople;
    }

    public String getReservationTime() {
        return reservationTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Reservation ID: " + reservationId +
                " | Customer: " + customer.getName() +
                " | Table: " + table.getTableId() +
                " | People: " + numberOfPeople +
                " | Time: " + reservationTime +
                " | Status: " + status;
    }
}