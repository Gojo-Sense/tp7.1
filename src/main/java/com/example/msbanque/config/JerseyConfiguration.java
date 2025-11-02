package com.example.msbanque.config;

import com.example.msbanque.web.GestionComptesAPI;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JerseyConfiguration {
  @Bean
  public ResourceConfig resourceConfig() {
    ResourceConfig jerseyServlet = new ResourceConfig();
    jerseyServlet.register(GestionComptesAPI.class);
    return jerseyServlet;
  }
}
