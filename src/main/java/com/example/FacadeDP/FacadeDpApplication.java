package com.example.FacadeDP;

import com.example.FacadeDP.facade.HomeTheaterFacade;
import com.example.FacadeDP.subsystems.Lights;
import com.example.FacadeDP.subsystems.MoviePlayer;
import com.example.FacadeDP.subsystems.SoundSystem;
import com.example.FacadeDP.subsystems.TV;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

public class FacadeDpApplication {

	public static void main(String[] args) {
        Lights lights = new Lights();
        MoviePlayer moviePlayer = new MoviePlayer();
        SoundSystem soundSystem = new SoundSystem();
        TV tv = new TV();

        HomeTheaterFacade homeTheaterFacade = new HomeTheaterFacade(lights, moviePlayer, tv, soundSystem);

        homeTheaterFacade.watchMovie("Avengers");
	}

}
