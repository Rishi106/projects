package com.flyindia.controller;

import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.flyindia.model.Booking;
import com.flyindia.model.Flight;
import com.flyindia.services.BookingService;
import com.flyindia.services.FlightService;
import com.flyindia.services.UserServices;

@Controller
@RequestMapping("/bookings")
public class BookingMvcController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private FlightService flightService;

    @Autowired
    private UserServices userService;

    @GetMapping("/book/{flightId}")
    public String showBookingForm(@PathVariable Long flightId, Model model) {
        Flight flight = flightService.getFlightById(flightId);
        model.addAttribute("flight", flight);
        model.addAttribute("booking", new Booking());
        return "book-flight";  // book-flight.html
    }

    @PostMapping("/book")
    public String processBooking(@RequestParam Long userId,
                                 @RequestParam Long flightId,
                                 @RequestParam int seatCount,
                                 Model model) {
        Booking booking = bookingService.bookFlight(userId, flightId, seatCount);
        model.addAttribute("booking", booking);
        return "booking-confirmation";  // booking-confirmation.html
    }

    @GetMapping("/user/{userId}")
    public String viewUserBookings(@PathVariable Long userId, Model model) {
        List<Booking> bookings = bookingService.getBookingsByUser(userId);
        model.addAttribute("bookings", bookings);
        return "my-bookings";  // my-bookings.html
    }
    

    @GetMapping("/cancel/{id}")
    public String cancelBooking(@PathVariable Long id) {
        bookingService.cancelBooking(id);
        return "redirect:/bookings/user/1";  // Hardcoded userId; replace with session logic
    }
    @GetMapping("/my-bookings")
    public String myBookings(Model model) {
        List<Booking> bookings = bookingService.getBookingsByUserId(1L); // example
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        
        bookings.forEach(b -> {
            if (b.getBookingDate() != null) {
                b.setFormattedDate(b.getBookingDate().format(formatter));
            }
        });

        model.addAttribute("bookings", bookings);
        return "my-bookings";
    }

}

