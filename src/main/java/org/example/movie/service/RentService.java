package org.example.movie.service;

import org.example.movie.entity.Movie;
import org.example.movie.entity.Rental;
import org.example.movie.repository.MovieRepository;
import org.example.movie.repository.RentalRepository;

import java.util.List;
import java.util.Optional;

public class RentService {

    private MovieRepository movieRepository;
    private RentalRepository rentalRepository;

    public RentService(MovieRepository movieRepository, RentalRepository rentalRepository) {
        this.movieRepository = movieRepository;
        this.rentalRepository = rentalRepository;
    }


    public boolean rentMovie(String title) {
        Optional<Movie> movieOpt = movieRepository.findByTitle(title);

        if (!movieOpt.isPresent()) {
            System.out.println("❌ Película no encontrada: " + title);
            return false;
        }

        Movie movie = movieOpt.get();

        if (!movie.isAvailable()) {
            System.out.println("❌ La película '" + title + "' no está disponible para rentar");
            return false;
        }

        boolean rented = movie.rent();

        if (rented) {
            Rental rental = new Rental(movie);
            rentalRepository.add(rental);
            System.out.println("✅ Película rentada: " + title);
            return true;
        }

        return false;
    }

    public boolean returnMovie(String title) {
        List<Rental> movieRentals = rentalRepository.findByMovie(title);

        // Buscar el alquiler activo de esta película
        Optional<Rental> activeRental = movieRentals.stream()
                .filter(Rental::isActive)
                .findFirst();

        if (!activeRental.isPresent()) {
            System.out.println("❌ No hay alquiler activo para: " + title);
            return false;
        }

        // Finalizar el alquiler
        activeRental.get().returnRental();
        System.out.println("✅ Película devuelta: " + title);
        return true;
    }

    public List<Rental> getActiveRentals() {
        return rentalRepository.findActive();
    }

    public List<Rental> getAllRentals() {
        return rentalRepository.findAll();
    }

}
