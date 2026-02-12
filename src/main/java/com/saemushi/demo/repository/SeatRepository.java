package com.saemushi.demo.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.saemushi.demo.entity.Seat;
import com.saemushi.demo.entity.Showtime;

import jakarta.persistence.LockModeType;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {

     List<Seat> findByShowtimeId(Long showtimeId);

     List<Seat> findByShowtimeIdAndStatus(Long showtimeId, String status);

     Optional<Seat> findByShowtimeAndRowNumberAndSeatNumber(Showtime showtime, int rowNumber, int seatNumber);

     List<Seat> findByStatusAndHoldExpiryTimeBefore(
            String status, LocalDateTime expiryTime);
            
     @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM Seat s WHERE s.id IN :ids AND s.status = 'AVAILABLE'")
    List<Seat> findAvailableSeatsByIdsForUpdate(List<Long> ids);
}
