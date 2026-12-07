package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.Entity.Agence;
import tn.esprit.autoloc.Entity.Employe;
import tn.esprit.autoloc.Entity.Vehicule;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEmployeRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de AgenceServiceImpl : CRUD, affectation des employés,
 * ajout d'une agence avec ses véhicules et tâche planifiée.
 */
@ExtendWith(MockitoExtension.class)
class AgenceServiceImplTest {

    @Mock
    private IAgenceRepository agenceRepository;

    @Mock
    private IEmployeRepository employeRepository;

    @Mock
    private IVehiculeRepository vehiculeRepository;

    @InjectMocks
    private AgenceServiceImpl agenceService;

    private Agence agence;
    private Employe employe;

    @BeforeEach
    void setUp() {
        agence = new Agence();
        agence.setIdAgence(1L);
        agence.setNom("Autoloc Tunis");

        employe = new Employe();
        employe.setIdEmploye(10L);
    }

    // ---------- CRUD ----------

    @Test
    void createSauvegardeEtRetourneLAgence() {
        when(agenceRepository.save(agence)).thenReturn(agence);

        Agence resultat = agenceService.create(agence);

        assertSame(agence, resultat);
        verify(agenceRepository).save(agence);
    }

    @Test
    void findAllRetourneToutesLesAgences() {
        when(agenceRepository.findAll()).thenReturn(List.of(agence, new Agence()));

        List<Agence> resultat = agenceService.findAll();

        assertEquals(2, resultat.size());
    }

    @Test
    void findByIdRetourneLAgenceQuandElleExiste() {
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(agence));

        Optional<Agence> resultat = agenceService.findById(1L);

        assertTrue(resultat.isPresent());
        assertEquals("Autoloc Tunis", resultat.get().getNom());
    }

    @Test
    void updateSauvegardeLesModifications() {
        when(agenceRepository.save(agence)).thenReturn(agence);

        Agence resultat = agenceService.update(agence);

        assertSame(agence, resultat);
    }

    @Test
    void deleteSupprimeParId() {
        agenceService.delete(1L);

        verify(agenceRepository).deleteById(1L);
    }

    // ---------- Désaffecter un employé ----------

    @Test
    void desaffecterEmployeRetireLAgenceDeLEmploye() {
        employe.setAgence(agence);
        when(employeRepository.findById(10L)).thenReturn(Optional.of(employe));
        when(employeRepository.save(employe)).thenReturn(employe);

        Employe resultat = agenceService.desaffecterEmploye(10L);

        assertNull(resultat.getAgence());
        verify(employeRepository).save(employe);
    }

    @Test
    void desaffecterEmployeLeveUneExceptionSiEmployeIntrouvable() {
        when(employeRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> agenceService.desaffecterEmploye(99L));

        assertEquals("Employé non trouvé", exception.getMessage());
    }

    // ---------- Affecter un employé ----------

    @Test
    void affecterEmployeLieLEmployeALAgence() {
        when(employeRepository.findById(10L)).thenReturn(Optional.of(employe));
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(agence));
        when(employeRepository.save(employe)).thenReturn(employe);

        Employe resultat = agenceService.affecterEmploye(10L, 1L);

        assertSame(agence, resultat.getAgence());
        verify(employeRepository).save(employe);
    }

    @Test
    void affecterEmployeLeveUneExceptionSiEmployeIntrouvable() {
        when(employeRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> agenceService.affecterEmploye(99L, 1L));

        assertEquals("Employé non trouvé", exception.getMessage());
        verifyNoInteractions(agenceRepository);
    }

    @Test
    void affecterEmployeLeveUneExceptionSiAgenceIntrouvable() {
        when(employeRepository.findById(10L)).thenReturn(Optional.of(employe));
        when(agenceRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> agenceService.affecterEmploye(10L, 99L));

        assertEquals("Agence non trouvée", exception.getMessage());
        verify(employeRepository, never()).save(employe);
    }

    // ---------- Ajouter une agence avec ses véhicules ----------

    @Test
    void ajouterAgenceEtAffecterVehiculesLieChaqueVehiculeALAgence() {
        Vehicule vehicule1 = new Vehicule();
        Vehicule vehicule2 = new Vehicule();
        agence.setVehicules(new ArrayList<>(List.of(vehicule1, vehicule2)));
        when(agenceRepository.save(agence)).thenReturn(agence);

        Agence resultat = agenceService.ajouterAgenceEtAffecterVehicules(agence);

        assertSame(agence, resultat);
        assertSame(agence, vehicule1.getAgence());
        assertSame(agence, vehicule2.getAgence());
        verify(vehiculeRepository).save(vehicule1);
        verify(vehiculeRepository).save(vehicule2);
    }

    @Test
    void ajouterAgenceSansVehiculesNeSauvegardeAucunVehicule() {
        agence.setVehicules(null);
        when(agenceRepository.save(agence)).thenReturn(agence);

        Agence resultat = agenceService.ajouterAgenceEtAffecterVehicules(agence);

        assertSame(agence, resultat);
        verifyNoInteractions(vehiculeRepository);
    }

    // ---------- Tâche planifiée ----------

    @Test
    void suivreNombreAgencesConsulteToutesLesAgences() {
        when(agenceRepository.findAll()).thenReturn(List.of(agence));

        agenceService.suivreNombreAgences();

        verify(agenceRepository).findAll();
    }
}
