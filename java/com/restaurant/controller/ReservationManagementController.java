package com.restaurant.controller;

import com.restaurant.data.DataStore;
import com.restaurant.model.DiningTable;
import com.restaurant.model.Reservation;
import com.restaurant.service.ReservationService;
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
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class ReservationManagementController {

    @FXML
    private TableView<Reservation> reservationTableView;

    @FXML
    private TableColumn<Reservation, Integer> reservationIdColumn;

    @FXML
    private TableColumn<Reservation, String> customerNameColumn;

    @FXML
    private TableColumn<Reservation, Integer> tableIdColumn;

    @FXML
    private TableColumn<Reservation, Integer> peopleColumn;

    @FXML
    private TableColumn<Reservation, String> timeColumn;

    @FXML
    private TableColumn<Reservation, String> statusColumn;

    @FXML
    private TextField customerNameField;

    @FXML
    private TextField phoneField;

    @FXML
    private ComboBox<DiningTable> availableTableComboBox;

    @FXML
    private TextField peopleField;

    @FXML
    private TextField timeField;

    @FXML
    private Label notificationLabel;

    private final ReservationService reservationService = new ReservationService();
    private ObservableList<Reservation> reservationList;

    @FXML
    public void initialize() {
        DataStore.loadSampleData();

        reservationIdColumn.setCellValueFactory(new PropertyValueFactory<>("reservationId"));
        customerNameColumn.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getCustomer().getName()));
        tableIdColumn.setCellValueFactory(cellData ->
                new SimpleObjectProperty<>(cellData.getValue().getTable().getTableId()));
        peopleColumn.setCellValueFactory(new PropertyValueFactory<>("numberOfPeople"));
        timeColumn.setCellValueFactory(new PropertyValueFactory<>("reservationTime"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        refreshReservationData();
    }

    @FXML
    private void handleSearchTables() {
        try {
            if (peopleField.getText().isEmpty()) {
                notificationLabel.setText("Please enter number of people first.");
                return;
            }

            int people = Integer.parseInt(peopleField.getText());

            List<DiningTable> availableTables = new ArrayList<>();

            for (DiningTable table : DataStore.tables) {
                if (!table.isReserved() && !table.isOccupied() && table.getCapacity() >= people) {
                    availableTables.add(table);
                }
            }

            availableTableComboBox.setItems(FXCollections.observableArrayList(availableTables));

            if (availableTables.isEmpty()) {
                notificationLabel.setText("No available tables found.");
            } else {
                notificationLabel.setText("Available tables loaded. Please select one.");
            }

        } catch (NumberFormatException e) {
            notificationLabel.setText("Please enter a valid number for People.");
        }
    }

    @FXML
    private void handleCreateReservation() {
        try {
            if (customerNameField.getText().isEmpty() || phoneField.getText().isEmpty()
                    || peopleField.getText().isEmpty() || timeField.getText().isEmpty()) {
                notificationLabel.setText("Please fill in all fields.");
                return;
            }

            DiningTable selectedTable = availableTableComboBox.getValue();

            if (selectedTable == null) {
                notificationLabel.setText("Please search and select an available table.");
                return;
            }

            String customerName = customerNameField.getText();
            String phone = phoneField.getText();
            int people = Integer.parseInt(peopleField.getText());
            String time = timeField.getText();

            reservationService.createReservation(
                    customerName,
                    phone,
                    selectedTable.getTableId(),
                    people,
                    time
            );

            refreshReservationData();
            clearFields();

            notificationLabel.setText("Reservation created. Reminder: reservation time is " + time);

        } catch (NumberFormatException e) {
            notificationLabel.setText("Please enter valid numbers.");
        }
    }

    @FXML
    private void handleCancelReservation() {
        Reservation selectedReservation = reservationTableView.getSelectionModel().getSelectedItem();

        if (selectedReservation == null) {
            notificationLabel.setText("Please select a reservation first.");
            return;
        }

        reservationService.cancelReservation(selectedReservation.getReservationId());
        refreshReservationData();
        notificationLabel.setText("Reservation cancelled successfully.");
    }

    @FXML
    private void handleRefresh() {
        refreshReservationData();
        notificationLabel.setText("Reservations refreshed.");
    }

    private void refreshReservationData() {
        reservationList = FXCollections.observableArrayList(DataStore.reservations);
        reservationTableView.setItems(reservationList);
        reservationTableView.refresh();
    }

    private void clearFields() {
        customerNameField.clear();
        phoneField.clear();
        peopleField.clear();
        timeField.clear();
        availableTableComboBox.getItems().clear();
        availableTableComboBox.setValue(null);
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