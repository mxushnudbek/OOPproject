package com.restaurant.controller;

import com.restaurant.data.DataStore;
import com.restaurant.model.Branch;
import com.restaurant.model.DiningTable;
import com.restaurant.model.Meal;
import com.restaurant.model.MealItem;
import com.restaurant.model.MenuItem;
import com.restaurant.model.Order;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class OrderManagementController {

    @FXML
    private TableView<Order> orderTableView;

    @FXML
    private TableColumn<Order, Integer> orderIdColumn;

    @FXML
    private TableColumn<Order, Integer> tableIdColumn;

    @FXML
    private TableColumn<Order, String> itemsColumn;

    @FXML
    private TableColumn<Order, Double> totalColumn;

    @FXML
    private TableColumn<Order, String> statusColumn;

    @FXML
    private ComboBox<Branch> branchComboBox;

    @FXML
    private TextField tableIdField;

    @FXML
    private TextField seatNumberField;

    @FXML
    private ComboBox<MenuItem> menuItemComboBox;

    @FXML
    private TextField quantityField;

    private ObservableList<Order> orderList;

    private Order currentOrder;

    @FXML
    public void initialize() {
        DataStore.loadSampleData();

        branchComboBox.setItems(FXCollections.observableArrayList(DataStore.branches));

        branchComboBox.setOnAction(event -> {
            currentOrder = null;          // very important: reset previous branch order
            loadMenuItems();
            refreshOrderData();
            clearFields();
        });

        orderIdColumn.setCellValueFactory(cellData ->
                new SimpleObjectProperty<>(cellData.getValue().getOrderId()));

        tableIdColumn.setCellValueFactory(cellData ->
                new SimpleObjectProperty<>(cellData.getValue().getTable().getTableId()));

        itemsColumn.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getItemsText()));

        totalColumn.setCellValueFactory(cellData ->
                new SimpleObjectProperty<>(cellData.getValue().getTotal()));

        statusColumn.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getStatus()));

        refreshOrderData();
    }

    private void loadMenuItems() {
        Branch selectedBranch = branchComboBox.getValue();

        if (selectedBranch != null) {
            menuItemComboBox.setItems(FXCollections.observableArrayList(selectedBranch.getMenuItems()));
        } else {
            menuItemComboBox.getItems().clear();
        }
    }

    @FXML
    private void handleAddSeatMeal() {
        try {
            Branch branch = branchComboBox.getValue();

            if (branch == null) {
                System.out.println("Please select a branch first.");
                return;
            }

            if (tableIdField.getText().isEmpty() ||
                    seatNumberField.getText().isEmpty() ||
                    quantityField.getText().isEmpty()) {
                System.out.println("Please fill in Table ID, Seat Number, and Quantity.");
                return;
            }

            MenuItem menuItem = menuItemComboBox.getValue();
            if (menuItem == null) {
                System.out.println("Please select a menu item.");
                return;
            }

            int tableId = Integer.parseInt(tableIdField.getText());
            int seatNumber = Integer.parseInt(seatNumberField.getText());
            int quantity = Integer.parseInt(quantityField.getText());

            DiningTable selectedTable = null;
            for (DiningTable table : branch.getTables()) {
                if (table.getTableId() == tableId) {
                    selectedTable = table;
                    break;
                }
            }

            if (selectedTable == null) {
                System.out.println("Table not found in selected branch.");
                return;
            }

            if (seatNumber < 1 || seatNumber > selectedTable.getCapacity()) {
                System.out.println("Seat number is invalid for this table.");
                return;
            }

            // if there is no active order OR active order belongs to another branch/table, create new one
            if (currentOrder == null ||
                    currentOrder.getBranch().getBranchId() != branch.getBranchId() ||
                    currentOrder.getTable().getTableId() != tableId ||
                    currentOrder.getStatus().equals("COMPLETED") ||
                    currentOrder.getStatus().equals("PAID")) {

                int orderId = DataStore.orders.size() + 1;
                currentOrder = new Order(orderId, branch, selectedTable);
                DataStore.orders.add(currentOrder);
                selectedTable.setOccupied(true);
            }

            Meal targetMeal = null;
            for (Meal meal : currentOrder.getMeals()) {
                if (meal.getSeatNumber() == seatNumber) {
                    targetMeal = meal;
                    break;
                }
            }

            if (targetMeal == null) {
                targetMeal = new Meal(seatNumber);
                currentOrder.addMeal(targetMeal);
            }

            targetMeal.addItem(new MealItem(menuItem, quantity));

            refreshOrderData();
            clearFields();

            System.out.println("Meal added to seat " + seatNumber + " in " + branch.getName());

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numbers.");
        }
    }

    @FXML
    private void handleCompleteOrder() {
        Order selectedOrder = orderTableView.getSelectionModel().getSelectedItem();

        if (selectedOrder == null) {
            System.out.println("Please select an order first.");
            return;
        }

        selectedOrder.setStatus("COMPLETED");

        if (currentOrder != null && currentOrder.getOrderId() == selectedOrder.getOrderId()) {
            currentOrder = null;
        }

        refreshOrderData();
        System.out.println("Order completed.");
    }

    @FXML
    private void handleRefresh() {
        refreshOrderData();
    }

    private void refreshOrderData() {
        Branch selectedBranch = branchComboBox.getValue();

        if (selectedBranch == null) {
            orderList = FXCollections.observableArrayList();
        } else {
            orderList = FXCollections.observableArrayList(
                    DataStore.orders.stream()
                            .filter(order -> order.getBranch().getBranchId() == selectedBranch.getBranchId())
                            .toList()
            );
        }

        orderTableView.setItems(orderList);
        orderTableView.refresh();
    }

    private void clearFields() {
        tableIdField.clear();
        seatNumberField.clear();
        quantityField.clear();
        menuItemComboBox.setValue(null);
    }

    @FXML
    private void handleBack(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/dashboard.fxml"));
            Scene scene = new Scene(loader.load(), 600, 400);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("Dashboard");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}