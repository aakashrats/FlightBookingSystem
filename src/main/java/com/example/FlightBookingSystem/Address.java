package com.example.FlightBookingSystem;

import lombok.Data;

@Data
public class Address {
    private String street;
    private String city;
    private String state;
    private Integer zipCode;

    // Add toString() for better display
    @Override
    public String toString() {
        return String.format("%s, %s, %s %d", street, city, state, zipCode);
    }
}