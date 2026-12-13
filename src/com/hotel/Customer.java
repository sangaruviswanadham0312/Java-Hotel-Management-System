package com.hotel;

import java.io.Serializable;

class Customer implements Serializable {
    int customerId;
    String customerName;
    String mobileNumber;
    String address;
    Customer(int customerId, String customerName, String mobileNumber, String address) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.mobileNumber = mobileNumber;
        this.address = address;
    }
    void displayCustomer() {
        System.out.println("Customer ID   : " + customerId);
        System.out.println("Customer Name : " + customerName);
        System.out.println("Mobile Number : " + mobileNumber);
        System.out.println("Address       : " + address);
    }
}