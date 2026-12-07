package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import tn.esprit.autoloc.Entity.Reservation;
import tn.esprit.autoloc.service.IReservationService;
import tn.esprit.autoloc.Entity.StatutReservation;
import tn.esprit.autoloc.web.dto.ClientRef;
import tn.esprit.autoloc.web.dto.ReservationRequest;
import tn.esprit.autoloc.web.dto.VehiculeRef;

import java.time.LocalDate;
import java.util.ArrayList;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de ReservationController (sans démarrer Spring) :
 * codes HTTP renvoyés et conversion DTO -> entité.
 */
@ExtendWith(MockitoExtension.class)
class ReservationControllerTest {

    @Mock
    private IReservationService reservationService;

    @InjectMocks
    private ReservationController reservationController;

    private ReservationRequest requete() {
        return new ReservationRequest(LocalDate.of(2026, 5, 1), LocalDate.of(2026, 5, 4), StatutReservation.CONFIRMEE, new ClientRef(1L), new VehiculeRef(2L));
    }

    @Test
    void createRetourne201EtNeTransmetJamaisDIdentifiant() {
        Reservation sauvegarde = new Reservation();
        sauvegarde.setIdReservation(1L);
        when(reservationService.create(any(Reservation.class))).thenReturn(sauvegarde);

        ResponseEntity<Reservation> response = reservationController.create(requete());

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(sauvegarde, response.getBody());
        ArgumentCaptor<Reservation> captor = ArgumentCaptor.forClass(Reservation.class);
        verify(reservationService).create(captor.capture());
        assertNull(captor.getValue().getIdReservation());
        assertEquals(1L, captor.getValue().getClient().getIdClient());
    }

    @Test
    void createSansClientNeLieAucunClient() {
        when(reservationService.create(any(Reservation.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<Reservation> response = reservationController.create(new ReservationRequest(LocalDate.of(2026, 5, 1), LocalDate.of(2026, 5, 4), StatutReservation.EN_ATTENTE, null, null));

        Reservation body = response.getBody();
        assertNotNull(body);
        assertNull(body.getClient());
    }

    @Test
    void findAllRetourne200AvecLaListe() {
        when(reservationService.findAll()).thenReturn(List.of(new Reservation(), new Reservation()));

        ResponseEntity<List<Reservation>> response = reservationController.findAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        List<Reservation> body = response.getBody();
        assertNotNull(body);
        assertEquals(2, body.size());
    }

    @Test
    void findByIdRetourne200QuandTrouve() {
        Reservation existant = new Reservation();
        when(reservationService.findById(1L)).thenReturn(Optional.of(existant));

        ResponseEntity<Reservation> response = reservationController.findById(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(existant, response.getBody());
    }

    @Test
    void findByIdRetourne404QuandIntrouvable() {
        when(reservationService.findById(99L)).thenReturn(Optional.empty());

        ResponseEntity<Reservation> response = reservationController.findById(99L);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void updateUtiliseLIdentifiantDeLUrl() {
        when(reservationService.update(any(Reservation.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<Reservation> response = reservationController.update(5L, requete());

        assertEquals(HttpStatus.OK, response.getStatusCode());
        Reservation body = response.getBody();
        assertNotNull(body);
        assertEquals(5L, body.getIdReservation());
        assertEquals(1L, body.getClient().getIdClient());
    }

    @Test
    void deleteRetourne204() {
        ResponseEntity<Void> response = reservationController.delete(3L);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(reservationService).delete(3L);
    }

    @Test
    void getReservationsByClientRetourne200() {
        when(reservationService.getReservationsByClient(1L)).thenReturn(List.of(new Reservation()));

        ResponseEntity<List<Reservation>> response = reservationController.getReservationsByClient(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        List<Reservation> body = response.getBody();
        assertNotNull(body);
        assertEquals(1, body.size());
    }

    @Test
    void countReservationsByClientRetourneLesStatistiques() {
        List<Object[]> stats = new ArrayList<>();
        stats.add(new Object[]{"Ben Ali", 2L});
        when(reservationService.countReservationsByClient()).thenReturn(stats);

        ResponseEntity<List<Object[]>> response = reservationController.countReservationsByClient();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(stats, response.getBody());
    }
}
