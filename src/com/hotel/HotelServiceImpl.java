package com.hotel;

import java.util.HashMap;
import java.util.Scanner;
import java.io.Serializable;
import java.io.IOException;

class HotelServiceImpl implements HotelService {

    Scanner sc;

    HotelData data;

    static class HotelData implements Serializable {

        HashMap<Integer, Room> rooms = new HashMap<>();

        HashMap<Integer, Customer> customers = new HashMap<>();

        HashMap<Integer, Booking> bookings = new HashMap<>();

        int bookingId = 1001;
    }

    HotelServiceImpl(Scanner sc)
            throws IOException, ClassNotFoundException {

        this.sc = sc;

        Object savedData = FileManager.loadData();

        if(savedData == null) {

            data = new HotelData();

            data.rooms.put(101, new Room(101, "Standard", 1000));
            data.rooms.put(102, new Room(102, "Deluxe", 2000));
            data.rooms.put(103, new Room(103, "AC Room", 2500));
            data.rooms.put(104, new Room(104, "Executive", 3500));
            data.rooms.put(105, new Room(105, "Luxury Suite", 5000));
        }
        else {

            data = (HotelData) savedData;
        }
    }

    void saveData() {

        try {

            FileManager.saveData(data);
            System.out.println("Data Saved Successfully");
        }
        catch(IOException e) {

            System.out.println("Unable to Save Data");
        }
    }

    // Add Room

    public void addRoom() {

        System.out.println("Enter Room Number");
        int roomNumber = Integer.parseInt(sc.nextLine());

        if(roomNumber <= 0) {

            System.out.println("Invalid Room Number");
            return;
        }

        if(data.rooms.containsKey(roomNumber)) {

            System.out.println("Room Already Exists");
            return;
        }

        System.out.println("Enter Room Type");
        String roomType = sc.nextLine();

        System.out.println("Enter Room Price");
        double price = Double.parseDouble(sc.nextLine());

        if(roomType.isBlank() || price <= 0
                || !Double.isFinite(price)) {

            System.out.println("Invalid Room Details");
            return;
        }

        Room room = new Room(roomNumber, roomType, price);

        data.rooms.put(roomNumber, room);

        System.out.println("Room Added Successfully");

        saveData();
    }

    // Display Available Rooms

    public void displayAvailableRooms() {

        boolean found = false;

        System.out.println("Available Rooms");
        System.out.println("----------------------------");

        for(Room room : data.rooms.values()) {

            if(room.available) {

                room.displayRoom();
                found = true;
            }
        }

        if(!found) {

            System.out.println("No Rooms Available");
        }
    }

    // Customer Registration

    public void registerCustomer() {

        System.out.println("Enter Customer ID");
        int id = Integer.parseInt(sc.nextLine());

        if(id <= 0 || data.customers.containsKey(id)) {

            System.out.println("Invalid or Duplicate Customer ID");
            return;
        }

        System.out.println("Enter Customer Name");
        String name = sc.nextLine();

        System.out.println("Enter Mobile Number");
        String mobile = sc.nextLine();

        System.out.println("Enter Address");
        String address = sc.nextLine();

        if(name.isBlank() || address.isBlank()
                || !mobile.matches("[0-9]{10}")) {

            System.out.println("Invalid Customer Details");
            return;
        }

        Customer customer = new Customer(id, name, mobile, address);

        data.customers.put(id, customer);

        System.out.println("Customer Registered Successfully");

        saveData();
    }

    // Book Room

    public void bookRoom() throws RoomNotAvailableException {

        System.out.println("Enter Customer ID");
        int customerId = Integer.parseInt(sc.nextLine());

        Customer customer = data.customers.get(customerId);

        if(customer == null) {

            System.out.println("Customer Not Found");
            System.out.println("Register Customer First");
            return;
        }

        displayAvailableRooms();

        System.out.println("Enter Room Number");
        int roomNumber = Integer.parseInt(sc.nextLine());

        Room room = data.rooms.get(roomNumber);

        if(room == null || !room.available) {

            throw new RoomNotAvailableException(
                    "Room Not Available");
        }

        System.out.println("Enter Number of Days");
        int days = Integer.parseInt(sc.nextLine());

        if(days <= 0 || !Double.isFinite(room.price * days)) {

            System.out.println("Invalid Number of Days");
            return;
        }

        Booking booking = new Booking(
                data.bookingId, customer, room, days);

        data.bookings.put(data.bookingId, booking);

        room.available = false;

        System.out.println("Room Booked Successfully");
        System.out.println("Booking ID : " + data.bookingId);

        data.bookingId++;

        booking.displayBooking();

        saveData();
    }

    // Find Booking

    Booking findBooking() throws BookingNotFoundException {
        System.out.println("Enter Booking ID");
        int id = Integer.parseInt(sc.nextLine());
        Booking booking = data.bookings.get(id);
        if(booking == null) {
            throw new BookingNotFoundException(
                    "Booking Not Found");
        }
        return booking;
    }
    public void checkIn() throws BookingNotFoundException {
        Booking booking = findBooking();
        if(booking.status.equals("Booked")) {
            booking.status = "Checked In";
            System.out.println("Customer Checked In Successfully");
            saveData();
        }
        else {
            System.out.println("Check In Not Allowed");
        }
    }
    public void checkOut() throws BookingNotFoundException {
        Booking booking = findBooking();
        if(booking.status.equals("Checked In")) {
            booking.status = "Checked Out";
            booking.room.available = true;
            System.out.println("Customer Checked Out Successfully");
            printBill(booking);
            saveData();
        }
        else {
            System.out.println("Check Out Not Allowed");
        }
    }
    public void searchBooking() throws BookingNotFoundException {
        Booking booking = findBooking();
        booking.displayBooking();
    }
    public void cancelBooking() throws BookingNotFoundException {
        Booking booking = findBooking();
        if(booking.status.equals("Booked")) {
            booking.status = "Cancelled";
            booking.room.available = true;
            System.out.println("Booking Cancelled Successfully");
            saveData();
        }
        else {
            System.out.println("Booking Cannot Be Cancelled");
        }
    }
    public void generateBill() throws BookingNotFoundException {
        Booking booking = findBooking();
        if(booking.status.equals("Cancelled")) {
            System.out.println("Booking Is Cancelled");
            return;
        }
        printBill(booking);
    }
    void printBill(Booking booking) {
        double amount = booking.totalAmount;
        double tax = amount * 0.05;
        double total = amount + tax;
        System.out.println("================================");
        System.out.println("       GRAND ROYAL HOTEL");
        System.out.println("          CUSTOMER BILL");
        System.out.println("================================");
        System.out.println("Booking ID : " + booking.bookingId);
        System.out.println("Customer   : " + booking.customer.customerName);
        System.out.println("Room No    : " + booking.room.roomNumber);
        System.out.println("Room Type  : " + booking.room.roomType);
        System.out.println("Total Days : " + booking.days);
        System.out.printf("Room Amount : %.2f%n", amount);
        System.out.printf("Sample Tax  : %.2f%n", tax);
        System.out.printf("Total Bill  : %.2f%n", total);
        System.out.println("================================");
        System.out.println("Thank You Visit Again");
        System.out.println("================================");
    }
    public void displayAllBookings() {
        if(data.bookings.isEmpty()) {
            System.out.println("No Bookings Available");
            return;
        }
        for(Booking booking : data.bookings.values()) {

            booking.displayBooking();
        }
        System.out.println("Total Bookings : " + data.bookings.size());
    }
    public void displayAllRooms() {

        for(Room room : data.rooms.values()) {

            room.displayRoom();
        }

        System.out.println("Total Rooms : " + data.rooms.size());
    }
}