package library.model;

import java.time.LocalDate;

public class Reservation {
    private String reservationId;
    private Member member;
    private LibraryItem item;
    private LocalDate reservationDate;

    public Reservation(String reservationId, Member member, LibraryItem item, LocalDate reservationDate) {
        if (reservationId == null || reservationId.isBlank()) {
            throw new IllegalArgumentException("Reservation ID cannot be empty");
        }
        this.reservationId = reservationId;
        if  (member == null) {
            throw new IllegalArgumentException("Member cannot be null");
        }
        this.member = member;
        if  (item == null) {
            throw new IllegalArgumentException("Library item cannot be null");
        }
        this.item = item;
        if   (reservationDate == null) {
            throw new IllegalArgumentException("Reservation Date cannot be null");
        }
        this.reservationDate = reservationDate;
    }
    public String getReservationId() {
        return reservationId;
    }
    public Member getMember() {
        return member;
    }
    public LibraryItem getItem() {
        return item;
    }
    public LocalDate getReservationDate() {
        return reservationDate;
    }
}