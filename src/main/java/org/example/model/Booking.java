package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Booking {

    private User user;
    private Show show;
    private List<ShowSeat> showSeats = new ArrayList<>();
    private BookingStatus bookingStatus;

    public Booking() {
    }

    public Booking(User user, Show show, List<ShowSeat> showSeats, BookingStatus bookingStatus) {
        this.user = user;
        this.show = show;
        this.showSeats = showSeats;
        this.bookingStatus = bookingStatus;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Show getShow() {
        return show;
    }

    public void setShow(Show show) {
        this.show = show;
    }

    public List<ShowSeat> getShowSeats() {
        return showSeats;
    }

    public void setShowSeats(List<ShowSeat> showSeats) {
        this.showSeats = showSeats;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }
}
