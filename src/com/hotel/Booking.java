package com.hotel;

import java.io.Serializable;
import java.time.LocalDate;
class Booking implements Serializable {
    int bookingId;
    Customer customer;
    Room room;
    int days;
    double totalAmount;
    String status;
    LocalDate bookingDate;
    Booking(int bookingId, Customer customer,Room room, int days) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.room = room;
        this.days = days;
        totalAmount = room.price * days;
        status = "Booked";
        bookingDate = LocalDate.now();
    }
    void displayBooking() {
        System.out.println("----------------------------");
        System.out.println("Booking ID    : " + bookingId);
        System.out.println("Customer Name : " + customer.customerName);
        System.out.println("Room Number   : " + room.roomNumber);
        System.out.println("Room Type     : " + room.roomType);
        System.out.println("Total Days    : " + days);
        System.out.println("Total Amount  : " + totalAmount);
        System.out.println("Booking Date  : " + bookingDate);
        System.out.println("Status        : " + status);
        System.out.println("----------------------------");
    }
}