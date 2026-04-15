package com.restaurant.model;

import java.util.ArrayList;
import java.util.List;

public class Branch {
    private int branchId;
    private String name;

    private List<MenuItem> menuItems = new ArrayList<>();
    private List<DiningTable> tables = new ArrayList<>();
    private List<MenuSection> sections = new ArrayList<>();

    public Branch(int branchId, String name) {
        this.branchId = branchId;
        this.name = name;
    }

    public int getBranchId() {
        return branchId;
    }

    public String getName() {
        return name;
    }

    public List<MenuItem> getMenuItems() {
        return menuItems;
    }

    public List<DiningTable> getTables() {
        return tables;
    }

    public void addMenuItem(MenuItem item) {
        menuItems.add(item);
    }

    public void addTable(DiningTable table) {
        tables.add(table);
    }
    public List<MenuSection> getSections() {
        return sections;
    }

    public void addSection(MenuSection section) {
        sections.add(section);
    }

    @Override
    public String toString() {
        return branchId + " - " + name;
    }
}