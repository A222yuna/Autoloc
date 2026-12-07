package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotBlank;
import tn.esprit.autoloc.Entity.Agence;

/** Données acceptées pour créer ou modifier une agence (sans id, sans listes liées). */
public record AgenceRequest(
        @NotBlank String nom,
        @NotBlank String ville,
        @NotBlank String adresse,
        @NotBlank String telephone) {

    public Agence toEntity() {
        Agence agence = new Agence();
        agence.setNom(nom);
        agence.setVille(ville);
        agence.setAdresse(adresse);
        agence.setTelephone(telephone);
        return agence;
    }
}
