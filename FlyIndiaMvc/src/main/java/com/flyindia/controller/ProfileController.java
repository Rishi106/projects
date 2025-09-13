package com.flyindia.controller;

 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

 import com.flyindia.model.Booking;
import com.flyindia.model.User;
import com.flyindia.services.BookingService;
import com.flyindia.services.UserServices;

@Controller
public class ProfileController {

    @Autowired
    private UserServices userService;

    @Autowired
    private BookingService bookingService;

    @GetMapping("/profile")
    public String profilePage(Model model) {
        // For demo purposes — replace with authenticated user ID from session
        Long userId = 1L;

        User user = userService.getUserById(userId);
        List<Booking> bookings = bookingService.getBookingsByUserId(userId);

        model.addAttribute("user", user);
        model.addAttribute("bookings", bookings);

        return "profile"; // This corresponds to profile.html
    }
}


