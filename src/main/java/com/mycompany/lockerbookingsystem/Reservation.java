
package com.mycompany.lockerbookingsystem;

import java.time.LocalDate;

public class Reservation {

    private int reservationID;
    private LocalDate reservationDate;
    private String reservationStatus;
    private String confirmationMessage;
    private Student student;
    private Locker locker;
    private Payment payment;

    public Reservation(int reservationID, Student student, Locker locker) {
        this.reservationID = reservationID;
        this.student = student;
        this.locker = locker;
        this.reservationDate = LocalDate.now();
        this.reservationStatus = "Pending";
        this.confirmationMessage = "";
    }

    public boolean confirmReservation(Payment payment, boolean paymentSuccessful) {

        if (!reservationStatus.equals("Pending")) {
            return false;
        }

        if (!locker.checkAvailability()) {
            reservationStatus = "Failed";
            confirmationMessage = "Locker " + locker.getLockerID()
                    + " is not available.";
            System.out.println(confirmationMessage);
            return false;
        }

        this.payment = payment;

        payment.processPayment(paymentSuccessful);

        if (!payment.verifyPayment()) {
            reservationStatus = "Failed";
            confirmationMessage = "Reservation failed due to payment failure.";
            System.out.println(confirmationMessage);
            return false;
        }

        if (locker.reserveLocker()) {
            reservationStatus = "Confirmed";
            confirmationMessage = "Reservation #" + reservationID
                    + " confirmed. Locker " + locker.getLockerID()
                    + " is reserved for student " + student.getStudentID()
                    + " on " + reservationDate + ".";
            System.out.println(confirmationMessage);
            return true;
        }

        reservationStatus = "Failed";
        return false;
    }
}
