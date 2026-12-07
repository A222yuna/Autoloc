package tn.esprit.autoloc.web.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import tn.esprit.autoloc.Entity.Reservation;
import tn.esprit.autoloc.Entity.StatutReservation;

import java.time.LocalDate;

/** Données acceptées pour créer ou modifier une réservation (sans id, sans contrat). */
public record ReservationRequest(
        @NotNull LocalDate dateDebut,
        @NotNull LocalDate dateFin,
        @NotNull StatutReservation statut,
        @NotNull @Valid ClientRef client,
        @NotNull @Valid VehiculeRef vehicule) {

    public Reservation toEntity() {
        Reservation reservation = new Reservation();
        reservation.setDateDebut(dateDebut);
        reservation.setDateFin(dateFin);
        reservation.setStatut(statut);
        reservation.setClient(client == null ? null : client.toEntity());
        reservation.setVehicule(vehicule == null ? null : vehicule.toEntity());
        return reservation;
    }
}
