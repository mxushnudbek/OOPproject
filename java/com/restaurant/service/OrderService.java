package com.restaurant.service;

import com.restaurant.data.DataStore;
import com.restaurant.model.*;

import java.util.Scanner;

public class OrderService {

    public void createOrder(Scanner scanner) {

        System.out.print("Enter table ID: ");
        int tableId = scanner.nextInt();

        DiningTable selectedTable = null;

        for (DiningTable table : DataStore.tables) {
            if (table.getTableId() == tableId) {
                selectedTable = table;
                break;
            }
        }

        if (selectedTable == null) {
            System.out.println("❌ Table not found.");
            return;
        }

        int orderId = DataStore.orders.size() + 1;
        Order order = new Order(orderId, DataStore.branches.get(0), selectedTable);

        System.out.print("How many seats/orders? ");
        int seats = scanner.nextInt();

        for (int i = 1; i <= seats; i++) {
            Meal meal = new Meal(i);

            System.out.print("How many items for seat " + i + "? ");
            int itemCount = scanner.nextInt();

            for (int j = 0; j < itemCount; j++) {
                System.out.print("Enter menu item ID: ");
                int itemId = scanner.nextInt();

                MenuItem selectedItem = null;

                for (MenuItem item : DataStore.menuItems) {
                    if (item.getId() == itemId) {
                        selectedItem = item;
                        break;
                    }
                }

                if (selectedItem == null) {
                    System.out.println("❌ Item not found.");
                    continue;
                }

                System.out.print("Enter quantity: ");
                int qty = scanner.nextInt();

                meal.addItem(new MealItem(selectedItem, qty));
            }

            order.addMeal(meal);
        }

        DataStore.orders.add(order);
        selectedTable.setOccupied(true);

        System.out.println("✅ Order created successfully.");
        System.out.println(order);
    }

    public void showOrders() {
        if (DataStore.orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }

        System.out.println("\n📦 ORDERS:");
        for (Order order : DataStore.orders) {
            System.out.println(order);
        }
    }
}