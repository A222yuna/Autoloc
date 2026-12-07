package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.Entity.Equipement;
import tn.esprit.autoloc.repository.IEquipementRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de EquipementServiceImpl.
 * Le repository est remplacé par un mock (Mockito) : aucune base de données n'est utilisée.
 */
@ExtendWith(MockitoExtension.class)
class EquipementServiceImplTest {

    @Mock
    private IEquipementRepository equipementRepository;

    @InjectMocks
    private EquipementServiceImpl equipementService;

    private Equipement equipement;

    @BeforeEach
    void setUp() {
        equipement = new Equipement();
        equipement.setIdEquipement(1L);
    }

    @Test
    void createSauvegardeEtRetourneLEntite() {
        when(equipementRepository.save(equipement)).thenReturn(equipement);

        Equipement resultat = equipementService.create(equipement);

        assertSame(equipement, resultat);
        verify(equipementRepository).save(equipement);
    }

    @Test
    void findAllRetourneTousLesElements() {
        when(equipementRepository.findAll()).thenReturn(List.of(equipement, new Equipement()));

        List<Equipement> resultat = equipementService.findAll();

        assertEquals(2, resultat.size());
        verify(equipementRepository).findAll();
    }

    @Test
    void findByIdRetourneLEntiteQuandElleExiste() {
        when(equipementRepository.findById(1L)).thenReturn(Optional.of(equipement));

        Optional<Equipement> resultat = equipementService.findById(1L);

        assertTrue(resultat.isPresent());
        assertSame(equipement, resultat.get());
    }

    @Test
    void findByIdRetourneVideQuandElleNExistePas() {
        when(equipementRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Equipement> resultat = equipementService.findById(99L);

        assertTrue(resultat.isEmpty());
    }

    @Test
    void updateSauvegardeLesModifications() {
        when(equipementRepository.save(equipement)).thenReturn(equipement);

        Equipement resultat = equipementService.update(equipement);

        assertSame(equipement, resultat);
        verify(equipementRepository).save(equipement);
    }

    @Test
    void deleteSupprimeParId() {
        equipementService.delete(1L);

        verify(equipementRepository).deleteById(1L);
    }
}
