package org.example.movie;

import org.example.movie.entity.Movie;

import java.util.ArrayList;
import java.util.List;

public class MovieStore {

    private List<Movie> movies = new ArrayList<>();

    public void addMovie(String tittle, Boolean available) {
        Movie movie = new Movie(tittle, available);
        movies.add(movie);
    }

    public List<Movie> getAvailableMovies() {
        List<Movie> availableMovies = new ArrayList<>();
        for (Movie movie : movies) {
            if (movie.isAvailable()) {
                availableMovies.add(movie);
            }
        }
        return availableMovies;
    }

    public Movie findMovieByTitle(String title) {
        List<Movie> availableMovies = this.getAvailableMovies();
        System.out.println("Rent movie by title " + title);
        if(availableMovies.isEmpty()){
            System.out.println("Not movie");
        }
        for (Movie movie : availableMovies) {
            System.out.println("- " + movie.getTitle());
            if (movie.getTitle().equalsIgnoreCase(title)) {
                return movie;
            }
        }
        return null;
    }
}
