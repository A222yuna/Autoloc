package tn.esprit.autoloc.web.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import tn.esprit.autoloc.Entity.Agence;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/** Données acceptées pour créer une agence et lui affecter de nouveaux véhicules. */
public record AgenceAvecVehiculesRequest(
        @NotBlank String nom,
        @NotBlank String ville,
        @NotBlank String adresse,
        @NotBlank String telephone,
        @Valid List<VehiculeRequest> vehicules) {

    public Agence toEntity() {
        Agence agence = new AgenceRequest(nom, ville, adresse, telephone).toEntity();
        if (vehicules != null) {
            agence.setVehicules(vehicules.stream()
                    .map(VehiculeRequest::toEntity)
                    .collect(Collectors.toCollection(ArrayList::new)));
        }
        return agence;
    }
}
