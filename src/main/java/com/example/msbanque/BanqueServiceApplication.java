package com.example.msbanque;

import com.example.msbanque.entities.CompteBancaire;
import com.example.msbanque.entities.TypeCompteBancaire;
import com.example.msbanque.repositories.CompteBancaireRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class BanqueServiceApplication {

  public static void main(String[] args) {
    SpringApplication.run(BanqueServiceApplication.class, args);
  }

  @Bean
  CommandLineRunner start(CompteBancaireRepository repository) {
    return args -> {
      repository.save(new CompteBancaire(null, Math.random() * 9000, new Date(), TypeCompteBancaire.EPARGNE));
      repository.save(new CompteBancaire(null, Math.random() * 9000, new Date(), TypeCompteBancaire.COURANT));
      repository.save(new CompteBancaire(null, Math.random() * 9000, new Date(), TypeCompteBancaire.EPARGNE));
      repository.findAll().forEach(compte -> System.out.println("Compte créé: " + compte));
    };
  }
}
