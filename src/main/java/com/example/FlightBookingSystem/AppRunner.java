package com.example.FlightBookingSystem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AppRunner implements CommandLineRunner {

    @Autowired
    private Flight flight;

    @Autowired
    private User user;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("\n===== Flight Booking System =====");

        System.out.println("\n=== Flight Details ===");
        System.out.println(flight);

        System.out.println("\n=== User Details ===");
        System.out.println(user);

        // Safe way to access address
        if (user.getAddress() != null) {
            System.out.println("\n=== Address Details ===");
            System.out.println("Street: " + user.getAddress().getStreet());
            System.out.println("City: " + user.getAddress().getCity());
            System.out.println("State: " + user.getAddress().getState());
            System.out.println("Zip Code: " + user.getAddress().getZipCode());
        } else {
            System.out.println("Address is null!");
        }
    }
}