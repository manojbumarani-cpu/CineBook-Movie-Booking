package com.example.demo;

public class Movie {
    private int id;
    private String title;
    private int availableSeats;
    private double price;
    private double rating;
    private String time;
    private String emoji; // Simple placeholder for your icon visuals

    public Movie(int id, String title, int availableSeats, double price, double rating, String time, String emoji) {
        this.id = id;
        this.title = title;
        this.availableSeats = availableSeats;
        this.price = price;
        this.rating = rating;
        this.time = time;
        this.emoji = emoji;
    }

    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }
    public double getPrice() { return price; }
    public double getRating() { return rating; }
    public String getTime() { return time; }
    public String getEmoji() { return emoji; }
}