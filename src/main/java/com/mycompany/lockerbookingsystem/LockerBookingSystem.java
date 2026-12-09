
package com.mycompany.lockerbookingsystem;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.IOException;

public class LockerBookingSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {

            ArrayList<Building> buildings = FileManager.loadBuildings();

            FileManager.loadLockers(buildings);

            Student student = new Student("1001", "Student");

            System.out.println("Welcome to University Locker Booking System");
            System.out.println("-------------------------------------------");

            System.out.println("Available Buildings:");

            for (Building building : buildings) {
                building.displayBuildings();
            }

            System.out.print("\nEnter Building ID: ");

            if (!input.hasNextInt()) {
                System.out.println("Invalid input.");
                return;
            }

            int buildingID = input.nextInt();

            Building selectedBuilding
                    = student.selectBuilding(buildings, buildingID);

            if (selectedBuilding != null) {

                System.out.println("\nSelected Building: "
                        + selectedBuilding.getBuildingName());

                selectedBuilding.viewLockers();

                System.out.print("\nEnter Locker ID to reserve: ");

                if (!input.hasNextInt()) {
                    System.out.println("Invalid input.");
                    return;
                }

                int lockerID = input.nextInt();

                Locker selectedLocker = selectedBuilding.getLocker(lockerID);

                if (selectedLocker == null) {
                    System.out.println("Invalid Locker ID.");
                    return;
                }

                if (!selectedLocker.checkAvailability()) {
                    System.out.println("Locker is not available.");
                    return;
                }

                double amount = 50.0;
                String paymentMethod = "Card";

                System.out.println("\nPayment amount: " + amount + " SAR");
                System.out.println("Payment method: " + paymentMethod);

                System.out.print("Confirm payment (yes/no): ");

                String paymentChoice = input.next();

                if (!paymentChoice.equalsIgnoreCase("yes")
                        && !paymentChoice.equalsIgnoreCase("no")) {
                    System.out.println("Invalid input.");
                    return;
                }

                boolean paymentSuccessful
                        = paymentChoice.equalsIgnoreCase("yes");

                int reservationID = FileManager.getNextReservationID();

                Payment payment
                        = new Payment(reservationID, amount, paymentMethod);

                Reservation reservation
                        = new Reservation(reservationID, student, selectedLocker);

                if (reservation.confirmReservation(payment, paymentSuccessful)) {

                    FileManager.updateLockerStatus(
                            buildingID, lockerID, "Reserved");

                    FileManager.saveReservation(
                            reservationID, student.getStudentID(),
                            buildingID, lockerID);
                }

                System.out.println();
                selectedBuilding.viewLockers();

            } else {
                System.out.println("Invalid Building ID.");
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error: Data file not found.");

        } catch (IOException e) {
            System.out.println("Error: Unable to save data.");
        }
    }
}
