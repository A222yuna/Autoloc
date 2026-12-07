package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotNull;
import tn.esprit.autoloc.Entity.Contrat;

/**
 * Référence vers un(e) Contrat existant(e) : seul l'identifiant est accepté.
 * JSON attendu : { "idContrat": 1 }
 */
public record ContratRef(@NotNull Long idContrat) {

    public Contrat toEntity() {
        Contrat entity = new Contrat();
        entity.setIdContrat(idContrat);
        return entity;
    }
}
