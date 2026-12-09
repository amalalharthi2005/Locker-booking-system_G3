
package com.mycompany.lockerbookingsystem;

public class Payment {

    private int paymentID;
    private double amount;
    private String paymentMethod;
    private String paymentStatus;

    public Payment(int paymentID, double amount, String paymentMethod) {
        this.paymentID = paymentID;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = "Pending";
    }

    public int getPaymentID() {
        return paymentID;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public boolean processPayment(boolean paymentSuccessful) {

        if (!paymentStatus.equals("Pending")) {
            return false;
        }

        if (amount <= 0 || paymentMethod == null
                || paymentMethod.isEmpty() || !paymentSuccessful) {

            paymentStatus = "Failed";
            System.out.println("Payment " + paymentID + " failed.");
            return false;
        }

        paymentStatus = "Paid";

        System.out.println("Payment " + paymentID + " of " + amount
                + " SAR by " + paymentMethod + " was successful.");

        return true;
    }

    public boolean verifyPayment() {
        return paymentStatus.equals("Paid");
    }
}
