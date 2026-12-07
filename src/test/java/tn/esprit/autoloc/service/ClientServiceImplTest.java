package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.Entity.Client;
import tn.esprit.autoloc.repository.IClientRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de ClientServiceImpl.
 * Le repository est remplacé par un mock (Mockito) : aucune base de données n'est utilisée.
 */
@ExtendWith(MockitoExtension.class)
class ClientServiceImplTest {

    @Mock
    private IClientRepository clientRepository;

    @InjectMocks
    private ClientServiceImpl clientService;

    private Client client;

    @BeforeEach
    void setUp() {
        client = new Client();
        client.setIdClient(1L);
    }

    @Test
    void createSauvegardeEtRetourneLEntite() {
        when(clientRepository.save(client)).thenReturn(client);

        Client resultat = clientService.create(client);

        assertSame(client, resultat);
        verify(clientRepository).save(client);
    }

    @Test
    void findAllRetourneTousLesElements() {
        when(clientRepository.findAll()).thenReturn(List.of(client, new Client()));

        List<Client> resultat = clientService.findAll();

        assertEquals(2, resultat.size());
        verify(clientRepository).findAll();
    }

    @Test
    void findByIdRetourneLEntiteQuandElleExiste() {
        when(clientRepository.findById(1L)).thenReturn(Optional.of(client));

        Optional<Client> resultat = clientService.findById(1L);

        assertTrue(resultat.isPresent());
        assertSame(client, resultat.get());
    }

    @Test
    void findByIdRetourneVideQuandElleNExistePas() {
        when(clientRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Client> resultat = clientService.findById(99L);

        assertTrue(resultat.isEmpty());
    }

    @Test
    void updateSauvegardeLesModifications() {
        when(clientRepository.save(client)).thenReturn(client);

        Client resultat = clientService.update(client);

        assertSame(client, resultat);
        verify(clientRepository).save(client);
    }

    @Test
    void deleteSupprimeParId() {
        clientService.delete(1L);

        verify(clientRepository).deleteById(1L);
    }
}
