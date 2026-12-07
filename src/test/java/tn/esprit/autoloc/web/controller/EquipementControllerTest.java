package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import tn.esprit.autoloc.Entity.Equipement;
import tn.esprit.autoloc.service.IEquipementService;
import tn.esprit.autoloc.web.dto.EquipementRequest;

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
 * Tests unitaires de EquipementController (sans démarrer Spring) :
 * codes HTTP renvoyés et conversion DTO -> entité.
 */
@ExtendWith(MockitoExtension.class)
class EquipementControllerTest {

    @Mock
    private IEquipementService equipementService;

    @InjectMocks
    private EquipementController equipementController;

    private EquipementRequest requete() {
        return new EquipementRequest("GPS");
    }

    @Test
    void createRetourne201EtNeTransmetJamaisDIdentifiant() {
        Equipement sauvegarde = new Equipement();
        sauvegarde.setIdEquipement(1L);
        when(equipementService.create(any(Equipement.class))).thenReturn(sauvegarde);

        ResponseEntity<Equipement> response = equipementController.create(requete());

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(sauvegarde, response.getBody());
        ArgumentCaptor<Equipement> captor = ArgumentCaptor.forClass(Equipement.class);
        verify(equipementService).create(captor.capture());
        assertNull(captor.getValue().getIdEquipement());
        assertEquals("GPS", captor.getValue().getLibelle());
    }

    @Test
    void findAllRetourne200AvecLaListe() {
        when(equipementService.findAll()).thenReturn(List.of(new Equipement(), new Equipement()));

        ResponseEntity<List<Equipement>> response = equipementController.findAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        List<Equipement> body = response.getBody();
        assertNotNull(body);
        assertEquals(2, body.size());
    }

    @Test
    void findByIdRetourne200QuandTrouve() {
        Equipement existant = new Equipement();
        when(equipementService.findById(1L)).thenReturn(Optional.of(existant));

        ResponseEntity<Equipement> response = equipementController.findById(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(existant, response.getBody());
    }

    @Test
    void findByIdRetourne404QuandIntrouvable() {
        when(equipementService.findById(99L)).thenReturn(Optional.empty());

        ResponseEntity<Equipement> response = equipementController.findById(99L);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void updateUtiliseLIdentifiantDeLUrl() {
        when(equipementService.update(any(Equipement.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<Equipement> response = equipementController.update(5L, requete());

        assertEquals(HttpStatus.OK, response.getStatusCode());
        Equipement body = response.getBody();
        assertNotNull(body);
        assertEquals(5L, body.getIdEquipement());
        assertEquals("GPS", body.getLibelle());
    }

    @Test
    void deleteRetourne204() {
        ResponseEntity<Void> response = equipementController.delete(3L);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(equipementService).delete(3L);
    }
}
