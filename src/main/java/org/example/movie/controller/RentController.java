package org.example.movie.controller;

import org.example.movie.MovieStore;

public class RentController {

    private MovieStore movieStore;

    // El controlador conoce el dominio, pero no la UI
    public RentController() {
        this.movieStore = new MovieStore();
    }

    public void rentMovie(String title) {
        if(movieStore.findMovieByTitle(title) != null){
            System.out.println("Rent movie " + title);

        }else {
            System.out.println("Rent movie not found");
        }
    }


}
