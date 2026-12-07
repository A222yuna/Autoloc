package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import tn.esprit.autoloc.Entity.Paiement;
import tn.esprit.autoloc.service.IPaiementService;
import tn.esprit.autoloc.Entity.ModePaiement;
import tn.esprit.autoloc.web.dto.ContratRef;
import tn.esprit.autoloc.web.dto.PaiementRequest;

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
 * Tests unitaires de PaiementController (sans démarrer Spring) :
 * codes HTTP renvoyés et conversion DTO -> entité.
 */
@ExtendWith(MockitoExtension.class)
class PaiementControllerTest {

    @Mock
    private IPaiementService paiementService;

    @InjectMocks
    private PaiementController paiementController;

    private PaiementRequest requete() {
        return new PaiementRequest(new BigDecimal("150.00"), LocalDate.of(2026, 3, 2), ModePaiement.CARTE, new ContratRef(6L));
    }

    @Test
    void createRetourne201EtNeTransmetJamaisDIdentifiant() {
        Paiement sauvegarde = new Paiement();
        sauvegarde.setIdPaiement(1L);
        when(paiementService.create(any(Paiement.class))).thenReturn(sauvegarde);

        ResponseEntity<Paiement> response = paiementController.create(requete());

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(sauvegarde, response.getBody());
        ArgumentCaptor<Paiement> captor = ArgumentCaptor.forClass(Paiement.class);
        verify(paiementService).create(captor.capture());
        assertNull(captor.getValue().getIdPaiement());
        assertEquals(6L, captor.getValue().getContrat().getIdContrat());
    }

    @Test
    void createSansContratNeLieAucunContrat() {
        when(paiementService.create(any(Paiement.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<Paiement> response = paiementController.create(new PaiementRequest(new BigDecimal("80.00"), LocalDate.of(2026, 3, 2), ModePaiement.ESPECES, null));

        Paiement body = response.getBody();
        assertNotNull(body);
        assertNull(body.getContrat());
    }

    @Test
    void findAllRetourne200AvecLaListe() {
        when(paiementService.findAll()).thenReturn(List.of(new Paiement(), new Paiement()));

        ResponseEntity<List<Paiement>> response = paiementController.findAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        List<Paiement> body = response.getBody();
        assertNotNull(body);
        assertEquals(2, body.size());
    }

    @Test
    void findByIdRetourne200QuandTrouve() {
        Paiement existant = new Paiement();
        when(paiementService.findById(1L)).thenReturn(Optional.of(existant));

        ResponseEntity<Paiement> response = paiementController.findById(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(existant, response.getBody());
    }

    @Test
    void findByIdRetourne404QuandIntrouvable() {
        when(paiementService.findById(99L)).thenReturn(Optional.empty());

        ResponseEntity<Paiement> response = paiementController.findById(99L);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void updateUtiliseLIdentifiantDeLUrl() {
        when(paiementService.update(any(Paiement.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<Paiement> response = paiementController.update(5L, requete());

        assertEquals(HttpStatus.OK, response.getStatusCode());
        Paiement body = response.getBody();
        assertNotNull(body);
        assertEquals(5L, body.getIdPaiement());
        assertEquals(6L, body.getContrat().getIdContrat());
    }

    @Test
    void deleteRetourne204() {
        ResponseEntity<Void> response = paiementController.delete(3L);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(paiementService).delete(3L);
    }
}
