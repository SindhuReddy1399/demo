package com.saemushi.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.saemushi.demo.dto.SelectSeatsRequest;
import com.saemushi.demo.entity.Booking;
import com.saemushi.demo.repository.BookingRepository;
import com.saemushi.demo.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private BookingRepository bookingRepository;

     @PostMapping("/select")
    public ResponseEntity<Booking> selectSeats(@RequestBody SelectSeatsRequest request) {
        Booking booking = bookingService.selectAndHoldSeats(
                request.getShowtimeId(),
                request.getSeatIds(),
                request.getUserId());
        return ResponseEntity.ok(booking);
    }

    @PostMapping("/{bookingId}/confirm")
    public ResponseEntity<Booking> confirmBooking(@PathVariable Long bookingId) {
        Booking confirmed = bookingService.confirmBooking(bookingId);
        return ResponseEntity.ok(confirmed);
    }

    @DeleteMapping("/{bookingId}")
    public ResponseEntity<Void> cancelBooking(@PathVariable Long bookingId) {
        bookingService.cancelBooking(bookingId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}")
    public List<Booking> getBookingsByUser(@PathVariable Long userId) {
        return bookingRepository.findByUserId(userId); // add @Autowired BookingRepository to controller
    }
}