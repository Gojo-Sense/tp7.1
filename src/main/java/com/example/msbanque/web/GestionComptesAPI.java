package com.example.msbanque.web;

import com.example.msbanque.entities.CompteBancaire;
import com.example.msbanque.repositories.CompteBancaireRepository;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Path("/banque")
public class GestionComptesAPI {

  @Autowired
  private CompteBancaireRepository compteBancaireRepository;

  @Path("/comptes")
  @GET
  @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
  public List<CompteBancaire> listerTousLesComptes() {
    return compteBancaireRepository.findAll();
  }

  @Path("/comptes/{id}")
  @GET
  @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
  public CompteBancaire obtenirCompte(@PathParam("id") Long id) {
    return compteBancaireRepository.findById(id).orElse(null);
  }

  @Path("/comptes")
  @POST
  @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
  @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
  public CompteBancaire creerCompte(CompteBancaire compte) {
    return compteBancaireRepository.save(compte);
  }

  @Path("/comptes/{id}")
  @PUT
  @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
  @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
  public CompteBancaire modifierCompte(@PathParam("id") Long id, CompteBancaire compte) {
    return compteBancaireRepository.findById(id).map(existant -> {
      existant.setSolde(compte.getSolde());
      existant.setDateCreation(compte.getDateCreation());
      existant.setType(compte.getType());
      return compteBancaireRepository.save(existant);
    }).orElse(null);
  }

  @Path("/comptes/{id}")
  @DELETE
  @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
  public void supprimerCompte(@PathParam("id") Long id) {
    compteBancaireRepository.deleteById(id);
  }
}
