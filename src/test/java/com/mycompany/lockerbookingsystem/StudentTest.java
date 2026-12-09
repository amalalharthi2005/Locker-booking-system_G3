
package com.mycompany.lockerbookingsystem;

import java.util.ArrayList;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {

    public StudentTest() {
    }

    @BeforeAll
    public static void setUpClass() {
    }

    @AfterAll
    public static void tearDownClass() {
    }

    @BeforeEach
    public void setUp() {
    }

    @AfterEach
    public void tearDown() {
    }

    @Test
    public void testSelectBuilding() {

        System.out.println("selectBuilding");

        ArrayList<Building> buildings = new ArrayList<>();

        Building building1 = new Building(1, "Faculty of Science");
        Building building2 = new Building(2, "Faculty of Computing and Information Technology");

        buildings.add(building1);
        buildings.add(building2);

        int buildingID = 2;

        Student instance = new Student("1001", "Student");

        Building expResult = building2;

        Building result = instance.selectBuilding(buildings, buildingID);

        assertEquals(expResult, result);

        System.out.println("selectBuilding successful");
    }
}
