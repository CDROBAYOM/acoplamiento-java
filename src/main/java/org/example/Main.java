package org.example;

import org.example.movie.controller.MovieController;
import org.example.movie.controller.RentController;
import org.example.movie.repository.MovieRepository;
import org.example.movie.repository.RentalRepository;
import org.example.movie.service.MovieService;
import org.example.movie.service.RentService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        // 1. CAPA DE PERSISTENCIA - Repositorios (compartidos)
        MovieRepository movieRepository = new MovieRepository();
        RentalRepository rentalRepository = new RentalRepository();

        // 2. CAPA DE NEGOCIO - Servicios
        MovieService movieService = new MovieService(movieRepository);
        RentService rentService = new RentService(movieRepository, rentalRepository);

        // 3. CAPA DE PRESENTACIÓN - Controladores
        MovieController movieController = new MovieController(movieService);
        RentController rentalController = new RentController();

        // ========================================
        // DEMOSTRACIÓN DEL SISTEMA
        // ========================================

        System.out.println("=".repeat(50));
        System.out.println("🎬 SISTEMA DE GESTIÓN DE PELÍCULAS Y ALQUILERES");
        System.out.println("=".repeat(50));

        // Crear películas
        movieController.createMovie("IT", true);
        movieController.createMovie("Tenet", true);
        movieController.createMovie("Interstellar", true);
        movieController.createMovie("The Matrix", false);

        // Mostrar disponibles
        movieController.showAvailableMovies();

        // Reproducir películas
        System.out.println("\n--- Reproducción de películas ---");
        movieController.playMovie("Tenet");
        movieController.playMovie("Interstellar");
        movieController.playMovie("The Matrix"); // No disponible

        // Rentar películas
        System.out.println("\n--- Proceso de alquiler ---");
        rentalController.rentMovie("IT");
        rentalController.rentMovie("Tenet");
        rentalController.rentMovie("IT"); // Ya rentada, debe fallar

        // Ver estado después de rentar
        movieController.showAllMovies();

        // Intentar reproducir película rentada
        System.out.println("\n--- Intentar reproducir película rentada ---");
        movieController.playMovie("IT");

        // Devolver película
        System.out.println("\n--- Devolución de películas ---");

        // Ver estado final
        movieController.showAllMovies();

    }
}
