package com.hotel;

interface HotelService {
    void addRoom();
    void displayAvailableRooms();
    void registerCustomer();
    void bookRoom() throws RoomNotAvailableException;
    void checkIn() throws BookingNotFoundException;
    void checkOut() throws BookingNotFoundException;
    void searchBooking() throws BookingNotFoundException;
    void cancelBooking() throws BookingNotFoundException;
    void generateBill() throws BookingNotFoundException;
    void displayAllBookings();
    void displayAllRooms();
}