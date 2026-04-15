package com.restaurant.model;

public class MealItem {
    private MenuItem menuItem;
    private int quantity;

    public MealItem(MenuItem menuItem, int quantity) {
        this.menuItem = menuItem;
        this.quantity = quantity;
    }

    public double getTotal() {
        return menuItem.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return menuItem.getName() + " x" + quantity + " = $" + getTotal();
    }
}