package com.parking.exception;

public class NoSpotAvailableException extends ParkingException {
    public NoSpotAvailableException(String message) {
        super(message);
    }
}
