package org.example.movie.entity;

import java.time.LocalDateTime;

public class Rental {

    private Movie movie;
    private LocalDateTime rentDate;
    private LocalDateTime returnDate;
    private boolean active;

    public Rental(Movie movie) {
        this.movie = movie;
        this.rentDate = LocalDateTime.now();
        this.active = true;
        this.returnDate = null;
    }

    public Movie getMovie() {
        return movie;
    }

    public LocalDateTime getRentDate() {
        return rentDate;
    }

    public boolean isActive() {
        return active;
    }

    /**
     * Finaliza el alquiler y devuelve la película
     */
    public void returnRental() {
        if (active) {
            this.returnDate = LocalDateTime.now();
            this.active = false;
            movie.returnMovie(); // Delega a Movie el cambio de disponibilidad
        }
    }

    public LocalDateTime getReturnDate() {
        return returnDate;
    }

    @Override
    public String toString() {
        return "Rental{" +
                "movie=" + movie.getTitle() +
                ", rentDate=" + rentDate +
                ", active=" + active +
                '}';
    }
}
