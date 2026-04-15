package com.restaurant.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private ComboBox<String> roleComboBox;

    @FXML
    private Label errorLabel;

    @FXML
    public void initialize() {
        roleComboBox.setItems(FXCollections.observableArrayList(
                "Manager",
                "Chef",
                "Waiter",
                "Receptionist"
        ));
    }

    @FXML
    private void handleLogin(ActionEvent event) {
        String username = usernameField.getText();
        String password = passwordField.getText();
        String role = roleComboBox.getValue();

        if (role == null) {
            errorLabel.setText("Please select a role");
            return;
        }

        boolean valid = false;

        if (role.equals("Manager") && username.equals("manager") && password.equals("1234")) {
            valid = true;
        } else if (role.equals("Chef") && username.equals("chef") && password.equals("3333")) {
            valid = true;
        } else if (role.equals("Waiter") && username.equals("waiter") && password.equals("1111")) {
            valid = true;
        } else if (role.equals("Receptionist") && username.equals("reception") && password.equals("2222")) {
            valid = true;
        }

        if (valid) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/dashboard.fxml"));
                Scene scene = new Scene(loader.load(), 600, 400);

                DashboardController controller = loader.getController();
                controller.setRole(role);

                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setTitle("Dashboard");
                stage.setScene(scene);
                stage.show();

            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            errorLabel.setText("Invalid credentials for selected role");
        }
    }
}