package com.flyindia.services;

import java.util.List;

import com.flyindia.model.Flight;

public interface FlightService {
    public List<Flight> searchFlights(String source, String destination);
    public Flight addFlight(Flight flight) ;

    public Flight updateFlight(Flight flight);

    public void deleteFlight(Long id) ;

    public Flight getFlightById(Long id);

    public List<Flight> getAllFlights() ;

}
