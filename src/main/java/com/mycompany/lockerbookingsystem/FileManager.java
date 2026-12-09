package com.mycompany.lockerbookingsystem;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class FileManager {

    public static ArrayList<Building> loadBuildings()
            throws FileNotFoundException {

        ArrayList<Building> buildings = new ArrayList<>();

        File file = new File("data/buildings.txt");

        try (Scanner reader = new Scanner(file)) {

            while (reader.hasNextLine()) {

                String line = reader.nextLine();
                String[] parts = line.split(",");

                int buildingID = Integer.parseInt(parts[0]);
                String buildingName = parts[1];

                Building building = new Building(buildingID, buildingName);

                buildings.add(building);
            }
        }

        return buildings;
    }

    public static void loadLockers(ArrayList<Building> buildings)
            throws FileNotFoundException {

        File file = new File("data/lockers.txt");

        try (Scanner reader = new Scanner(file)) {

            while (reader.hasNextLine()) {

                String line = reader.nextLine();
                String[] parts = line.split(",");

                int buildingID = Integer.parseInt(parts[0]);
                int lockerID = Integer.parseInt(parts[1]);
                String lockerStatus = parts[2];

                Locker locker = new Locker(lockerID, lockerStatus);

                for (Building building : buildings) {

                    if (building.getBuildingID() == buildingID) {
                        building.addLocker(locker);
                        break;
                    }
                }
            }
        }
    }

    public static void updateLockerStatus(int buildingID,
            int lockerID, String newStatus) throws IOException {

        ArrayList<String> lines = new ArrayList<>();

        File file = new File("data/lockers.txt");

        try (Scanner reader = new Scanner(file)) {

            while (reader.hasNextLine()) {

                String line = reader.nextLine();
                String[] parts = line.split(",");

                if (Integer.parseInt(parts[0]) == buildingID
                        && Integer.parseInt(parts[1]) == lockerID) {

                    line = buildingID + "," + lockerID + "," + newStatus;
                }

                lines.add(line);
            }
        }

        try (PrintWriter writer = new PrintWriter(
                new FileWriter(file))) {

            for (String line : lines) {
                writer.println(line);
            }
        }
    }

    public static void saveReservation(int reservationID,
            String studentID, int buildingID, int lockerID)
            throws IOException {

        try (PrintWriter writer = new PrintWriter(
                new FileWriter("data/reservations.txt", true))) {

            writer.println(reservationID + "," + studentID
                    + "," + buildingID + "," + lockerID
                    + "," + LocalDate.now() + ",Confirmed");
        }
    }
    
    public static int getNextReservationID()
        throws FileNotFoundException {

    int maxID = 0;

    File file = new File("data/reservations.txt");

    if (!file.exists()) {
        return 1;
    }

    try (Scanner reader = new Scanner(file)) {

        while (reader.hasNextLine()) {

            String line = reader.nextLine();
            String[] parts = line.split(",");

            int reservationID = Integer.parseInt(parts[0]);

            if (reservationID > maxID) {
                maxID = reservationID;
            }
        }
    }

    return maxID + 1;
}
}
