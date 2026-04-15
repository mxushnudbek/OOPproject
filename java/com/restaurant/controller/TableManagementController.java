package com.restaurant.controller;

import com.restaurant.data.DataStore;
import com.restaurant.model.DiningTable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class TableManagementController {

    @FXML
    private TableView<DiningTable> tableView;

    @FXML
    private TableColumn<DiningTable, Integer> idColumn;

    @FXML
    private TableColumn<DiningTable, Integer> capacityColumn;

    @FXML
    private TableColumn<DiningTable, Boolean> reservedColumn;

    @FXML
    private TableColumn<DiningTable, Boolean> occupiedColumn;

    @FXML
    private TextField tableIdField;

    @FXML
    private TextField capacityField;

    private ObservableList<DiningTable> tableList;

    @FXML
    public void initialize() {
        DataStore.loadSampleData();

        idColumn.setCellValueFactory(new PropertyValueFactory<>("tableId"));
        capacityColumn.setCellValueFactory(new PropertyValueFactory<>("capacity"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<>("type"));
        reservedColumn.setCellValueFactory(new PropertyValueFactory<>("reserved"));
        occupiedColumn.setCellValueFactory(new PropertyValueFactory<>("occupied"));

        tableList = FXCollections.observableArrayList(DataStore.tables);
        tableView.setItems(tableList);

        tableView.setOnMouseClicked(event -> {
            DiningTable selectedTable = tableView.getSelectionModel().getSelectedItem();

            if (selectedTable != null) {
                tableIdField.setText(String.valueOf(selectedTable.getTableId()));
                capacityField.setText(String.valueOf(selectedTable.getCapacity()));
            }
        });
    }

    @FXML
    private void handleAddTable() {
        try {
            if (tableIdField.getText().isEmpty() || capacityField.getText().isEmpty()) {
                System.out.println("Please fill in both fields.");
                return;
            }

            int tableId = Integer.parseInt(tableIdField.getText());
            int capacity = Integer.parseInt(capacityField.getText());

            DiningTable newTable = new DiningTable(tableId, capacity, "Regular");
            DataStore.tables.add(newTable);

            refreshTableData();

            tableIdField.clear();
            capacityField.clear();

            System.out.println("Table added successfully.");

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numbers only.");
        }
    }

    @FXML
    private void handleUpdateTable() {
        DiningTable selectedTable = tableView.getSelectionModel().getSelectedItem();

        if (selectedTable == null) {
            System.out.println("Please select a table first.");
            return;
        }

        if (tableIdField.getText().isEmpty() || capacityField.getText().isEmpty()) {
            System.out.println("Please fill in both Table ID and Capacity.");
            return;
        }

        try {
            int newTableId = Integer.parseInt(tableIdField.getText());
            int newCapacity = Integer.parseInt(capacityField.getText());

            selectedTable.setTableId(newTableId);
            selectedTable.setCapacity(newCapacity);

            refreshTableData();

            tableIdField.clear();
            capacityField.clear();

            System.out.println("Table updated successfully.");

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numbers only.");
        }
    }

    @FXML
    private void handleDeleteTable() {
        DiningTable selectedTable = tableView.getSelectionModel().getSelectedItem();

        if (selectedTable != null) {
            DataStore.tables.remove(selectedTable);
            refreshTableData();
            tableIdField.clear();
            capacityField.clear();
            System.out.println("Table deleted successfully.");
        } else {
            System.out.println("Please select a table first.");
        }
    }
    @FXML
    private TableColumn<DiningTable, String> typeColumn;

    @FXML
    private void handleRefresh() {
        refreshTableData();
        System.out.println("Table refreshed.");
    }

    private void refreshTableData() {
        tableList = FXCollections.observableArrayList(DataStore.tables);
        tableView.setItems(tableList);
        tableView.refresh();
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