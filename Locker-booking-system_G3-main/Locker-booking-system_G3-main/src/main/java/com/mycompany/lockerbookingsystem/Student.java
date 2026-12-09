package com.mycompany.lockerbookingsystem;

import java.util.ArrayList;

public class Student {

    private String studentID;
    private String name;

    public Student(String studentID, String name) {
        this.studentID = studentID;
        this.name = name;
    }

    public String getStudentID() {
        return studentID;
    }

    public String getName() {
        return name;
    }

    public Building selectBuilding(ArrayList<Building> buildings, int buildingID) {

        for (Building building : buildings) {
            if (building.getBuildingID() == buildingID) {
                return building;
            }
        }

        return null;
    }
}
