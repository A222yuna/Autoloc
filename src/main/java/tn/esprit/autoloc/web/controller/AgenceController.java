package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entity.Agence;
import tn.esprit.autoloc.service.IAgenceService;
import tn.esprit.autoloc.web.dto.AgenceRequest;
import tn.esprit.autoloc.Entity.Employe;
import tn.esprit.autoloc.web.dto.AgenceAvecVehiculesRequest;

import java.util.List;

@RestController
@RequestMapping("/api/agences")
@RequiredArgsConstructor
public class AgenceController {

    private final IAgenceService agenceService;

    // Sécurité (SonarQube java:S4684) : on reçoit un DTO, jamais l'entité JPA directement
    @PostMapping
    public ResponseEntity<Agence> create(@Valid @RequestBody AgenceRequest request) {
        return new ResponseEntity<>(agenceService.create(request.toEntity()), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Agence>> findAll() {
        return ResponseEntity.ok(agenceService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Agence> findById(@PathVariable Long id) {
        return agenceService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Agence> update(@PathVariable Long id, @Valid @RequestBody AgenceRequest request) {
        Agence agence = request.toEntity();
        agence.setIdAgence(id);
        return ResponseEntity.ok(agenceService.update(agence));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        agenceService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/desaffecter-employe/{idEmploye}")
    public ResponseEntity<Employe> desaffecterEmploye(@PathVariable Long idEmploye) {
        return ResponseEntity.ok(agenceService.desaffecterEmploye(idEmploye));
    }

    @PutMapping("/affecter-employe/{idEmploye}/agence/{idAgence}")
    public ResponseEntity<Employe> affecterEmploye(
            @PathVariable Long idEmploye,
            @PathVariable Long idAgence) {
        return ResponseEntity.ok(agenceService.affecterEmploye(idEmploye, idAgence));
    }

    @PostMapping("/ajouter-avec-vehicules")
    public ResponseEntity<Agence> ajouterAgenceEtAffecterVehicules(
            @Valid @RequestBody AgenceAvecVehiculesRequest request) {
        return new ResponseEntity<>(
                agenceService.ajouterAgenceEtAffecterVehicules(request.toEntity()),
                HttpStatus.CREATED);
    }
}
