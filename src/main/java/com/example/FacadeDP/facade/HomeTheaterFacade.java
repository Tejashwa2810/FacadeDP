package com.example.FacadeDP.facade;

import com.example.FacadeDP.subsystems.Lights;
import com.example.FacadeDP.subsystems.MoviePlayer;
import com.example.FacadeDP.subsystems.SoundSystem;
import com.example.FacadeDP.subsystems.TV;

public class HomeTheaterFacade {
    private Lights lights;
    private MoviePlayer moviePlayer;
    private TV tv;
    private SoundSystem soundSystem;

    public HomeTheaterFacade(Lights lights, MoviePlayer moviePlayer, TV tv, SoundSystem soundSystem){
        this.lights = lights;
        this.moviePlayer = moviePlayer;
        this.tv = tv;
        this.soundSystem = soundSystem;
    }

    public void watchMovie(String movie){
        System.out.println("Get Ready to watch the movie " + movie);

        lights.dimLights();
        tv.on();
        tv.setInput("hdmi");
        moviePlayer.play();
        soundSystem.onn();
        soundSystem.volume(15);
    }

    public void stopMovie(){
        System.out.println("Stopping the movie");

        lights.onn();
        moviePlayer.stop();
        soundSystem.off();
        tv.off();
    }
}
