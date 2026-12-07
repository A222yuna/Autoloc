package tn.esprit.autoloc.web.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import tn.esprit.autoloc.Entity.Employe;
import tn.esprit.autoloc.Entity.RoleEmploye;

/** Données acceptées pour créer ou modifier un employé (sans id). */
public record EmployeRequest(
        @NotBlank String nom,
        @NotBlank String prenom,
        @NotNull RoleEmploye role,
        @Valid AgenceRef agence) {

    public Employe toEntity() {
        Employe employe = new Employe();
        employe.setNom(nom);
        employe.setPrenom(prenom);
        employe.setRole(role);
        employe.setAgence(agence == null ? null : agence.toEntity());
        return employe;
    }
}
