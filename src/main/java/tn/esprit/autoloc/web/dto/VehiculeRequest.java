package tn.esprit.autoloc.web.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import tn.esprit.autoloc.Entity.CategorieVehicule;
import tn.esprit.autoloc.Entity.StatutVehicule;
import tn.esprit.autoloc.Entity.Vehicule;

import java.math.BigDecimal;

/** Données acceptées pour créer ou modifier un véhicule (sans id, sans réservations ni maintenances). */
public record VehiculeRequest(
        @NotBlank String immatriculation,
        @NotBlank String marque,
        @NotBlank String modele,
        @NotNull CategorieVehicule categorie,
        @NotNull BigDecimal tarifJournalier,
        @NotNull StatutVehicule statut,
        @Valid AgenceRef agence) {

    public Vehicule toEntity() {
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation(immatriculation);
        vehicule.setMarque(marque);
        vehicule.setModele(modele);
        vehicule.setCategorie(categorie);
        vehicule.setTarifJournalier(tarifJournalier);
        vehicule.setStatut(statut);
        vehicule.setAgence(agence == null ? null : agence.toEntity());
        return vehicule;
    }
}
