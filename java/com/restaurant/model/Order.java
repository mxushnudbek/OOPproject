package com.restaurant.model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private int orderId;
    private Branch branch;
    private DiningTable table;
    private List<Meal> meals = new ArrayList<>();

    private String status;
    private double manualTotal;

    public Order(int orderId, Branch branch, DiningTable table) {
        this.orderId = orderId;
        this.branch = branch;
        this.table = table;
        this.status = "NEW";
        this.manualTotal = 0.0;
    }

    public int getOrderId() {
        return orderId;
    }

    public Branch getBranch() {
        return branch;
    }

    public DiningTable getTable() {
        return table;
    }

    public List<Meal> getMeals() {
        return meals;
    }

    public void addMeal(Meal meal) {
        meals.add(meal);
        manualTotal = getTotal();
    }

    public double getTotal() {
        double total = 0;
        for (Meal meal : meals) {
            total += meal.getTotal();
        }
        return total;
    }

    public String getItemsText() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < meals.size(); i++) {
            sb.append(meals.get(i).toString());
            if (i < meals.size() - 1) {
                sb.append(" || ");
            }
        }

        return sb.toString();
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getManualTotal() {
        return manualTotal;
    }

    public void setManualTotal(double manualTotal) {
        this.manualTotal = manualTotal;
    }

    @Override
    public String toString() {
        return "Order ID: " + orderId +
                " | Branch: " + branch.getName() +
                " | Table: " + table.getTableId() +
                " | Total: $" + getTotal();
    }
}