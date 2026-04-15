package com.restaurant.model;

import java.util.ArrayList;
import java.util.List;

public class Meal {
    private int seatNumber;
    private List<MealItem> items = new ArrayList<>();

    public Meal(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public List<MealItem> getItems() {
        return items;
    }

    public void addItem(MealItem item) {
        items.add(item);
    }

    public double getTotal() {
        double total = 0;
        for (MealItem item : items) {
            total += item.getTotal();
        }
        return total;
    }

    public String getItemsText() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < items.size(); i++) {
            sb.append(items.get(i).toString());
            if (i < items.size() - 1) {
                sb.append(", ");
            }
        }

        return sb.toString();
    }

    @Override
    public String toString() {
        return "Seat " + seatNumber + " → " + getItemsText() + " | Total: $" + getTotal();
    }
}