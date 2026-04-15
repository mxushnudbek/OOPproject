package com.restaurant.data;
import com.restaurant.model.Branch;
import com.restaurant.model.Order;

import com.restaurant.model.Customer;
import com.restaurant.model.DiningTable;
import com.restaurant.model.MenuItem;
import com.restaurant.model.Reservation;
import com.restaurant.model.Bill;
import com.restaurant.model.Payment;
import com.restaurant.model.MenuSection;

import java.util.ArrayList;
import java.util.List;

public class DataStore {
    public static List<DiningTable> tables = new ArrayList<>();
    public static List<MenuItem> menuItems = new ArrayList<>();
    public static List<Customer> customers = new ArrayList<>();
    public static List<Reservation> reservations = new ArrayList<>();
    public static List<Order> orders = new ArrayList<>();
    public static List<Bill> bills = new ArrayList<>();
    public static List<Payment> payments = new ArrayList<>();
    public static List<Branch> branches = new ArrayList<>();

    public static void loadSampleData() {

        if (!tables.isEmpty() || !menuItems.isEmpty()) {
            return;
        }
        if (branches.isEmpty()) {
            Branch branch1 = new Branch(1, "Main Branch");
            Branch branch2 = new Branch(2, "City Branch");

            branches.add(branch1);
            branches.add(branch2);
        }

        tables.add(new DiningTable(1, 2, "Regular"));
        tables.add(new DiningTable(2, 4, "Family"));
        tables.add(new DiningTable(3, 6, "VIP"));
        tables.add(new DiningTable(4, 4, "Outdoor"));

        menuItems.add(new MenuItem(1, "Soup", "Hot soup", 5.0));
        menuItems.add(new MenuItem(2, "Salad", "Fresh salad", 6.5));
        menuItems.add(new MenuItem(3, "Burger", "Beef burger", 10.0));
        menuItems.add(new MenuItem(4, "Pasta", "Cream pasta", 12.0));
        menuItems.add(new MenuItem(5, "Cola", "Cold drink", 2.5));

        if (branches.size() >= 2 && tables.size() >= 4 && menuItems.size() >= 5) {
            Branch branch1 = branches.get(0);
            Branch branch2 = branches.get(1);

            // assign tables
            branch1.addTable(tables.get(0));
            branch1.addTable(tables.get(1));

            branch2.addTable(tables.get(2));
            branch2.addTable(tables.get(3));

            // assign menu items
            branch1.addMenuItem(menuItems.get(0));
            branch1.addMenuItem(menuItems.get(1));
            branch1.addMenuItem(menuItems.get(2));

            branch2.addMenuItem(menuItems.get(3));
            branch2.addMenuItem(menuItems.get(4));
        }

        if (branches.size() >= 2 && menuItems.size() >= 5) {
            Branch branch1 = branches.get(0);
            Branch branch2 = branches.get(1);

            // Create common sections
            // Create common sections
            MenuSection fastFood = new MenuSection(1, "Fast Food");
            MenuSection meals = new MenuSection(2, "Meals");
            MenuSection drinks = new MenuSection(3, "Drinks");
            MenuSection salads = new MenuSection(4, "Salads");

// Assign items to sections
            fastFood.addItem(menuItems.get(2)); // Burger

            meals.addItem(menuItems.get(0)); // Soup
            meals.addItem(menuItems.get(3)); // Pasta

            salads.addItem(menuItems.get(1)); // Salad

            drinks.addItem(menuItems.get(4)); // Cola

// Add SAME sections to BOTH branches
            branch1.addSection(fastFood);
            branch1.addSection(meals);
            branch1.addSection(drinks);
            branch1.addSection(salads);

            branch2.addSection(fastFood);
            branch2.addSection(meals);
            branch2.addSection(drinks);
            branch2.addSection(salads);
        }
    }
}