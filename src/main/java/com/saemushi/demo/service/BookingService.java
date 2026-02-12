package com.saemushi.demo.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import com.saemushi.demo.entity.Booking;
import com.saemushi.demo.entity.Seat;
import com.saemushi.demo.entity.Showtime;
import com.saemushi.demo.repository.BookingRepository;
import com.saemushi.demo.repository.SeatRepository;
import com.saemushi.demo.repository.ShowtimeRepository;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private SeatRepository seatRepository;

    @Autowired
    private ShowtimeRepository showtimeRepository;

    private static final int HOLD_MINUTES = 10;

    @Transactional
    //(isolation = Isolation.SERIALIZABLE)
    public Booking selectAndHoldSeats(Long showtimeId, List<Long> seatIds, Long userId) {

        Showtime showtime = showtimeRepository.findById(showtimeId)
                .orElseThrow(() -> new RuntimeException("Showtime not found"));

       // List<Seat> seats = seatRepository.findAllById(seatIds);

        // Row locking
         List<Seat> seats = seatRepository.findAvailableSeatsByIdsForUpdate(seatIds);

        if (seats.size() != seatIds.size()) {
            throw new RuntimeException("Some seats not found");
        }

        if (seatIds.size() > 6) {
            throw new RuntimeException("Maximum 6 seats per booking");
        }

        List<Seat> heldSeats = new ArrayList<>();
        double totalPrice = 0.0;

        for (Seat seat : seats) {
            if (!seat.getShowtime().getId().equals(showtimeId)) {
                throw new RuntimeException("Seat does not belong to this showtime");
            }

            if (!"AVAILABLE".equals(seat.getStatus())) {
                throw new RuntimeException(
                        "Seat " + seat.getRowNumber() + "-" + seat.getSeatNumber() + " is not available");
            }

            seat.setStatus("HELD");
            seat.setHoldExpiryTime(LocalDateTime.now().plusMinutes(HOLD_MINUTES));
            heldSeats.add(seat);

            totalPrice += "PREMIUM".equals(seat.getSeatType()) ? 15.0 : 10.0;
        }

        seatRepository.saveAll(heldSeats);

        Booking booking = new Booking();
        booking.setUserId(userId);
        booking.setShowtime(showtime);
        booking.setSeatIds(seatIds);
        booking.setStatus("SEAT_SELECTION");
        booking.setTotalAmount(totalPrice);
        booking.setCreatedAt(LocalDateTime.now());

        return bookingRepository.save(booking);
    }

    @Transactional
    public Booking confirmBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (!"SEAT_SELECTION".equals(booking.getStatus())) {
            throw new RuntimeException("Booking is not in selection state");
        }

        List<Seat> seats = seatRepository.findAllById(booking.getSeatIds());

        LocalDateTime now = LocalDateTime.now();
        for (Seat seat : seats) {
            if (!"HELD".equals(seat.getStatus())
                    || (seat.getHoldExpiryTime() != null && seat.getHoldExpiryTime().isBefore(now))) {
                throw new RuntimeException("Some seats expired or no longer held");
            }

            seat.setStatus("BOOKED");
            seat.setHoldExpiryTime(null);
        }

        seatRepository.saveAll(seats);

        booking.setStatus("CONFIRMED");
        return bookingRepository.save(booking);
    }

    @Transactional
    public void cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if ("CANCELLED".equals(booking.getStatus())) {
            throw new RuntimeException("Booking already cancelled");
        }

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime showStart = booking.getShowtime().getStartTime();
        if (showStart.isBefore(now) || showStart.minusHours(3).isBefore(now)) {
            throw new RuntimeException("Cannot cancel after showtime started or within 3 hours");
        }

        List<Seat> seats = seatRepository.findAllById(booking.getSeatIds());
        for (Seat seat : seats) {
            seat.setStatus("AVAILABLE");
            seat.setHoldExpiryTime(null);
        }
        seatRepository.saveAll(seats);

        booking.setStatus("CANCELLED");
        bookingRepository.save(booking);

        System.out.println("Refund initiated for booking " + bookingId);
    }

    @Scheduled(fixedRate = 60000)
    @Transactional
    public void releaseExpiredHolds() {
        LocalDateTime now = LocalDateTime.now();

        List<Seat> expiredSeats = seatRepository.findByStatusAndHoldExpiryTimeBefore("HELD", now);

        if (!expiredSeats.isEmpty()) {
            for (Seat seat : expiredSeats) {
                seat.setStatus("AVAILABLE");
                seat.setHoldExpiryTime(null);
            }
            seatRepository.saveAll(expiredSeats);
            System.out.println("Released " + expiredSeats.size() + " expired seats");
        }
    }
}
