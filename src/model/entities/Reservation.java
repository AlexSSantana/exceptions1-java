package model.entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Reservation {
    private Integer roomNunber;
    private LocalDate checkin;
    private LocalDate checkout;

    private static DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Reservation() {

    }

    public Reservation(Integer roomNunber, LocalDate checkin, LocalDate checkout) {
        this.roomNunber = roomNunber;
        this.checkin = checkin;
        this.checkout = checkout;
    }

    public Integer getRoomNunber() {
        return roomNunber;
    }

    public LocalDate getCheckin() {
        return checkin;
    }

    public LocalDate getCheckout() {
        return checkout;
    }

    public void setRoomNunber(Integer roomNunber) {
        this.roomNunber = roomNunber;
    }

    public long durartion(LocalDate checkin, LocalDate checkout) {
        long duration = ChronoUnit.DAYS.between(checkin, checkout);
        return duration;
    }

    public void updateDates(LocalDate checkin, LocalDate checkout) {
        this.checkin = checkin;
        this.checkout = checkout;
    }

    @Override
    public String toString() {
        return "Room " + roomNunber + ", check-in: " + checkin.format(fmt) + ", check-out: " 
        + checkout.format(fmt) 
        + ", " + durartion(checkin, checkout) + " nights";
    }

}
