package com.restaurant.controller;

import com.restaurant.data.DataStore;
import com.restaurant.model.Branch;
import com.restaurant.model.MenuItem;
import com.restaurant.model.MenuSection;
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
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class MenuManagementController {

    @FXML
    private TableView<MenuItem> menuTableView;

    @FXML
    private TableColumn<MenuItem, Integer> idColumn;

    @FXML
    private TableColumn<MenuItem, String> nameColumn;

    @FXML
    private TableColumn<MenuItem, String> descriptionColumn;

    @FXML
    private TableColumn<MenuItem, Double> priceColumn;

    @FXML
    private ComboBox<Branch> branchComboBox;

    @FXML
    private ComboBox<MenuSection> sectionComboBox;

    @FXML
    private TextField idField;

    @FXML
    private TextField nameField;

    @FXML
    private TextField descriptionField;

    @FXML
    private TextField priceField;

    private ObservableList<MenuItem> menuList;

    @FXML
    public void initialize() {
        DataStore.loadSampleData();

        branchComboBox.setItems(FXCollections.observableArrayList(DataStore.branches));

        branchComboBox.setOnAction(event -> {
            Branch selectedBranch = branchComboBox.getValue();

            if (selectedBranch != null) {
                sectionComboBox.setItems(FXCollections.observableArrayList(selectedBranch.getSections()));
                sectionComboBox.setValue(null);
                refreshMenuData();
            }
        });

        sectionComboBox.setOnAction(event -> refreshMenuData());

        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        descriptionColumn.setCellValueFactory(new PropertyValueFactory<>("description"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));

        menuTableView.setOnMouseClicked(event -> {
            MenuItem selectedItem = menuTableView.getSelectionModel().getSelectedItem();

            if (selectedItem != null) {
                idField.setText(String.valueOf(selectedItem.getId()));
                nameField.setText(selectedItem.getName());
                descriptionField.setText(selectedItem.getDescription());
                priceField.setText(String.valueOf(selectedItem.getPrice()));
            }
        });
    }

    @FXML
    private void handleAddItem() {
        try {
            Branch selectedBranch = branchComboBox.getValue();
            MenuSection selectedSection = sectionComboBox.getValue();

            if (selectedBranch == null || selectedSection == null) {
                System.out.println("Please select branch and section first.");
                return;
            }

            if (idField.getText().isEmpty() || nameField.getText().isEmpty()
                    || descriptionField.getText().isEmpty() || priceField.getText().isEmpty()) {
                System.out.println("Please fill in all fields.");
                return;
            }

            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();
            String description = descriptionField.getText();
            double price = Double.parseDouble(priceField.getText());

            MenuItem newItem = new MenuItem(id, name, description, price);

            DataStore.menuItems.add(newItem);
            selectedBranch.addMenuItem(newItem);
            selectedSection.addItem(newItem);

            refreshMenuData();
            clearFields();

            System.out.println("Menu item added successfully.");

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numeric values for ID and Price.");
        }
    }

    @FXML
    private void handleUpdateItem() {
        MenuItem selectedItem = menuTableView.getSelectionModel().getSelectedItem();

        if (selectedItem == null) {
            System.out.println("Please select an item first.");
            return;
        }

        if (idField.getText().isEmpty() || nameField.getText().isEmpty()
                || descriptionField.getText().isEmpty() || priceField.getText().isEmpty()) {
            System.out.println("Please fill in all fields.");
            return;
        }

        try {
            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();
            String description = descriptionField.getText();
            double price = Double.parseDouble(priceField.getText());

            selectedItem.setId(id);
            selectedItem.setName(name);
            selectedItem.setDescription(description);
            selectedItem.setPrice(price);

            refreshMenuData();
            clearFields();

            System.out.println("Menu item updated successfully.");

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numeric values for ID and Price.");
        }
    }

    @FXML
    private void handleDeleteItem() {
        Branch selectedBranch = branchComboBox.getValue();
        MenuSection selectedSection = sectionComboBox.getValue();
        MenuItem selectedItem = menuTableView.getSelectionModel().getSelectedItem();

        if (selectedBranch == null || selectedSection == null) {
            System.out.println("Please select branch and section first.");
            return;
        }

        if (selectedItem == null) {
            System.out.println("Please select an item first.");
            return;
        }

        DataStore.menuItems.remove(selectedItem);
        selectedBranch.getMenuItems().remove(selectedItem);
        selectedSection.getItems().remove(selectedItem);

        refreshMenuData();
        clearFields();

        System.out.println("Menu item deleted successfully.");
    }

    @FXML
    private void handleRefresh() {
        refreshMenuData();
        System.out.println("Menu refreshed.");
    }

    private void refreshMenuData() {
        Branch selectedBranch = branchComboBox.getValue();
        MenuSection selectedSection = sectionComboBox.getValue();

        if (selectedBranch == null) {
            menuList = FXCollections.observableArrayList();
        } else if (selectedSection == null) {
            menuList = FXCollections.observableArrayList(selectedBranch.getMenuItems());
        } else {
            menuList = FXCollections.observableArrayList(selectedSection.getItems());
        }

        menuTableView.setItems(menuList);
        menuTableView.refresh();
    }

    private void clearFields() {
        idField.clear();
        nameField.clear();
        descriptionField.clear();
        priceField.clear();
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