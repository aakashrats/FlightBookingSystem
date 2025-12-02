package com.example.FlightBookingSystem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;

@Component
public class FlightProperties {

    @Autowired
    private Flight flight;

    @Autowired
    private User user;

    @PostConstruct
    public void display() {
        System.out.println("\n===== Flight Booking System =====");

        System.out.println("\n=== Flight Details ===");
        if (flight != null) {
            System.out.println("Number: " + flight.getNumber());
            System.out.println("Departure: " + flight.getDeparture());
            System.out.println("Destination: " + flight.getDestination());
            System.out.println("Price: " + flight.getPrice());
        } else {
            System.out.println("Flight is null!");
        }

        System.out.println("\n=== User Details ===");
        if (user != null) {
            System.out.println("ID: " + user.getId());
            System.out.println("Name: " + user.getName());

            if (user.getAddress() != null) {
                System.out.println("Address: " + user.getAddress());
            } else {
                System.out.println("Address is null!");
            }
        } else {
            System.out.println("User is null!");
        }
    }
}