package com.hotel;

import java.util.Scanner;
import java.io.IOException;

public class HotelManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HotelServiceImpl service;

        try {

            service = new HotelServiceImpl(sc);
        }
        catch(IOException | ClassNotFoundException e) {

            System.out.println("Unable to Load Hotel Data");

            sc.close();
            return;
        }

        int choice = 0;

        do {

            System.out.println();
            System.out.println("======================================");
            System.out.println("          GRAND ROYAL HOTEL");
            System.out.println("       HOTEL MANAGEMENT SYSTEM");
            System.out.println("======================================");

            System.out.println("1. Add Room");
            System.out.println("2. Display Available Rooms");
            System.out.println("3. Book Room");
            System.out.println("4. Customer Registration");
            System.out.println("5. Customer Check In");
            System.out.println("6. Customer Check Out");
            System.out.println("7. Search Booking");
            System.out.println("8. Cancel Booking");
            System.out.println("9. Generate Bill");
            System.out.println("10. Display All Bookings");
            System.out.println("11. Display All Rooms");
            System.out.println("12. Exit");

            System.out.println("======================================");

            System.out.println("Enter Your Choice");

            try {

                choice = Integer.parseInt(sc.nextLine());

                switch(choice) {

                    case 1:
                        service.addRoom();
                        break;

                    case 2:
                        service.displayAvailableRooms();
                        break;

                    case 3:
                        service.bookRoom();
                        break;

                    case 4:
                        service.registerCustomer();
                        break;

                    case 5:
                        service.checkIn();
                        break;

                    case 6:
                        service.checkOut();
                        break;

                    case 7:
                        service.searchBooking();
                        break;

                    case 8:
                        service.cancelBooking();
                        break;

                    case 9:
                        service.generateBill();
                        break;

                    case 10:
                        service.displayAllBookings();
                        break;

                    case 11:
                        service.displayAllRooms();
                        break;

                    case 12:
                        service.saveData();
                        System.out.println("Thank You");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }
            }
            catch(NumberFormatException e) {

                System.out.println("Please Enter Valid Number");
            }
            catch(RoomNotAvailableException e) {

                System.out.println(e.getMessage());
            }
            catch(BookingNotFoundException e) {

                System.out.println(e.getMessage());
            }

        }while(choice != 12);

        sc.close();
    }
}