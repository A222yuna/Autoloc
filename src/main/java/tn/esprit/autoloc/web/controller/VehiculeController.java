package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entity.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeRequest;
import tn.esprit.autoloc.Entity.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    // Sécurité (SonarQube java:S4684) : on reçoit un DTO, jamais l'entité JPA directement
    @PostMapping
    public ResponseEntity<Vehicule> create(@Valid @RequestBody VehiculeRequest request) {
        return new ResponseEntity<>(vehiculeService.create(request.toEntity()), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Vehicule>> findAll() {
        return ResponseEntity.ok(vehiculeService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehicule> findById(@PathVariable Long id) {
        return vehiculeService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vehicule> update(@PathVariable Long id, @Valid @RequestBody VehiculeRequest request) {
        Vehicule vehicule = request.toEntity();
        vehicule.setIdVehicule(id);
        return ResponseEntity.ok(vehiculeService.update(vehicule));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        vehiculeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{idVehicule}/affecter-equipement/{idEquipement}")
    public ResponseEntity<Vehicule> affecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {
        return ResponseEntity.ok(vehiculeService.affecterEquipement(idVehicule, idEquipement));
    }

    @PutMapping("/{idVehicule}/desaffecter-equipement/{idEquipement}")
    public ResponseEntity<Vehicule> desaffecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {
        return ResponseEntity.ok(vehiculeService.desaffecterEquipement(idVehicule, idEquipement));
    }

    // SCÉNARIO 1 — marque précise
    @GetMapping("/recherche/marque/{marque}")
    public ResponseEntity<List<Vehicule>> parMarque(@PathVariable String marque) {
        return ResponseEntity.ok(vehiculeService.rechercherParMarque(marque));
    }

    // SCÉNARIO 5 — marque contient une chaîne
    @GetMapping("/recherche/marque-contient/{mot}")
    public ResponseEntity<List<Vehicule>> parMarqueContenant(@PathVariable String mot) {
        return ResponseEntity.ok(vehiculeService.rechercherParMarqueContenant(mot));
    }

    // SCÉNARIO 8 — tarif supérieur à une valeur
    @GetMapping("/recherche/tarif-superieur/{tarif}")
    public ResponseEntity<List<Vehicule>> parTarifSuperieur(@PathVariable BigDecimal tarif) {
        return ResponseEntity.ok(vehiculeService.rechercherParTarifSuperieur(tarif));
    }

    // SCÉNARIO 11 — marque donnée ET statut
    @GetMapping("/recherche/marque-statut")
    public ResponseEntity<List<Vehicule>> parMarqueEtStatut(
            @RequestParam String marque,
            @RequestParam StatutVehicule statut) {
        return ResponseEntity.ok(vehiculeService.rechercherParMarqueEtStatut(marque, statut));
    }

    // SCÉNARIO 17 — disponibles triés par tarif croissant
    @GetMapping("/recherche/disponibles-tri-tarif")
    public ResponseEntity<List<Vehicule>> disponiblesTriTarif() {
        return ResponseEntity.ok(vehiculeService.rechercherDisponiblesParTarifCroissant());
    }

    // JPQL
    @GetMapping("/agence/{idAgence}")
    public ResponseEntity<List<Vehicule>> getVehiculesByAgence(@PathVariable Long idAgence) {
        return ResponseEntity.ok(vehiculeService.getVehiculesByAgence(idAgence));
    }

    @GetMapping("/stats/par-agence")
    public ResponseEntity<List<Object[]>> countVehiculesByAgence() {
        return ResponseEntity.ok(vehiculeService.countVehiculesByAgence());
    }
}
