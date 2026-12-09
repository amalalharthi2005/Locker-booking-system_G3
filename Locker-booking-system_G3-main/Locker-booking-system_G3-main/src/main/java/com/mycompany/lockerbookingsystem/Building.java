package com.mycompany.lockerbookingsystem;

import java.util.ArrayList;

public class Building {

    private int buildingID;
    private String buildingName;
    private ArrayList<Locker> lockers;

    public Building(int buildingID, String buildingName) {
        this.buildingID = buildingID;
        this.buildingName = buildingName;
        this.lockers = new ArrayList<>();
    }

    public int getBuildingID() {
        return buildingID;
    }

    public String getBuildingName() {
        return buildingName;
    }

    public void addLocker(Locker locker) {
        lockers.add(locker);
    }
    
    public Locker getLocker(int lockerID) {
        for (Locker locker : lockers) {
            if (locker.getLockerID() == lockerID) {
                return locker;
            }
        }
        return null;
    }

    public void displayBuildings() {
        System.out.println(buildingID + " - " + buildingName);
    }

    public void viewLockers() {
        System.out.println("Lockers in " + buildingName + ":");

        for (Locker locker : lockers) {
            System.out.println("Locker ID: " + locker.getLockerID()
                    + " | Status: " + locker.getLockerStatus());
        }
    }
}
