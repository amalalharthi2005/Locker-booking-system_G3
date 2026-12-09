
package com.mycompany.lockerbookingsystem;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ReservationTest {

    public ReservationTest() {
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
    public void testConfirmReservation() {

        System.out.println("confirmReservation");

        Student student = new Student("1001", "Student");

        Locker locker = new Locker(201, "Available");

        Payment payment = new Payment(1, 50.0, "Card");

        boolean paymentSuccessful = true;

        Reservation instance = new Reservation(1, student, locker);

        boolean expResult = true;

        boolean result = instance.confirmReservation(
                payment, paymentSuccessful);

        assertEquals(expResult, result);

        assertEquals("Paid", payment.getPaymentStatus());

        assertEquals("Reserved", locker.getLockerStatus());

        System.out.println("Payment Status: " + payment.getPaymentStatus());
        System.out.println("Locker Status: " + locker.getLockerStatus());

        System.out.println("confirmReservation successful");
    }
}
