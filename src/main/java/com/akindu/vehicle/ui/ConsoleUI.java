package com.akindu.vehicle.ui;

import com.akindu.vehicle.core.VehicleManager;
import com.akindu.vehicle.model.Car;
import com.akindu.vehicle.model.Vehicle;

import java.util.Scanner;
import java.util.List;

public class ConsoleUI {
    private final VehicleManager manager;
    private final Scanner sc = new Scanner(System.in);

    public ConsoleUI(VehicleManager manager) {
        this.manager = manager;
    }

    public void start() {
        System.out.println("=== Vehicle Management System (CLI) ===");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = prompt("Choose: ").trim();

            switch (choice) {
                case "1" -> addVehicle();
                case "2" -> listVehicles();
                case "3" -> removeVehicle();
                case "4" -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("1) Add vehicle (Car)");
        System.out.println("2) Display vehicles");
        System.out.println("3) Remove vehicle");
        System.out.println("4) Exit");
    }

    private void addVehicle() {
        String plate = prompt("Plate number: ");
        String make = prompt("Make: ");
        String model = prompt("Model: ");
        int year = readInt("Year: ");

        Vehicle v = new Car(plate, make, model, year);
        manager.add(v);

        System.out.println("Vehicle added:");
        System.out.println(v.displayInfo());
    }

    private void listVehicles() {
        List<Vehicle> list = manager.listAll();
        if (list.isEmpty()) {
            System.out.println("No vehicles stored.");
            return;
        }

        System.out.println("--- Vehicles ---");
        for (int i = 0; i < list.size(); i++) {
            System.out.printf("%d) %s%n", i + 1, list.get(i).displayInfo());
        }
    }

    private void removeVehicle() {
        listVehicles();
        if (manager.listAll().isEmpty()) return;

        int idx = readInt("Enter vehicle number to remove: ");
        boolean ok = manager.removeByIndex(idx);

        if (ok) System.out.println("Vehicle removed.");
        else System.out.println("Invalid vehicle number.");
    }

    private String prompt(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }

    private int readInt(String msg) {
        while (true) {
            String raw = prompt(msg).trim();
            try {
                return Integer.parseInt(raw);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
}