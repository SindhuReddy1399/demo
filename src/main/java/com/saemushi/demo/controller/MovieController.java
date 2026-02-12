package com.saemushi.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.saemushi.demo.entity.Movie;
import com.saemushi.demo.entity.Seat;
import com.saemushi.demo.entity.Showtime;
import com.saemushi.demo.service.MovieService;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    @Autowired
    private MovieService movieService;

    @GetMapping
    public List<Movie> getAllMovies() {
        return movieService.getAllMovies();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable Long id) {
        Movie movie = movieService.getMovieById(id);
        return ResponseEntity.ok(movie);
    }

    @GetMapping("/{movieId}/showtimes")
    public List<Showtime> getShowtimesForMovie(@PathVariable Long movieId) {
        return movieService.getShowtimesForMovie(movieId);
    }

    @GetMapping("/showtimes/{showtimeId}/seats")
    public List<Seat> getSeatsForShowtime(@PathVariable Long showtimeId) {
        return movieService.getSeatsForShowtime(showtimeId);   
    }
}
