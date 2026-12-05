package org.example.model;

public class ShowSeatType {

    private Show show;
    private SeatType seatType;
    private double showSeatPrice;

    public ShowSeatType() {
    }

    public ShowSeatType(Show show, SeatType seatType, double showSeatPrice) {
        this.show = show;
        this.seatType = seatType;
        this.showSeatPrice = showSeatPrice;
    }

    public Show getShow() {
        return show;
    }

    public void setShow(Show show) {
        this.show = show;
    }

    public SeatType getSeatType() {
        return seatType;
    }

    public void setSeatType(SeatType seatType) {
        this.seatType = seatType;
    }

    public double getShowSeatPrice() {
        return showSeatPrice;
    }

    public void setShowSeatPrice(double showSeatPrice) {
        this.showSeatPrice = showSeatPrice;
    }

    // Adding feature 1
}
