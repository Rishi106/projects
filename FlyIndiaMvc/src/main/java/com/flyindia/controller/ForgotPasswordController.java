package com.flyindia.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ForgotPasswordController {

    @GetMapping("/forgot-password")
    public String showForgotPasswordForm() {
        return "forgot-password";  // Return forgot-password.html view
    }

    @PostMapping("/forgot-password")
    public String handleForgotPassword(@RequestParam String email, Model model) {
        // Here, send a reset password link to the user's email address (not implemented)
        model.addAttribute("message", "If the email exists, a reset link has been sent.");
        return "forgot-password";
    }
}
