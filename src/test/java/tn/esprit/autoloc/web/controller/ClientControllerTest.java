package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import tn.esprit.autoloc.Entity.Client;
import tn.esprit.autoloc.service.IClientService;
import tn.esprit.autoloc.web.dto.ClientRequest;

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
 * Tests unitaires de ClientController (sans démarrer Spring) :
 * codes HTTP renvoyés et conversion DTO -> entité.
 */
@ExtendWith(MockitoExtension.class)
class ClientControllerTest {

    @Mock
    private IClientService clientService;

    @InjectMocks
    private ClientController clientController;

    private ClientRequest requete() {
        return new ClientRequest("Ben Ali", "Sami", "sami@mail.tn", "22123456", "P-12345", LocalDate.of(2026, 1, 10));
    }

    @Test
    void createRetourne201EtNeTransmetJamaisDIdentifiant() {
        Client sauvegarde = new Client();
        sauvegarde.setIdClient(1L);
        when(clientService.create(any(Client.class))).thenReturn(sauvegarde);

        ResponseEntity<Client> response = clientController.create(requete());

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(sauvegarde, response.getBody());
        ArgumentCaptor<Client> captor = ArgumentCaptor.forClass(Client.class);
        verify(clientService).create(captor.capture());
        assertNull(captor.getValue().getIdClient());
        assertEquals("sami@mail.tn", captor.getValue().getEmail());
    }

    @Test
    void findAllRetourne200AvecLaListe() {
        when(clientService.findAll()).thenReturn(List.of(new Client(), new Client()));

        ResponseEntity<List<Client>> response = clientController.findAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        List<Client> body = response.getBody();
        assertNotNull(body);
        assertEquals(2, body.size());
    }

    @Test
    void findByIdRetourne200QuandTrouve() {
        Client existant = new Client();
        when(clientService.findById(1L)).thenReturn(Optional.of(existant));

        ResponseEntity<Client> response = clientController.findById(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(existant, response.getBody());
    }

    @Test
    void findByIdRetourne404QuandIntrouvable() {
        when(clientService.findById(99L)).thenReturn(Optional.empty());

        ResponseEntity<Client> response = clientController.findById(99L);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void updateUtiliseLIdentifiantDeLUrl() {
        when(clientService.update(any(Client.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<Client> response = clientController.update(5L, requete());

        assertEquals(HttpStatus.OK, response.getStatusCode());
        Client body = response.getBody();
        assertNotNull(body);
        assertEquals(5L, body.getIdClient());
        assertEquals("sami@mail.tn", body.getEmail());
    }

    @Test
    void deleteRetourne204() {
        ResponseEntity<Void> response = clientController.delete(3L);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(clientService).delete(3L);
    }
}
