package com.flyindia.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.flyindia.model.Flight;
import com.flyindia.services.FlightService;

@Controller
@RequestMapping("/flights")
public class FlightMvcController {

    @Autowired
    private FlightService flightService;

    @GetMapping
    public String showAllFlights(Model model) {
        List<Flight> flights = flightService.getAllFlights();
        model.addAttribute("flights", flights);
        return "flights";  // flights.html
    }

    @GetMapping("/search")
    public String searchFlights(@RequestParam String source, @RequestParam String destination, Model model) {
        List<Flight> flights = flightService.searchFlights(source, destination);
        model.addAttribute("flights", flights);
        return "flights";  // same view with results
    }

    @GetMapping("/add")
    public String showAddFlightForm(Model model) {
        model.addAttribute("flight", new Flight());
        return "add-flight";  // add-flight.html
    }

    @PostMapping("/add")
    public String processAddFlight(@ModelAttribute Flight flight, Model model) {
        flightService.addFlight(flight);
        return "redirect:/flights";
    }

    @GetMapping("/delete/{id}")
    public String deleteFlight(@PathVariable Long id) {
        flightService.deleteFlight(id);
        return "redirect:/flights";
    }
}

