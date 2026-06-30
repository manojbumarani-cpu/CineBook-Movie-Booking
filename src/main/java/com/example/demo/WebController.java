package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class WebController {

    private static List<Movie> movieList = new ArrayList<>();
    private static List<Booking> bookingHistory = new ArrayList<>();
    private static String currentUser = "Guest User";

    private static double totalRevenue = 0.0;
    private static int totalTicketsSold = 0;

    static {
        movieList.add(new Movie(1, "Coolie", 50, 200, 8.4, "10:00 AM", "🎬"));
        movieList.add(new Movie(2, "Leo", 40, 250, 8.9, "1:00 PM", "🦁"));
        movieList.add(new Movie(3, "KGF 2", 60, 220, 8.2, "4:00 PM", "⚔️"));
        movieList.add(new Movie(4, "Kantara", 45, 180, 9.0, "7:00 PM", "🌿"));
        movieList.add(new Movie(5, "Pushpa 2", 35, 230, 8.6, "9:00 PM", "🔥"));
    }

    @GetMapping("/booking")
    public String viewMovies(Model model) {
        model.addAttribute("movies", movieList);
        model.addAttribute("user", currentUser);
        return "booking";
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam("username") String username) {
        if (username != null && !username.trim().isEmpty()) {
            currentUser = username;
        }
        return "redirect:/booking";
    }

    @PostMapping("/book")
    public String bookTicket(@RequestParam("movieId") int movieId, 
                             @RequestParam(value = "selectedSeat", required = false) String selectedSeat,
                             @RequestParam(value = "promoCode", required = false) String promoCode, 
                             Model model) {
        
        // SAFE CHECK: If no seat was selected, return an error message immediately instead of crashing
        if (selectedSeat == null || selectedSeat.trim().isEmpty() || selectedSeat.equalsIgnoreCase("None")) {
            model.addAttribute("message", "Error: Please select a visual seat grid position before confirming!");
            model.addAttribute("movies", movieList);
            model.addAttribute("user", currentUser);
            return "booking";
        }

        String message = "";
        for (Movie movie : movieList) {
            if (movie.getId() == movieId) {
                if (movie.getAvailableSeats() > 0) {
                    
                    double finalPrice = movie.getPrice();
                    if (selectedSeat.toUpperCase().startsWith("C")) { 
                        finalPrice += 50.0; 
                    }

                    boolean promoApplied = false;
                    if (promoCode != null && promoCode.trim().equalsIgnoreCase("CINE50")) {
                        finalPrice = Math.max(0, finalPrice - 50.0);
                        promoApplied = true;
                    }

                    movie.setAvailableSeats(movie.getAvailableSeats() - 1);
                    
                    totalTicketsSold += 1;
                    totalRevenue += finalPrice;

                    message = "Success! Seat " + selectedSeat + " reserved for " + movie.getTitle() + ".";
                    if (promoApplied) { message += " Coupon applied (-₹50)!"; }
                    
                    bookingHistory.add(new Booking(movie.getTitle(), finalPrice, selectedSeat, currentUser));
                } else {
                    message = "Sorry, " + movie.getTitle() + " is sold out!";
                }
                break;
            }
        }
        model.addAttribute("message", message);
        model.addAttribute("movies", movieList);
        model.addAttribute("user", currentUser);
        return "booking";
    }

    @GetMapping("/history")
    public String viewHistory(Model model) {
        model.addAttribute("history", bookingHistory);
        model.addAttribute("user", currentUser);
        model.addAttribute("revenue", totalRevenue);
        model.addAttribute("salesCount", totalTicketsSold);
        return "history";
    }

    @PostMapping("/cancel")
    public String cancelTicket(@RequestParam("bookingId") String bookingId, Model model) {
        Booking ticketToRemove = null;
        for (Booking b : bookingHistory) {
            if (b.getId().equals(bookingId)) {
                ticketToRemove = b;
                break;
            }
        }

        if (ticketToRemove != null) {
            for (Movie movie : movieList) {
                if (movie.getTitle().equals(ticketToRemove.getMovieTitle())) {
                    movie.setAvailableSeats(movie.getAvailableSeats() + 1);
                    break;
                }
            }
            totalTicketsSold -= 1;
            totalRevenue -= ticketToRemove.getPrice();
            bookingHistory.remove(ticketToRemove);
        }

        model.addAttribute("history", bookingHistory);
        model.addAttribute("user", currentUser);
        model.addAttribute("revenue", totalRevenue);
        model.addAttribute("salesCount", totalTicketsSold);
        return "history";
    }
}