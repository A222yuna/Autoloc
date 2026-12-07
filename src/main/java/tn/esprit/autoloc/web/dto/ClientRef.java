package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotNull;
import tn.esprit.autoloc.Entity.Client;

/**
 * Référence vers un(e) Client existant(e) : seul l'identifiant est accepté.
 * JSON attendu : { "idClient": 1 }
 */
public record ClientRef(@NotNull Long idClient) {

    public Client toEntity() {
        Client entity = new Client();
        entity.setIdClient(idClient);
        return entity;
    }
}
