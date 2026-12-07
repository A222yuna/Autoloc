package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotNull;
import tn.esprit.autoloc.Entity.Agence;

/**
 * Référence vers un(e) Agence existant(e) : seul l'identifiant est accepté.
 * JSON attendu : { "idAgence": 1 }
 */
public record AgenceRef(@NotNull Long idAgence) {

    public Agence toEntity() {
        Agence entity = new Agence();
        entity.setIdAgence(idAgence);
        return entity;
    }
}
