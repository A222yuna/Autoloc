package tn.esprit.autoloc.web.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import tn.esprit.autoloc.Entity.Contrat;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Données acceptées pour créer ou modifier un contrat (sans id, sans paiements). */
public record ContratRequest(
        @NotNull LocalDate dateSignature,
        @NotNull BigDecimal montantTotal,
        boolean valide,
        @Valid ReservationRef reservation) {

    public Contrat toEntity() {
        Contrat contrat = new Contrat();
        contrat.setDateSignature(dateSignature);
        contrat.setMontantTotal(montantTotal);
        contrat.setValide(valide);
        contrat.setReservation(reservation == null ? null : reservation.toEntity());
        return contrat;
    }
}
