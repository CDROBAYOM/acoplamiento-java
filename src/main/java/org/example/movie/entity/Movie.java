package org.example.movie.entity;

public class Movie {

    private String title;
    private Boolean available;

    public Movie(String title, boolean available) {
        this.title = title;
        this.available = available;
    }

    public  String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }

    public void play() {
        if (available) {
            System.out.println("▶️ Reproduciendo: " + title);
        } else {
            System.out.println("❌ La película " + title + " no está disponible.");
        }
    }

    public boolean rent() {
        if (!available) {
            return false;
        }
        this.available = false;
        return true;
    }

    public void returnMovie() {
        this.available = true;
    }

}
