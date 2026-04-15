package com.restaurant;

import com.restaurant.data.DataStore;
import com.restaurant.model.DiningTable;
import com.restaurant.model.MenuItem;
import com.restaurant.service.OrderService;
import com.restaurant.service.ReservationService;
import com.restaurant.service.BillingService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        DataStore.loadSampleData();
        ReservationService reservationService = new ReservationService();
        OrderService orderService = new OrderService();
        BillingService billingService = new BillingService();

        int choice;

        do {
            System.out.println("\n========= RESTAURANT MANAGEMENT SYSTEM =========");
            System.out.println("[1] Show Menu");
            System.out.println("[2] Show Tables");
            System.out.println("[3] Create Reservation");
            System.out.println("[4] Show Reservations");
            System.out.println("[5] Cancel Reservation");
            System.out.println("[6] Place Order");
            System.out.println("[7] Show Orders");
            System.out.println("[8] Generate Bill");
            System.out.println("[9] Make Payment");
            System.out.println("[10] Exit System");
            System.out.print("👉 Enter number: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n📋 MENU:");
                    for (MenuItem item : DataStore.menuItems) {
                        System.out.println(item);
                    }
                    break;

                case 2:
                    System.out.println("\n🪑 TABLES:");
                    for (DiningTable table : DataStore.tables) {
                        System.out.println(table);
                    }
                    break;

                case 3:
                    scanner.nextLine();

                    System.out.print("Enter customer name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter phone number: ");
                    String phone = scanner.nextLine();

                    System.out.print("Enter table ID: ");
                    int tableId = scanner.nextInt();

                    System.out.print("Enter number of people: ");
                    int people = scanner.nextInt();

                    scanner.nextLine();

                    System.out.print("Enter reservation time: ");
                    String time = scanner.nextLine();

                    reservationService.createReservation(name, phone, tableId, people, time);
                    break;

                case 4:
                    reservationService.showReservations();
                    break;

                case 5:
                    System.out.print("Enter reservation ID to cancel: ");
                    int reservationId = scanner.nextInt();
                    reservationService.cancelReservation(reservationId);
                    break;

                case 6:
                    orderService.createOrder(scanner);
                    break;

                case 7:
                    orderService.showOrders();
                    break;

                case 8:
                    System.out.print("Enter order ID to generate bill: ");
                    int orderId = scanner.nextInt();
                    billingService.generateBill(orderId);
                    break;

                case 9:
                    System.out.print("Enter bill ID to pay: ");
                    int billId = scanner.nextInt();

                    scanner.nextLine();

                    System.out.print("Enter payment method (CASH/CARD/CHECK): ");
                    String method = scanner.nextLine();

                    billingService.makePayment(billId, method);
                    break;

                case 10:
                    System.out.println("✅ System closed.");
                    break;

                default:
                    System.out.println("❌ Invalid choice.");
            }

        } while (choice !=10);

        scanner.close();
    }
}