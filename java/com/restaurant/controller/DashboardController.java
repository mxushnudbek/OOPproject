package com.restaurant.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class DashboardController {

    @FXML
    private Button menuManagementButton;

    @FXML
    private Button tableManagementButton;

    @FXML
    private Button reservationManagementButton;

    @FXML
    private Button orderManagementButton;

    @FXML
    private Button billingManagementButton;

    private String role;

    public void setRole(String role) {
        this.role = role;
        applyRolePermissions();
    }

    private void applyRolePermissions() {
        if (role == null) {
            return;
        }

        if (role.equals("Admin")) {
            menuManagementButton.setDisable(false);
            tableManagementButton.setDisable(false);
            reservationManagementButton.setDisable(false);
            orderManagementButton.setDisable(false);
            billingManagementButton.setDisable(false);
        }
        else if (role.equals("Chef")) {
            menuManagementButton.setDisable(false);
            tableManagementButton.setDisable(true);
            reservationManagementButton.setDisable(true);
            orderManagementButton.setDisable(true);
            billingManagementButton.setDisable(true);
        }
        else if (role.equals("Waiter")) {
            menuManagementButton.setDisable(true);
            tableManagementButton.setDisable(true);
            reservationManagementButton.setDisable(true);
            orderManagementButton.setDisable(false);
            billingManagementButton.setDisable(false);
        }
        else if (role.equals("Receptionist")) {
            menuManagementButton.setDisable(true);
            tableManagementButton.setDisable(false);
            reservationManagementButton.setDisable(false);
            orderManagementButton.setDisable(true);
            billingManagementButton.setDisable(true);
        }
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/login.fxml"));
            Scene scene = new Scene(loader.load(), 400, 300);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("Login");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openTableManagement(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/table-management.fxml"));
            Scene scene = new Scene(loader.load(), 700, 500);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("Table Management");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openMenuManagement(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/menu-management.fxml"));
            Scene scene = new Scene(loader.load(), 900, 600);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("Menu Management");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openReservationManagement(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/reservation-management.fxml"));
            Scene scene = new Scene(loader.load(), 850, 550);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("Reservation Management");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openOrderManagement(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/order-management.fxml"));
            Scene scene = new Scene(loader.load(), 1000, 600);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("Order Management");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openBillingManagement(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/billing-management.fxml"));
            Scene scene = new Scene(loader.load(), 850, 550);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("Billing Management");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}