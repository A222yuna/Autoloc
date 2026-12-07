package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.Entity.Contrat;
import tn.esprit.autoloc.repository.IContratRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de ContratServiceImpl.
 * Le repository est remplacé par un mock (Mockito) : aucune base de données n'est utilisée.
 */
@ExtendWith(MockitoExtension.class)
class ContratServiceImplTest {

    @Mock
    private IContratRepository contratRepository;

    @InjectMocks
    private ContratServiceImpl contratService;

    private Contrat contrat;

    @BeforeEach
    void setUp() {
        contrat = new Contrat();
        contrat.setIdContrat(1L);
    }

    @Test
    void createSauvegardeEtRetourneLEntite() {
        when(contratRepository.save(contrat)).thenReturn(contrat);

        Contrat resultat = contratService.create(contrat);

        assertSame(contrat, resultat);
        verify(contratRepository).save(contrat);
    }

    @Test
    void findAllRetourneTousLesElements() {
        when(contratRepository.findAll()).thenReturn(List.of(contrat, new Contrat()));

        List<Contrat> resultat = contratService.findAll();

        assertEquals(2, resultat.size());
        verify(contratRepository).findAll();
    }

    @Test
    void findByIdRetourneLEntiteQuandElleExiste() {
        when(contratRepository.findById(1L)).thenReturn(Optional.of(contrat));

        Optional<Contrat> resultat = contratService.findById(1L);

        assertTrue(resultat.isPresent());
        assertSame(contrat, resultat.get());
    }

    @Test
    void findByIdRetourneVideQuandElleNExistePas() {
        when(contratRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Contrat> resultat = contratService.findById(99L);

        assertTrue(resultat.isEmpty());
    }

    @Test
    void updateSauvegardeLesModifications() {
        when(contratRepository.save(contrat)).thenReturn(contrat);

        Contrat resultat = contratService.update(contrat);

        assertSame(contrat, resultat);
        verify(contratRepository).save(contrat);
    }

    @Test
    void deleteSupprimeParId() {
        contratService.delete(1L);

        verify(contratRepository).deleteById(1L);
    }
}
