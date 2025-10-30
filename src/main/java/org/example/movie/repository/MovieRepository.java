package org.example.movie.repository;

import org.example.movie.entity.Movie;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MovieRepository {

    private List<Movie> movies = new ArrayList<>();

    public void add(Movie movie) {
        movies.add(movie);
    }

    public List<Movie> findAll() {
        return new ArrayList<>(movies); // Retorna copia para evitar modificaciones externas
    }

    public Optional<Movie> findByTitle(String title) {
        return movies.stream()
                .filter(movie -> movie.getTitle().equalsIgnoreCase(title))
                .findFirst();
    }

    public List<Movie> findAvailable() {
        List<Movie> available = new ArrayList<>();
        for (Movie movie : movies) {
            if (movie.isAvailable()) {
                available.add(movie);
            }
        }
        return available;
    }

    public boolean remove(String title) {
        return movies.removeIf(movie -> movie.getTitle().equalsIgnoreCase(title));
    }

    public int count() {
        return movies.size();
    }

}
