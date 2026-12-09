package com.mycompany.lockerbookingsystem;

import java.io.File;
import java.io.FileNotFoundException;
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
}
