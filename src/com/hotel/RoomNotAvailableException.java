package com.hotel;

class RoomNotAvailableException extends Exception {
    RoomNotAvailableException(String message) {
        super(message);
    }
}