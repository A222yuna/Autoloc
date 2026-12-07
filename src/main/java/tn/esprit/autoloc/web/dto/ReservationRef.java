package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotNull;
import tn.esprit.autoloc.Entity.Reservation;

/**
 * Référence vers un(e) Reservation existant(e) : seul l'identifiant est accepté.
 * JSON attendu : { "idReservation": 1 }
 */
public record ReservationRef(@NotNull Long idReservation) {

    public Reservation toEntity() {
        Reservation entity = new Reservation();
        entity.setIdReservation(idReservation);
        return entity;
    }
}
