package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotBlank;
import tn.esprit.autoloc.Entity.Equipement;

/** Données acceptées pour créer ou modifier un équipement (sans id, sans véhicules). */
public record EquipementRequest(@NotBlank String libelle) {

    public Equipement toEntity() {
        Equipement equipement = new Equipement();
        equipement.setLibelle(libelle);
        return equipement;
    }
}
