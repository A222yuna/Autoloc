package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotNull;
import tn.esprit.autoloc.Entity.Vehicule;

/**
 * Référence vers un(e) Vehicule existant(e) : seul l'identifiant est accepté.
 * JSON attendu : { "idVehicule": 1 }
 */
public record VehiculeRef(@NotNull Long idVehicule) {

    public Vehicule toEntity() {
        Vehicule entity = new Vehicule();
        entity.setIdVehicule(idVehicule);
        return entity;
    }
}
