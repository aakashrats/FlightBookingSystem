package com.example.FlightBookingSystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties({User.class, Flight.class}) // This is IMPORTANT!
public class FlightBookingSystemApplication {
    public static void main(String[] args) {
        SpringApplication.run(FlightBookingSystemApplication.class, args);
    }
}