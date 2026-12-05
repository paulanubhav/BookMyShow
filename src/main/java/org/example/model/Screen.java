package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Screen {

    private Theatre theatre;
    private List<Seat> seats = new ArrayList<>();

    public Screen() {
    }

    public Screen(Theatre theatre, List<Seat> seats) {
        this.theatre = theatre;
        this.seats = seats;
    }

    public Theatre getTheatre() {
        return theatre;
    }

    public void setTheatre(Theatre theatre) {
        this.theatre = theatre;
    }

    public List<Seat> getSeats() {
        return seats;
    }

    public void setSeats(List<Seat> seats) {
        this.seats = seats;
    }

    // Adding feature 1 changes
}
