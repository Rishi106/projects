package com.flyindia.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.flyindia.model.User;
import com.flyindia.services.UserServices;


@Controller
public class UserMvcController {

    @Autowired
    private UserServices userService;

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new User());
        return "register";  // returns register.html
    }

    @PostMapping("/register")
    public String processRegistration(@ModelAttribute User user, Model model) {
        user.setRole("USER");
        userService.registerUser(user);
        model.addAttribute("message", "Registered successfully");
        return "login";  // redirect to login.html
    }

    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("user", new User());
        return "login"; // login.html
    }

    @PostMapping("/login")
    public String processLogin(@ModelAttribute User user, Model model) {
        var existingUser = userService.findByEmail(user.getEmail());
        if (existingUser.isPresent() && existingUser.get().getPassword().equals(user.getPassword())) {
            model.addAttribute("user", existingUser.get());
            return "redirect:/flights";  // home or dashboard
        } else {
            model.addAttribute("error", "Invalid email or password");
            return "login";
        }
    }
}

