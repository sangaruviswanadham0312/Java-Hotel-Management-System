package com.hotel;

class BookingNotFoundException extends Exception {
    BookingNotFoundException(String message) {
        super(message);
    }
}