package com.example.FlightBookingSystem;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "user")
public class User {
    private int id;
    private String name;
    private Address address;

    // Add toString() for better display
    @Override
    public String toString() {
        return String.format("User[id=%d, name=%s, address=%s]",
                id, name, address != null ? address.toString() : "null");
    }
}