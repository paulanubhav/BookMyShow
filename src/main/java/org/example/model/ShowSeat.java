package org.example.model;

public class ShowSeat {

    private Show show;
    private Seat seat;
    private ShowSeatStatus showSeatStatus;

    public ShowSeat() {
    }

    public ShowSeat(Show show, Seat seat, ShowSeatStatus showSeatStatus) {
        this.show = show;
        this.seat = seat;
        this.showSeatStatus = showSeatStatus;
    }

    public Show getShow() {
        return show;
    }

    public void setShow(Show show) {
        this.show = show;
    }

    public Seat getSeat() {
        return seat;
    }

    public void setSeat(Seat seat) {
        this.seat = seat;
    }

    public ShowSeatStatus getShowSeatStatus() {
        return showSeatStatus;
    }

    public void setShowSeatStatus(ShowSeatStatus showSeatStatus) {
        this.showSeatStatus = showSeatStatus;
    }
}
