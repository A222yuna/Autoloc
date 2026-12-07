package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import tn.esprit.autoloc.Entity.Employe;
import tn.esprit.autoloc.service.IEmployeService;
import tn.esprit.autoloc.Entity.RoleEmploye;
import tn.esprit.autoloc.web.dto.AgenceRef;
import tn.esprit.autoloc.web.dto.EmployeRequest;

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
 * Tests unitaires de EmployeController (sans démarrer Spring) :
 * codes HTTP renvoyés et conversion DTO -> entité.
 */
@ExtendWith(MockitoExtension.class)
class EmployeControllerTest {

    @Mock
    private IEmployeService employeService;

    @InjectMocks
    private EmployeController employeController;

    private EmployeRequest requete() {
        return new EmployeRequest("Trabelsi", "Amine", RoleEmploye.AGENT, new AgenceRef(2L));
    }

    @Test
    void createRetourne201EtNeTransmetJamaisDIdentifiant() {
        Employe sauvegarde = new Employe();
        sauvegarde.setIdEmploye(1L);
        when(employeService.create(any(Employe.class))).thenReturn(sauvegarde);

        ResponseEntity<Employe> response = employeController.create(requete());

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(sauvegarde, response.getBody());
        ArgumentCaptor<Employe> captor = ArgumentCaptor.forClass(Employe.class);
        verify(employeService).create(captor.capture());
        assertNull(captor.getValue().getIdEmploye());
        assertEquals(2L, captor.getValue().getAgence().getIdAgence());
    }

    @Test
    void createSansAgenceNeLieAucunAgence() {
        when(employeService.create(any(Employe.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<Employe> response = employeController.create(new EmployeRequest("Trabelsi", "Amine", RoleEmploye.MANAGER, null));

        Employe body = response.getBody();
        assertNotNull(body);
        assertNull(body.getAgence());
    }

    @Test
    void findAllRetourne200AvecLaListe() {
        when(employeService.findAll()).thenReturn(List.of(new Employe(), new Employe()));

        ResponseEntity<List<Employe>> response = employeController.findAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        List<Employe> body = response.getBody();
        assertNotNull(body);
        assertEquals(2, body.size());
    }

    @Test
    void findByIdRetourne200QuandTrouve() {
        Employe existant = new Employe();
        when(employeService.findById(1L)).thenReturn(Optional.of(existant));

        ResponseEntity<Employe> response = employeController.findById(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(existant, response.getBody());
    }

    @Test
    void findByIdRetourne404QuandIntrouvable() {
        when(employeService.findById(99L)).thenReturn(Optional.empty());

        ResponseEntity<Employe> response = employeController.findById(99L);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void updateUtiliseLIdentifiantDeLUrl() {
        when(employeService.update(any(Employe.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<Employe> response = employeController.update(5L, requete());

        assertEquals(HttpStatus.OK, response.getStatusCode());
        Employe body = response.getBody();
        assertNotNull(body);
        assertEquals(5L, body.getIdEmploye());
        assertEquals(2L, body.getAgence().getIdAgence());
    }

    @Test
    void deleteRetourne204() {
        ResponseEntity<Void> response = employeController.delete(3L);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(employeService).delete(3L);
    }
}
