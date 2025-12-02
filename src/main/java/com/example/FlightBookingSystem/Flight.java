package com.example.FlightBookingSystem;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "flight")
public class Flight {
    private String number;
    private String departure;
    private String destination;
    private Double price;

    // Add toString() for better display
    @Override
    public String toString() {
        return String.format("Flight[number=%s, departure=%s, destination=%s, price=%.2f]",
                number, departure, destination, price);
    }
}