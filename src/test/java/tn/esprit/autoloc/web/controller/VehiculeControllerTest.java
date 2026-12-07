package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import tn.esprit.autoloc.Entity.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.Entity.CategorieVehicule;
import tn.esprit.autoloc.Entity.StatutVehicule;
import tn.esprit.autoloc.web.dto.AgenceRef;
import tn.esprit.autoloc.web.dto.VehiculeRequest;

import java.math.BigDecimal;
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
 * Tests unitaires de VehiculeController (sans démarrer Spring) :
 * codes HTTP renvoyés et conversion DTO -> entité.
 */
@ExtendWith(MockitoExtension.class)
class VehiculeControllerTest {

    @Mock
    private IVehiculeService vehiculeService;

    @InjectMocks
    private VehiculeController vehiculeController;

    private VehiculeRequest requete() {
        return new VehiculeRequest("123TUN4567", "Peugeot", "208", CategorieVehicule.CITADINE, new BigDecimal("45.00"), StatutVehicule.DISPONIBLE, new AgenceRef(5L));
    }

    @Test
    void createRetourne201EtNeTransmetJamaisDIdentifiant() {
        Vehicule sauvegarde = new Vehicule();
        sauvegarde.setIdVehicule(1L);
        when(vehiculeService.create(any(Vehicule.class))).thenReturn(sauvegarde);

        ResponseEntity<Vehicule> response = vehiculeController.create(requete());

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(sauvegarde, response.getBody());
        ArgumentCaptor<Vehicule> captor = ArgumentCaptor.forClass(Vehicule.class);
        verify(vehiculeService).create(captor.capture());
        assertNull(captor.getValue().getIdVehicule());
        assertEquals(5L, captor.getValue().getAgence().getIdAgence());
    }

    @Test
    void createSansAgenceNeLieAucunAgence() {
        when(vehiculeService.create(any(Vehicule.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<Vehicule> response = vehiculeController.create(new VehiculeRequest("999TUN1111", "Kia", "Picanto", CategorieVehicule.CITADINE, new BigDecimal("35.00"), StatutVehicule.LOUE, null));

        Vehicule body = response.getBody();
        assertNotNull(body);
        assertNull(body.getAgence());
    }

    @Test
    void findAllRetourne200AvecLaListe() {
        when(vehiculeService.findAll()).thenReturn(List.of(new Vehicule(), new Vehicule()));

        ResponseEntity<List<Vehicule>> response = vehiculeController.findAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        List<Vehicule> body = response.getBody();
        assertNotNull(body);
        assertEquals(2, body.size());
    }

    @Test
    void findByIdRetourne200QuandTrouve() {
        Vehicule existant = new Vehicule();
        when(vehiculeService.findById(1L)).thenReturn(Optional.of(existant));

        ResponseEntity<Vehicule> response = vehiculeController.findById(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(existant, response.getBody());
    }

    @Test
    void findByIdRetourne404QuandIntrouvable() {
        when(vehiculeService.findById(99L)).thenReturn(Optional.empty());

        ResponseEntity<Vehicule> response = vehiculeController.findById(99L);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void updateUtiliseLIdentifiantDeLUrl() {
        when(vehiculeService.update(any(Vehicule.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<Vehicule> response = vehiculeController.update(5L, requete());

        assertEquals(HttpStatus.OK, response.getStatusCode());
        Vehicule body = response.getBody();
        assertNotNull(body);
        assertEquals(5L, body.getIdVehicule());
        assertEquals(5L, body.getAgence().getIdAgence());
    }

    @Test
    void deleteRetourne204() {
        ResponseEntity<Void> response = vehiculeController.delete(3L);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(vehiculeService).delete(3L);
    }

    @Test
    void affecterEquipementRetourne200() {
        Vehicule resultat = new Vehicule();
        when(vehiculeService.affecterEquipement(1L, 7L)).thenReturn(resultat);

        ResponseEntity<Vehicule> response = vehiculeController.affecterEquipement(1L, 7L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(resultat, response.getBody());
    }

    @Test
    void desaffecterEquipementRetourne200() {
        Vehicule resultat = new Vehicule();
        when(vehiculeService.desaffecterEquipement(1L, 7L)).thenReturn(resultat);

        ResponseEntity<Vehicule> response = vehiculeController.desaffecterEquipement(1L, 7L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(resultat, response.getBody());
    }

    @Test
    void parMarqueRetourneLesVehicules() {
        List<Vehicule> vehicules = List.of(new Vehicule());
        when(vehiculeService.rechercherParMarque("Peugeot")).thenReturn(vehicules);

        ResponseEntity<List<Vehicule>> response = vehiculeController.parMarque("Peugeot");

        assertSame(vehicules, response.getBody());
    }

    @Test
    void parMarqueContenantRetourneLesVehicules() {
        List<Vehicule> vehicules = List.of(new Vehicule());
        when(vehiculeService.rechercherParMarqueContenant("Peu")).thenReturn(vehicules);

        ResponseEntity<List<Vehicule>> response = vehiculeController.parMarqueContenant("Peu");

        assertSame(vehicules, response.getBody());
    }

    @Test
    void parTarifSuperieurRetourneLesVehicules() {
        BigDecimal tarif = new BigDecimal("40.00");
        List<Vehicule> vehicules = List.of(new Vehicule());
        when(vehiculeService.rechercherParTarifSuperieur(tarif)).thenReturn(vehicules);

        ResponseEntity<List<Vehicule>> response = vehiculeController.parTarifSuperieur(tarif);

        assertSame(vehicules, response.getBody());
    }

    @Test
    void parMarqueEtStatutRetourneLesVehicules() {
        List<Vehicule> vehicules = List.of(new Vehicule());
        when(vehiculeService.rechercherParMarqueEtStatut("Peugeot", StatutVehicule.DISPONIBLE)).thenReturn(vehicules);

        ResponseEntity<List<Vehicule>> response =
                vehiculeController.parMarqueEtStatut("Peugeot", StatutVehicule.DISPONIBLE);

        assertSame(vehicules, response.getBody());
    }

    @Test
    void disponiblesTriTarifRetourneLesVehicules() {
        List<Vehicule> vehicules = List.of(new Vehicule());
        when(vehiculeService.rechercherDisponiblesParTarifCroissant()).thenReturn(vehicules);

        ResponseEntity<List<Vehicule>> response = vehiculeController.disponiblesTriTarif();

        assertSame(vehicules, response.getBody());
    }

    @Test
    void getVehiculesByAgenceRetourneLesVehicules() {
        List<Vehicule> vehicules = List.of(new Vehicule());
        when(vehiculeService.getVehiculesByAgence(5L)).thenReturn(vehicules);

        ResponseEntity<List<Vehicule>> response = vehiculeController.getVehiculesByAgence(5L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(vehicules, response.getBody());
    }

    @Test
    void countVehiculesByAgenceRetourneLesStatistiques() {
        List<Object[]> stats = new ArrayList<>();
        stats.add(new Object[]{"Sousse", 3L});
        when(vehiculeService.countVehiculesByAgence()).thenReturn(stats);

        ResponseEntity<List<Object[]>> response = vehiculeController.countVehiculesByAgence();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(stats, response.getBody());
    }
}
