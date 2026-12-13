package com.hotel;

import java.io.Serializable;

class Room implements Serializable {

    int roomNumber;
    String roomType;
    double price;
    boolean available;

    Room(int roomNumber, String roomType, double price) {

        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.available = true;
    }

    void displayRoom() {

        System.out.println("Room Number : " + roomNumber);
        System.out.println("Room Type   : " + roomType);
        System.out.println("Room Price  : " + price);

        if(available) {
            System.out.println("Status      : Available");
        }
        else {
            System.out.println("Status      : Booked");
        }

        System.out.println("----------------------------");
    }
}