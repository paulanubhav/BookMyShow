package org.example.model;

public class Seat {

    private SeatType seatType;
    private SeatStatus seatStatus;

    public Seat() {
    }

    public Seat(SeatType seatType, SeatStatus seatStatus) {
        this.seatType = seatType;
        this.seatStatus = seatStatus;
    }

    public SeatType getSeatType() {
        return seatType;
    }

    public void setSeatType(SeatType seatType) {
        this.seatType = seatType;
    }

    public SeatStatus getSeatStatus() {
        return seatStatus;
    }

    public void setSeatStatus(SeatStatus seatStatus) {
        this.seatStatus = seatStatus;
    }
}
