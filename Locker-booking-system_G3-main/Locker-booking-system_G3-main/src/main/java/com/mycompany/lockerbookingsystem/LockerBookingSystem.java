package com.mycompany.lockerbookingsystem;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileNotFoundException;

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
                } else {
                    Reservation reservation
                            = new Reservation(1, student, selectedLocker);
                    reservation.confirmReservation();

                    System.out.println();
                    selectedBuilding.viewLockers();
                }

            } else {
                System.out.println("Invalid Building ID.");
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error: Data file not found.");
        }
    }
}
