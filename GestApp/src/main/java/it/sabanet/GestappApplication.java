package it.sabanet;

import it.sabanet.model.StatoProgetto;
import it.sabanet.model.entity.Assegnazione;
import it.sabanet.model.entity.Dipendente;
import it.sabanet.model.entity.Progetto;
import it.sabanet.repository.DipendenteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Scanner;

@SpringBootApplication
public class GestappApplication {
    public static void main(String[] args){
        SpringApplication.run(GestappApplication.class, args);
    }
}
