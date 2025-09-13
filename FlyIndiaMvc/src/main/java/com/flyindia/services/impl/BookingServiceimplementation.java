package com.flyindia.services.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flyindia.model.Booking;
import com.flyindia.model.Flight;
import com.flyindia.model.User;
import com.flyindia.repository.BookingRepository;
import com.flyindia.repository.FlightRepository;
import com.flyindia.repository.UserRepository;
import com.flyindia.services.BookingService;

@Service
public class BookingServiceimplementation implements BookingService {

	@Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Booking bookFlight(Long userId, Long flightId, int seatCount) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new RuntimeException("Flight not found"));

        if (flight.getSeatsAvailable() < seatCount) {
            throw new RuntimeException("Not enough seats available");
        }

        flight.setSeatsAvailable(flight.getSeatsAvailable() - seatCount);
        flightRepository.save(flight);

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setFlight(flight);
        booking.setSeatCount(seatCount);
        booking.setBookingDate(LocalDateTime.now());
        booking.setStatus("CONFIRMED");

        return bookingRepository.save(booking);
    }
    @Override
    public void cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (!booking.getStatus().equals("CONFIRMED")) {
            throw new RuntimeException("Booking is not active");
        }

        Flight flight = booking.getFlight();
        flight.setSeatsAvailable(flight.getSeatsAvailable() + booking.getSeatCount());
        flightRepository.save(flight);

        booking.setStatus("CANCELLED");
        bookingRepository.save(booking);
    }

    @Override
    public List<Booking> getBookingsByUser(Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    public List<Booking> getBookingsByUserId(Long userId) {
        return bookingRepository.findByUserId(userId);
    }
 
   
}
