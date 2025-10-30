package org.example.movie.repository;

import org.example.movie.entity.Rental;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RentalRepository {

    private List<Rental> rentals = new ArrayList<>();


    public void add(Rental rental) {
        rentals.add(rental);
    }

    public List<Rental> findAll() {
        return new ArrayList<>(rentals);
    }

    public List<Rental> findActive() {
        return rentals.stream()
                .filter(Rental::isActive)
                .collect(Collectors.toList());
    }

    public List<Rental> findByMovie(String movieTitle) {
        return rentals.stream()
                .filter(rental -> rental.getMovie().getTitle().equalsIgnoreCase(movieTitle))
                .collect(Collectors.toList());
    }

    public int count() {
        return rentals.size();
    }

}
