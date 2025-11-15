package org.example.movieapi.service;

import org.example.movieapi.exception.ResourceNotFoundException;
import org.example.movieapi.model.Movie;
import org.example.movieapi.repository.MovieRepository;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public Movie getMovieById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id " + id));
    }

    public Movie createMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    public Movie updateMovie(Long id, Movie movieDetails) {
        Movie movie=getMovieById(id);
        movie.setDirector(movie.getDirector());
        movie.setGenre(movie.getGenre());
        movie.setTitle(movie.getTitle());
        movie.setReleaseYear(movie.getReleaseYear());
        movie.setImdbRating(movie.getImdbRating());
        return movieRepository.save(movie);

    }

    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);
    }

    public List<Movie> searchByTitle(String q) {
        return movieRepository.findByTitleContainingIgnoreCase(q);
    }


}
