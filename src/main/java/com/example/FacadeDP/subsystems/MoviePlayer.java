package com.example.FacadeDP.subsystems;

public class MoviePlayer {
    public void loadMovie(String movie) {
        System.out.println("Loading movie: " + movie);
    }

    public void play() {
        System.out.println("Playing movie...");
    }

    public void stop() {
        System.out.println("Stopping movie...");
    }
}
