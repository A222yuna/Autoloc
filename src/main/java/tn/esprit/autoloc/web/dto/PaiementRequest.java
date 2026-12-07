package tn.esprit.autoloc.web.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import tn.esprit.autoloc.Entity.ModePaiement;
import tn.esprit.autoloc.Entity.Paiement;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Données acceptées pour créer ou modifier un paiement (sans id). */
public record PaiementRequest(
        @NotNull BigDecimal montant,
        @NotNull LocalDate datePaiement,
        @NotNull ModePaiement modePaiement,
        @Valid ContratRef contrat) {

    public Paiement toEntity() {
        Paiement paiement = new Paiement();
        paiement.setMontant(montant);
        paiement.setDatePaiement(datePaiement);
        paiement.setModePaiement(modePaiement);
        paiement.setContrat(contrat == null ? null : contrat.toEntity());
        return paiement;
    }
}
