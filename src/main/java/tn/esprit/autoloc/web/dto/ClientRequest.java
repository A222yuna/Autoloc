package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import tn.esprit.autoloc.Entity.Client;

import java.time.LocalDate;

/** Données acceptées pour créer ou modifier un client (sans id, sans réservations). */
public record ClientRequest(
        @NotBlank String nom,
        @NotBlank String prenom,
        @NotBlank @Email String email,
        @NotBlank String telephone,
        @NotBlank String numPermis,
        @NotNull LocalDate dateInscription) {

    public Client toEntity() {
        Client client = new Client();
        client.setNom(nom);
        client.setPrenom(prenom);
        client.setEmail(email);
        client.setTelephone(telephone);
        client.setNumPermis(numPermis);
        client.setDateInscription(dateInscription);
        return client;
    }
}
