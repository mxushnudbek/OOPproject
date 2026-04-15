package com.restaurant.model;

import java.util.ArrayList;
import java.util.List;

public class MenuSection {
    private int sectionId;
    private String name;
    private List<MenuItem> items = new ArrayList<>();

    public MenuSection(int sectionId, String name) {
        this.sectionId = sectionId;
        this.name = name;
    }

    public int getSectionId() {
        return sectionId;
    }

    public String getName() {
        return name;
    }

    public List<MenuItem> getItems() {
        return items;
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    @Override
    public String toString() {
        return sectionId + " - " + name;
    }
}