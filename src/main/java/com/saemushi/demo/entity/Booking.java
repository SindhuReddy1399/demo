package com.saemushi.demo.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;   

    @ManyToOne
    @JoinColumn(name = "showtime_id")
    private Showtime showtime;

    @ElementCollection
    private List<Long> seatIds = new ArrayList<>();

    private String status;   

    private double totalAmount;

    private LocalDateTime createdAt;
}