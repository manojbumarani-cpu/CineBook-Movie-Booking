package com.example.demo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class Booking {
    private String id;
    private String movieTitle;
    private double price;
    private String timestamp;
    private String seatNumber;
    private String customerName; // Tracks who owns this ticket

    public Booking(String movieTitle, double price, String seatNumber, String customerName) {
        this.id = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.movieTitle = movieTitle;
        this.price = price;
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.seatNumber = seatNumber;
        this.customerName = customerName;
    }

    // Getters
    public String getId() { return id; }
    public String getMovieTitle() { return movieTitle; }
    public double getPrice() { return price; }
    public String getTimestamp() { return timestamp; }
    public String getSeatNumber() { return seatNumber; }
    public String getCustomerName() { return customerName; }
}