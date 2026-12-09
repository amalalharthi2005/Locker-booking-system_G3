
package com.mycompany.lockerbookingsystem;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BuildingTest {

    public BuildingTest() {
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
    public void testViewLockers() {

        System.out.println("viewLockers");

        Building instance = new Building(2,
                "Faculty of Computing and Information Technology");

        instance.addLocker(new Locker(201, "Available"));
        instance.addLocker(new Locker(202, "Reserved"));

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOutput = System.out;

        try {
            System.setOut(new PrintStream(output));
            instance.viewLockers();
        } finally {
            System.setOut(originalOutput);
        }

        String result = output.toString();

        assertTrue(result.contains(
                "Lockers in Faculty of Computing and Information Technology:"));

        assertTrue(result.contains(
                "Locker ID: 201 | Status: Available"));

        assertTrue(result.contains(
                "Locker ID: 202 | Status: Reserved"));

        System.out.println(result);
        System.out.println("viewLockers successful");
    }
}
