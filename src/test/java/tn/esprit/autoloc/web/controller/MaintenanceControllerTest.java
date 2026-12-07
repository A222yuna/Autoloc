package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import tn.esprit.autoloc.Entity.Maintenance;
import tn.esprit.autoloc.service.IMaintenanceService;
import tn.esprit.autoloc.web.dto.MaintenanceRequest;
import tn.esprit.autoloc.web.dto.VehiculeRef;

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
 * Tests unitaires de MaintenanceController (sans démarrer Spring) :
 * codes HTTP renvoyés et conversion DTO -> entité.
 */
@ExtendWith(MockitoExtension.class)
class MaintenanceControllerTest {

    @Mock
    private IMaintenanceService maintenanceService;

    @InjectMocks
    private MaintenanceController maintenanceController;

    private MaintenanceRequest requete() {
        return new MaintenanceRequest(LocalDate.of(2026, 4, 1), LocalDate.of(2026, 4, 3), "Vidange", new VehiculeRef(4L));
    }

    @Test
    void createRetourne201EtNeTransmetJamaisDIdentifiant() {
        Maintenance sauvegarde = new Maintenance();
        sauvegarde.setIdMaintenance(1L);
        when(maintenanceService.create(any(Maintenance.class))).thenReturn(sauvegarde);

        ResponseEntity<Maintenance> response = maintenanceController.create(requete());

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(sauvegarde, response.getBody());
        ArgumentCaptor<Maintenance> captor = ArgumentCaptor.forClass(Maintenance.class);
        verify(maintenanceService).create(captor.capture());
        assertNull(captor.getValue().getIdMaintenance());
        assertEquals(4L, captor.getValue().getVehicule().getIdVehicule());
    }

    @Test
    void createSansVehiculeNeLieAucunVehicule() {
        when(maintenanceService.create(any(Maintenance.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<Maintenance> response = maintenanceController.create(new MaintenanceRequest(LocalDate.of(2026, 4, 1), LocalDate.of(2026, 4, 3), "Pneus", null));

        Maintenance body = response.getBody();
        assertNotNull(body);
        assertNull(body.getVehicule());
    }

    @Test
    void findAllRetourne200AvecLaListe() {
        when(maintenanceService.findAll()).thenReturn(List.of(new Maintenance(), new Maintenance()));

        ResponseEntity<List<Maintenance>> response = maintenanceController.findAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        List<Maintenance> body = response.getBody();
        assertNotNull(body);
        assertEquals(2, body.size());
    }

    @Test
    void findByIdRetourne200QuandTrouve() {
        Maintenance existant = new Maintenance();
        when(maintenanceService.findById(1L)).thenReturn(Optional.of(existant));

        ResponseEntity<Maintenance> response = maintenanceController.findById(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(existant, response.getBody());
    }

    @Test
    void findByIdRetourne404QuandIntrouvable() {
        when(maintenanceService.findById(99L)).thenReturn(Optional.empty());

        ResponseEntity<Maintenance> response = maintenanceController.findById(99L);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void updateUtiliseLIdentifiantDeLUrl() {
        when(maintenanceService.update(any(Maintenance.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<Maintenance> response = maintenanceController.update(5L, requete());

        assertEquals(HttpStatus.OK, response.getStatusCode());
        Maintenance body = response.getBody();
        assertNotNull(body);
        assertEquals(5L, body.getIdMaintenance());
        assertEquals(4L, body.getVehicule().getIdVehicule());
    }

    @Test
    void deleteRetourne204() {
        ResponseEntity<Void> response = maintenanceController.delete(3L);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(maintenanceService).delete(3L);
    }
}
