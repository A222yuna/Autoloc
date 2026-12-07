package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import tn.esprit.autoloc.Entity.Contrat;
import tn.esprit.autoloc.service.IContratService;
import tn.esprit.autoloc.web.dto.ContratRequest;
import tn.esprit.autoloc.web.dto.ReservationRef;

import java.math.BigDecimal;
import java.time.LocalDate;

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
 * Tests unitaires de ContratController (sans démarrer Spring) :
 * codes HTTP renvoyés et conversion DTO -> entité.
 */
@ExtendWith(MockitoExtension.class)
class ContratControllerTest {

    @Mock
    private IContratService contratService;

    @InjectMocks
    private ContratController contratController;

    private ContratRequest requete() {
        return new ContratRequest(LocalDate.of(2026, 3, 1), new BigDecimal("450.00"), true, new ReservationRef(3L));
    }

    @Test
    void createRetourne201EtNeTransmetJamaisDIdentifiant() {
        Contrat sauvegarde = new Contrat();
        sauvegarde.setIdContrat(1L);
        when(contratService.create(any(Contrat.class))).thenReturn(sauvegarde);

        ResponseEntity<Contrat> response = contratController.create(requete());

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(sauvegarde, response.getBody());
        ArgumentCaptor<Contrat> captor = ArgumentCaptor.forClass(Contrat.class);
        verify(contratService).create(captor.capture());
        assertNull(captor.getValue().getIdContrat());
        assertEquals(3L, captor.getValue().getReservation().getIdReservation());
    }

    @Test
    void createSansReservationNeLieAucunReservation() {
        when(contratService.create(any(Contrat.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<Contrat> response = contratController.create(new ContratRequest(LocalDate.of(2026, 3, 1), new BigDecimal("450.00"), false, null));

        Contrat body = response.getBody();
        assertNotNull(body);
        assertNull(body.getReservation());
    }

    @Test
    void findAllRetourne200AvecLaListe() {
        when(contratService.findAll()).thenReturn(List.of(new Contrat(), new Contrat()));

        ResponseEntity<List<Contrat>> response = contratController.findAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        List<Contrat> body = response.getBody();
        assertNotNull(body);
        assertEquals(2, body.size());
    }

    @Test
    void findByIdRetourne200QuandTrouve() {
        Contrat existant = new Contrat();
        when(contratService.findById(1L)).thenReturn(Optional.of(existant));

        ResponseEntity<Contrat> response = contratController.findById(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(existant, response.getBody());
    }

    @Test
    void findByIdRetourne404QuandIntrouvable() {
        when(contratService.findById(99L)).thenReturn(Optional.empty());

        ResponseEntity<Contrat> response = contratController.findById(99L);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void updateUtiliseLIdentifiantDeLUrl() {
        when(contratService.update(any(Contrat.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<Contrat> response = contratController.update(5L, requete());

        assertEquals(HttpStatus.OK, response.getStatusCode());
        Contrat body = response.getBody();
        assertNotNull(body);
        assertEquals(5L, body.getIdContrat());
        assertEquals(3L, body.getReservation().getIdReservation());
    }

    @Test
    void deleteRetourne204() {
        ResponseEntity<Void> response = contratController.delete(3L);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(contratService).delete(3L);
    }
}
