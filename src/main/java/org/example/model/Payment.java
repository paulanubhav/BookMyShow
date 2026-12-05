package org.example.model;

public class Payment {

    private Booking booking;
    private double paymentAmount;
    private PaymentStatus paymentStatus;

    public Payment() {
    }

    public Payment(Booking booking, double paymentAmount, PaymentStatus paymentStatus) {
        this.booking = booking;
        this.paymentAmount = paymentAmount;
        this.paymentStatus = paymentStatus;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    public double getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(double paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}
