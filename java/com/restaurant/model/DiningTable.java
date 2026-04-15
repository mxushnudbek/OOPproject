package com.restaurant.model;

import java.util.ArrayList;
import java.util.List;

public class DiningTable {
    private int tableId;
    private int capacity;
    private boolean reserved;
    private boolean occupied;
    private String type;

    private List<Integer> seats = new ArrayList<>();

    public DiningTable(int tableId, int capacity, String type) {
        this.tableId = tableId;
        this.capacity = capacity;
        this.type = type;
        this.reserved = false;
        this.occupied = false;

        for (int i = 1; i <= capacity; i++) {
            seats.add(i);
        }
    }

    public int getTableId() {
        return tableId;
    }

    public void setTableId(int tableId) {
        this.tableId = tableId;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
        seats.clear();
        for (int i = 1; i <= capacity; i++) {
            seats.add(i);
        }
    }

    public boolean isReserved() {
        return reserved;
    }

    public void setReserved(boolean reserved) {
        this.reserved = reserved;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    public String getType() {
        return type;
    }

    public List<Integer> getSeats() {
        return seats;
    }

    @Override
    public String toString() {
        return "Table " + tableId +
                " | Capacity: " + capacity +
                " | Type: " + type +
                " | Reserved: " + reserved +
                " | Occupied: " + occupied;
    }
}