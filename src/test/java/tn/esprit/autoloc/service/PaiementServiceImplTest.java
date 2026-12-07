package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.Entity.Paiement;
import tn.esprit.autoloc.repository.IPaiementRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de PaiementServiceImpl.
 * Le repository est remplacé par un mock (Mockito) : aucune base de données n'est utilisée.
 */
@ExtendWith(MockitoExtension.class)
class PaiementServiceImplTest {

    @Mock
    private IPaiementRepository paiementRepository;

    @InjectMocks
    private PaiementServiceImpl paiementService;

    private Paiement paiement;

    @BeforeEach
    void setUp() {
        paiement = new Paiement();
        paiement.setIdPaiement(1L);
    }

    @Test
    void createSauvegardeEtRetourneLEntite() {
        when(paiementRepository.save(paiement)).thenReturn(paiement);

        Paiement resultat = paiementService.create(paiement);

        assertSame(paiement, resultat);
        verify(paiementRepository).save(paiement);
    }

    @Test
    void findAllRetourneTousLesElements() {
        when(paiementRepository.findAll()).thenReturn(List.of(paiement, new Paiement()));

        List<Paiement> resultat = paiementService.findAll();

        assertEquals(2, resultat.size());
        verify(paiementRepository).findAll();
    }

    @Test
    void findByIdRetourneLEntiteQuandElleExiste() {
        when(paiementRepository.findById(1L)).thenReturn(Optional.of(paiement));

        Optional<Paiement> resultat = paiementService.findById(1L);

        assertTrue(resultat.isPresent());
        assertSame(paiement, resultat.get());
    }

    @Test
    void findByIdRetourneVideQuandElleNExistePas() {
        when(paiementRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Paiement> resultat = paiementService.findById(99L);

        assertTrue(resultat.isEmpty());
    }

    @Test
    void updateSauvegardeLesModifications() {
        when(paiementRepository.save(paiement)).thenReturn(paiement);

        Paiement resultat = paiementService.update(paiement);

        assertSame(paiement, resultat);
        verify(paiementRepository).save(paiement);
    }

    @Test
    void deleteSupprimeParId() {
        paiementService.delete(1L);

        verify(paiementRepository).deleteById(1L);
    }
}
