package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.Entity.Client;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;
import tn.esprit.autoloc.mapper.ClientMapper;
import tn.esprit.autoloc.repository.IClientRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de ClientServiceImpl.
 * Le repository est remplacé par un mock (Mockito) : aucune base de données n'est utilisée.
 */
@ExtendWith(MockitoExtension.class)
class ClientServiceImplTest {

    @Mock
    private IClientRepository clientRepository;

    // Mapper MapStruct (cours SI) : remplacé par un mock lui aussi
    @Mock
    private ClientMapper clientMapper;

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

    // ---------- Méthodes DTO (cours SI : MapStruct) ----------

    @Test
    void ajouterClientConvertitLeDtoSauvegardeEtRetourneLeDtoDeReponse() {
        ClientRequestDto dto = new ClientRequestDto();
        dto.setNom("Ben Ali");
        dto.setPrenom("Sami");
        ClientResponseDto reponse = new ClientResponseDto();
        reponse.setIdClient(1L);
        when(clientMapper.toEntity(dto)).thenReturn(client);
        when(clientRepository.save(client)).thenReturn(client);
        when(clientMapper.toResponseDto(client)).thenReturn(reponse);

        ClientResponseDto resultat = clientService.ajouterClient(dto);

        assertSame(reponse, resultat);
        verify(clientRepository).save(client);
    }

    @Test
    void consulterClientRetourneLeDtoQuandLeClientExiste() {
        ClientResponseDto reponse = new ClientResponseDto();
        when(clientRepository.findById(1L)).thenReturn(Optional.of(client));
        when(clientMapper.toResponseDto(client)).thenReturn(reponse);

        ClientResponseDto resultat = clientService.consulterClient(1L);

        assertSame(reponse, resultat);
    }

    @Test
    void consulterClientLeveUneExceptionSiClientIntrouvable() {
        when(clientRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> clientService.consulterClient(99L));

        assertEquals("Client non trouvé", exception.getMessage());
        verifyNoInteractions(clientMapper);
    }
}
