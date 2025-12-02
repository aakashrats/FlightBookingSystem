package com.example.FlightBookingSystem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties({User.class, Flight.class})
public class FlightBookingAppConfig {

    @Autowired
    private Flight flight;

    @Autowired
    private User user;

    @Bean
    public CommandLineRunner displayFlightDetails() {
        return args -> {
            System.out.println("\n===== Flight Booking System =====");

            System.out.println("Flight: " + flight.getNumber() +
                    " from " + flight.getDeparture() +
                    " to " + flight.getDestination());

            System.out.println("User: " + user.getName() +
                    " from " + user.getAddress().getCity());
        };
    }
}