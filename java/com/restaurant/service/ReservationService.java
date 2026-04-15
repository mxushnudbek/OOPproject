package com.restaurant.service;

import com.restaurant.data.DataStore;
import com.restaurant.model.Customer;
import com.restaurant.model.DiningTable;
import com.restaurant.model.Reservation;

public class ReservationService {

    public void createReservation(String customerName, String phone, int tableId, int people, String time) {
        DiningTable selectedTable = null;

        for (DiningTable table : DataStore.tables) {
            if (table.getTableId() == tableId) {
                selectedTable = table;
                break;
            }
        }

        if (selectedTable == null) {
            System.out.println("❌ Table not found.");
            return;
        }

        if (selectedTable.isReserved()) {
            System.out.println("❌ Table is already reserved.");
            return;
        }

        if (people > selectedTable.getCapacity()) {
            System.out.println("❌ Table capacity is not enough.");
            return;
        }

        int customerId = DataStore.customers.size() + 1;
        Customer customer = new Customer(customerId, customerName, phone);
        DataStore.customers.add(customer);

        int reservationId = DataStore.reservations.size() + 1;
        Reservation reservation = new Reservation(
                reservationId,
                customer,
                selectedTable,
                people,
                time,
                "RESERVED"
        );

        DataStore.reservations.add(reservation);
        selectedTable.setReserved(true);

        System.out.println("✅ Reservation created successfully.");
        System.out.println(reservation);
    }

    public void showReservations() {
        if (DataStore.reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }

        System.out.println("\n📌 RESERVATIONS:");
        for (Reservation reservation : DataStore.reservations) {
            System.out.println(reservation);
        }
    }

    public void cancelReservation(int reservationId) {
        for (Reservation reservation : DataStore.reservations) {
            if (reservation.getReservationId() == reservationId) {

                if (reservation.getStatus().equals("CANCELLED")) {
                    System.out.println("❌ Reservation already cancelled.");
                    return;
                }

                reservation.setStatus("CANCELLED");
                reservation.getTable().setReserved(false);

                System.out.println("✅ Reservation cancelled successfully.");
                System.out.println(reservation);
                return;
            }
        }

        System.out.println("❌ Reservation not found.");
    }
}