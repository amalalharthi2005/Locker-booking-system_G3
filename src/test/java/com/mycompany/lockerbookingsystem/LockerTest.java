
package com.mycompany.lockerbookingsystem;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LockerTest {

    public LockerTest() {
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
    public void testReserveLocker() {

        System.out.println("reserveLocker");

        Locker instance = new Locker(201, "Available");

        boolean expResult = true;

        boolean result = instance.reserveLocker();

        assertEquals(expResult, result);

        assertEquals("Reserved", instance.getLockerStatus());

        System.out.println("Locker ID: " + instance.getLockerID());
        System.out.println("Locker Status: " + instance.getLockerStatus());

        System.out.println("reserveLocker successful");
    }
}
