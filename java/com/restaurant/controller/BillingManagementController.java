package com.restaurant.controller;

import com.restaurant.data.DataStore;
import com.restaurant.model.Bill;
import com.restaurant.service.BillingService;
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

public class BillingManagementController {

    @FXML
    private TableView<Bill> billTableView;

    @FXML
    private TableColumn<Bill, Integer> billIdColumn;

    @FXML
    private TableColumn<Bill, Integer> orderIdColumn;

    @FXML
    private TableColumn<Bill, Double> totalColumn;

    @FXML
    private TableColumn<Bill, Boolean> paidColumn;

    @FXML
    private TextField orderIdField;

    @FXML
    private TextField billIdField;

    @FXML
    private ComboBox<String> paymentMethodComboBox;

    private final BillingService billingService = new BillingService();
    private ObservableList<Bill> billList;

    @FXML
    public void initialize() {
        billIdColumn.setCellValueFactory(new PropertyValueFactory<>("billId"));
        orderIdColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getOrder().getOrderId()));
        totalColumn.setCellValueFactory(new PropertyValueFactory<>("totalAmount"));
        paidColumn.setCellValueFactory(new PropertyValueFactory<>("paid"));

        paymentMethodComboBox.setItems(FXCollections.observableArrayList(
                "CASH",
                "CARD",
                "CHECK"
        ));

        refreshBillData();
    }

    @FXML
    private void handleGenerateBill() {
        try {
            if (orderIdField.getText().isEmpty()) {
                System.out.println("Please enter Order ID.");
                return;
            }

            int orderId = Integer.parseInt(orderIdField.getText());
            billingService.generateBill(orderId);

            refreshBillData();
            orderIdField.clear();

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid Order ID.");
        }
    }

    @FXML
    private void handleMakePayment() {
        try {
            if (billIdField.getText().isEmpty() || paymentMethodComboBox.getValue() == null) {
                System.out.println("Please enter Bill ID and select Payment Method.");
                return;
            }

            int billId = Integer.parseInt(billIdField.getText());
            String method = paymentMethodComboBox.getValue();

            billingService.makePayment(billId, method);

            refreshBillData();
            billIdField.clear();
            paymentMethodComboBox.setValue(null);

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid Bill ID.");
        }
    }

    @FXML
    private void handleRefresh() {
        refreshBillData();
        System.out.println("Bills refreshed.");
    }

    private void refreshBillData() {
        billList = FXCollections.observableArrayList(DataStore.bills);
        billTableView.setItems(billList);
        billTableView.refresh();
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