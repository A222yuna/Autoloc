package tn.esprit.autoloc.web.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import tn.esprit.autoloc.Entity.Maintenance;

import java.time.LocalDate;

/** Données acceptées pour créer ou modifier une maintenance (sans id). */
public record MaintenanceRequest(
        @NotNull LocalDate dateDebut,
        @NotNull LocalDate dateFin,
        String description,
        @NotNull @Valid VehiculeRef vehicule) {

    public Maintenance toEntity() {
        Maintenance maintenance = new Maintenance();
        maintenance.setDateDebut(dateDebut);
        maintenance.setDateFin(dateFin);
        maintenance.setDescription(description);
        maintenance.setVehicule(vehicule == null ? null : vehicule.toEntity());
        return maintenance;
    }
}
