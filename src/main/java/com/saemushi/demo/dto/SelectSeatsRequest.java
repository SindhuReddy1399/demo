package com.saemushi.demo.dto;

import java.util.List;

import lombok.Data;

@Data
public class SelectSeatsRequest {
    private Long showtimeId;
    private List<Long> seatIds;
    private Long userId;

    // Getters & setters (or use Lombok @Data)
    public Long getShowtimeId() { return showtimeId; }
    public void setShowtimeId(Long showtimeId) { this.showtimeId = showtimeId; }

    public List<Long> getSeatIds() { return seatIds; }
    public void setSeatIds(List<Long> seatIds) { this.seatIds = seatIds; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
}
