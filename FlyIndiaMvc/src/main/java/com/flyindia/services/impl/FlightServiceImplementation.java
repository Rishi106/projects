package com.flyindia.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flyindia.model.Flight;
import com.flyindia.repository.FlightRepository;
import com.flyindia.services.FlightService;

@Service
public class FlightServiceImplementation  implements FlightService{

	 @Autowired
	    private FlightRepository flightRepository;

	 	@Override
	    public List<Flight> searchFlights(String source, String destination) {
	        return flightRepository.findBySourceAndDestination(source, destination);
	    }
	 	@Override
	    public Flight addFlight(Flight flight) {
	        return flightRepository.save(flight);
	    }
	 	@Override
	    public Flight updateFlight(Flight flight) {
	        return flightRepository.save(flight);
	    }
	 	@Override
	    public void deleteFlight(Long id) {
	        flightRepository.deleteById(id);
	    }
	 	@Override
	    public Flight getFlightById(Long id) {
	        return flightRepository.findById(id).orElseThrow(() -> new RuntimeException("Flight not found"));
	    }
	 	@Override
	    public List<Flight> getAllFlights() {
	        return flightRepository.findAll();
	    }
	}

