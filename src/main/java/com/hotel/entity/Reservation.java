package com.hotel.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long reservationId;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private int days;
    private int nights;
    private boolean bookingConfirmationSend=false;

@ManyToOne
@JoinColumn(name="customer_id")
    private Customer customer;

@ManyToOne
@JoinColumn(name="room_id")
private Room room;

@OneToOne
private Payment payment;

    public boolean isBookingConfirmationSend() {
        return bookingConfirmationSend;
    }

    public void setBookingConfirmationSend(boolean bookingConfirmationSend) {
        this.bookingConfirmationSend = bookingConfirmationSend;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public int getNights() {
        return nights;
    }

    public void setNights(int nights) {
        this.nights = nights;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public long getReservationId() {
        return reservationId;
    }

    public void setReservationId(long reservationId) {
        this.reservationId = reservationId;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "bookingConfirmationSend=" + bookingConfirmationSend +
                ", reservationId=" + reservationId +
                ", checkInDate=" + checkInDate +
                ", checkOutDate=" + checkOutDate +
                ", days=" + days +
                ", nights=" + nights +
                ", customer=" + customer +
                ", room=" + room +
                ", payment=" + payment +
                '}';
    }
}
