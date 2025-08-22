package com.example.movie.controller;

import com.example.movie.model.MovieResponse;
import com.example.movie.service.MoviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RequestMapping("/api/movies")
@RestController
public class MovieController {

    private MoviceService movieService;

    @Autowired
    public MovieController(MoviceService movieService) {
        this.movieService = movieService;
    }

    @GetMapping("/search")
    public MovieResponse searchMovies(@RequestParam String title){
        return movieService.searchMovies(title);
    }
}
