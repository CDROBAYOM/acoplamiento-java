package org.example.movie.controller;

import org.example.movie.entity.Movie;
import org.example.movie.service.MovieService;

import java.util.List;

public class MovieController {

    private MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    public void showAvailableMovies() {
        List<Movie> available = movieService.getAvailableMovies();
        System.out.println("\n🎬 Películas disponibles:");
        if (available.isEmpty()) {
            System.out.println("  No hay películas disponibles");
        } else {
            for (Movie movie : available) {
                System.out.println("  - " + movie.getTitle());
            }
        }
    }

    public void showAllMovies() {
        List<Movie> all = movieService.getAllMovies();
        System.out.println("\n📚 Todas las películas:");
        if (all.isEmpty()) {
            System.out.println("  No hay películas registradas");
        } else {
            for (Movie movie : all) {
                System.out.println("  - " + movie.toString());
            }
        }
    }

    public void createMovie(String title, boolean available) {
        try {
            movieService.createMovie(title, available);
            System.out.println("✅ Película creada: " + title);
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    public void playMovie(String title) {
        movieService.playMovie(title);
    }

}
