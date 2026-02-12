package com.saemushi.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.saemushi.demo.entity.Movie;
import com.saemushi.demo.entity.Seat;
import com.saemushi.demo.entity.Showtime;
import com.saemushi.demo.entity.Theater;
import com.saemushi.demo.repository.MovieRepository;
import com.saemushi.demo.repository.SeatRepository;
import com.saemushi.demo.repository.ShowtimeRepository;
import com.saemushi.demo.repository.TheaterRepository;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private ShowtimeRepository ShowtimeRepository;

    @Autowired
    private TheaterRepository theaterRepository;

    @Autowired
    private SeatRepository seatRepository;

     public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

     public Movie getMovieById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));
    }

     public List<Showtime> getShowtimesForMovie(Long movieId) {
        return ShowtimeRepository.findByMovieId(movieId);
    }

     public List<Theater> getAllTheaters() {
        return theaterRepository.findAll();
    }

    public List<Seat> getSeatsForShowtime(Long showtimeId) {
    return seatRepository.findByShowtimeId(showtimeId);
}
}
