package com.example.movie.service;

import com.example.movie.model.MovieResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class MoviceServiceImp implements MoviceService{

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public MovieResponse searchMovies(String title) {
        String url = UriComponentsBuilder.fromUriString("https://jsonmock.hackerrank.com/api/moviesdata/search/")
                .queryParam("Title", title)
                .toUriString();
        return restTemplate.getForObject(url, MovieResponse.class);

    }
}
