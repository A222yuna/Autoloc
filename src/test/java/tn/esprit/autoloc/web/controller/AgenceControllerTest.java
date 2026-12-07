package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import tn.esprit.autoloc.Entity.Agence;
import tn.esprit.autoloc.service.IAgenceService;
import tn.esprit.autoloc.Entity.CategorieVehicule;
import tn.esprit.autoloc.Entity.Employe;
import tn.esprit.autoloc.Entity.StatutVehicule;
import tn.esprit.autoloc.web.dto.AgenceAvecVehiculesRequest;
import tn.esprit.autoloc.web.dto.AgenceRequest;
import tn.esprit.autoloc.web.dto.VehiculeRequest;

import java.math.BigDecimal;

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
 * Tests unitaires de AgenceController (sans démarrer Spring) :
 * codes HTTP renvoyés et conversion DTO -> entité.
 */
@ExtendWith(MockitoExtension.class)
class AgenceControllerTest {

    @Mock
    private IAgenceService agenceService;

    @InjectMocks
    private AgenceController agenceController;

    private AgenceRequest requete() {
        return new AgenceRequest("Autoloc Sousse", "Sousse", "104 avenue Habib Bourguiba", "73123456");
    }

    @Test
    void createRetourne201EtNeTransmetJamaisDIdentifiant() {
        Agence sauvegarde = new Agence();
        sauvegarde.setIdAgence(1L);
        when(agenceService.create(any(Agence.class))).thenReturn(sauvegarde);

        ResponseEntity<Agence> response = agenceController.create(requete());

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(sauvegarde, response.getBody());
        ArgumentCaptor<Agence> captor = ArgumentCaptor.forClass(Agence.class);
        verify(agenceService).create(captor.capture());
        assertNull(captor.getValue().getIdAgence());
        assertEquals("Sousse", captor.getValue().getVille());
    }

    @Test
    void findAllRetourne200AvecLaListe() {
        when(agenceService.findAll()).thenReturn(List.of(new Agence(), new Agence()));

        ResponseEntity<List<Agence>> response = agenceController.findAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        List<Agence> body = response.getBody();
        assertNotNull(body);
        assertEquals(2, body.size());
    }

    @Test
    void findByIdRetourne200QuandTrouve() {
        Agence existant = new Agence();
        when(agenceService.findById(1L)).thenReturn(Optional.of(existant));

        ResponseEntity<Agence> response = agenceController.findById(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(existant, response.getBody());
    }

    @Test
    void findByIdRetourne404QuandIntrouvable() {
        when(agenceService.findById(99L)).thenReturn(Optional.empty());

        ResponseEntity<Agence> response = agenceController.findById(99L);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void updateUtiliseLIdentifiantDeLUrl() {
        when(agenceService.update(any(Agence.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<Agence> response = agenceController.update(5L, requete());

        assertEquals(HttpStatus.OK, response.getStatusCode());
        Agence body = response.getBody();
        assertNotNull(body);
        assertEquals(5L, body.getIdAgence());
        assertEquals("Sousse", body.getVille());
    }

    @Test
    void deleteRetourne204() {
        ResponseEntity<Void> response = agenceController.delete(3L);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(agenceService).delete(3L);
    }

    @Test
    void desaffecterEmployeRetourne200() {
        Employe employe = new Employe();
        when(agenceService.desaffecterEmploye(10L)).thenReturn(employe);

        ResponseEntity<Employe> response = agenceController.desaffecterEmploye(10L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(employe, response.getBody());
    }

    @Test
    void affecterEmployeRetourne200() {
        Employe employe = new Employe();
        when(agenceService.affecterEmploye(10L, 1L)).thenReturn(employe);

        ResponseEntity<Employe> response = agenceController.affecterEmploye(10L, 1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(employe, response.getBody());
    }

    @Test
    void ajouterAgenceAvecVehiculesConvertitChaqueVehicule() {
        VehiculeRequest vehicule = new VehiculeRequest("123TUN4567", "Peugeot", "208",
                CategorieVehicule.CITADINE, new BigDecimal("45.00"), StatutVehicule.DISPONIBLE, null);
        AgenceAvecVehiculesRequest requete = new AgenceAvecVehiculesRequest(
                "Autoloc Sfax", "Sfax", "8 rue de la République", "74222333", List.of(vehicule));
        when(agenceService.ajouterAgenceEtAffecterVehicules(any(Agence.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<Agence> response = agenceController.ajouterAgenceEtAffecterVehicules(requete);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        Agence body = response.getBody();
        assertNotNull(body);
        assertEquals(1, body.getVehicules().size());
        assertEquals("Peugeot", body.getVehicules().get(0).getMarque());
    }

    @Test
    void ajouterAgenceSansListeDeVehiculesDonneUneListeVide() {
        AgenceAvecVehiculesRequest requete = new AgenceAvecVehiculesRequest(
                "Autoloc Sfax", "Sfax", "8 rue de la République", "74222333", null);
        when(agenceService.ajouterAgenceEtAffecterVehicules(any(Agence.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<Agence> response = agenceController.ajouterAgenceEtAffecterVehicules(requete);

        Agence body = response.getBody();
        assertNotNull(body);
        assertEquals(0, body.getVehicules().size());
    }
}
