package com.flyindia.services;

import java.util.List;

import com.flyindia.model.Booking;

public interface BookingService {

    public Booking bookFlight(Long userId, Long flightId, int seatCount) ;

    public void cancelBooking(Long bookingId) ;


    public List<Booking> getBookingsByUser(Long userId) ;

    public List<Booking> getAllBookings() ;
    public List<Booking> getBookingsByUserId(Long userId) ;

}
