package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entity.Reservation;
import tn.esprit.autoloc.service.IReservationService;
import tn.esprit.autoloc.web.dto.ReservationRequest;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final IReservationService reservationService;

    // Sécurité (SonarQube java:S4684) : on reçoit un DTO, jamais l'entité JPA directement
    @PostMapping
    public ResponseEntity<Reservation> create(@Valid @RequestBody ReservationRequest request) {
        return new ResponseEntity<>(reservationService.create(request.toEntity()), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Reservation>> findAll() {
        return ResponseEntity.ok(reservationService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> findById(@PathVariable Long id) {
        return reservationService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reservation> update(@PathVariable Long id, @Valid @RequestBody ReservationRequest request) {
        Reservation reservation = request.toEntity();
        reservation.setIdReservation(id);
        return ResponseEntity.ok(reservationService.update(reservation));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        reservationService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/client/{idClient}")
    public ResponseEntity<List<Reservation>> getReservationsByClient(@PathVariable Long idClient) {
        return ResponseEntity.ok(reservationService.getReservationsByClient(idClient));
    }

    @GetMapping("/stats/par-client")
    public ResponseEntity<List<Object[]>> countReservationsByClient() {
        return ResponseEntity.ok(reservationService.countReservationsByClient());
    }
}
