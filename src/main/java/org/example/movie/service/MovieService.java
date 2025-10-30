package org.example.movie.service;

import org.example.movie.entity.Movie;
import org.example.movie.repository.MovieRepository;

import java.util.List;
import java.util.Optional;

public class MovieService {

    private MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public void createMovie(String title, boolean available) {
        // Validación: No permitir películas con el mismo título
        Optional<Movie> existing = movieRepository.findByTitle(title);
        if (existing.isPresent()) {
            throw new IllegalArgumentException("Ya existe una película con el título: " + title);
        }

        Movie movie = new Movie(title, available);
        movieRepository.add(movie);
    }

    public List<Movie> getAvailableMovies() {
        return movieRepository.findAvailable();
    }

    public void playMovie(String title) {
        Optional<Movie> movieOpt = movieRepository.findByTitle(title);
        if (movieOpt.isPresent()) {
            movieOpt.get().play();
        } else {
            System.out.println("⚠️ No se encontró la película: " + title);
        }
    }

    public Optional<Movie> findMovieByTitle(String title) {
        return movieRepository.findByTitle(title);
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }
}
