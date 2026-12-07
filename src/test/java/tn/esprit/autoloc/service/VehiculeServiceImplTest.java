package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.Entity.Equipement;
import tn.esprit.autoloc.Entity.StatutVehicule;
import tn.esprit.autoloc.Entity.Vehicule;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de VehiculeServiceImpl : CRUD, équipements,
 * recherches (Spring Data + JPQL) et tâches planifiées.
 */
@ExtendWith(MockitoExtension.class)
class VehiculeServiceImplTest {

    @Mock
    private IVehiculeRepository vehiculeRepository;

    @Mock
    private IEquipementRepository equipementRepository;

    @InjectMocks
    private VehiculeServiceImpl vehiculeService;

    private Vehicule vehicule;
    private Equipement equipement;

    @BeforeEach
    void setUp() {
        vehicule = new Vehicule();
        vehicule.setIdVehicule(1L);
        vehicule.setMarque("Peugeot");
        vehicule.setStatut(StatutVehicule.DISPONIBLE);

        equipement = new Equipement();
        equipement.setIdEquipement(7L);
        equipement.setLibelle("GPS");
    }

    // ---------- CRUD ----------

    @Test
    void createSauvegardeEtRetourneLeVehicule() {
        when(vehiculeRepository.save(vehicule)).thenReturn(vehicule);

        Vehicule resultat = vehiculeService.create(vehicule);

        assertSame(vehicule, resultat);
        verify(vehiculeRepository).save(vehicule);
    }

    @Test
    void findAllRetourneTousLesVehicules() {
        when(vehiculeRepository.findAll()).thenReturn(List.of(vehicule));

        List<Vehicule> resultat = vehiculeService.findAll();

        assertEquals(1, resultat.size());
    }

    @Test
    void findByIdRetourneLeVehiculeQuandIlExiste() {
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(vehicule));

        Optional<Vehicule> resultat = vehiculeService.findById(1L);

        assertTrue(resultat.isPresent());
        assertEquals("Peugeot", resultat.get().getMarque());
    }

    @Test
    void updateSauvegardeLesModifications() {
        when(vehiculeRepository.save(vehicule)).thenReturn(vehicule);

        Vehicule resultat = vehiculeService.update(vehicule);

        assertSame(vehicule, resultat);
    }

    @Test
    void deleteSupprimeParId() {
        vehiculeService.delete(1L);

        verify(vehiculeRepository).deleteById(1L);
    }

    // ---------- Équipements ----------

    @Test
    void affecterEquipementAjouteLEquipementAuVehicule() {
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(vehicule));
        when(equipementRepository.findById(7L)).thenReturn(Optional.of(equipement));
        when(vehiculeRepository.save(vehicule)).thenReturn(vehicule);

        Vehicule resultat = vehiculeService.affecterEquipement(1L, 7L);

        assertTrue(resultat.getEquipements().contains(equipement));
        verify(vehiculeRepository).save(vehicule);
    }

    @Test
    void affecterEquipementLeveUneExceptionSiVehiculeIntrouvable() {
        when(vehiculeRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> vehiculeService.affecterEquipement(99L, 7L));

        assertEquals("Véhicule non trouvé", exception.getMessage());
        verifyNoInteractions(equipementRepository);
    }

    @Test
    void affecterEquipementLeveUneExceptionSiEquipementIntrouvable() {
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(vehicule));
        when(equipementRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> vehiculeService.affecterEquipement(1L, 99L));

        assertEquals("Équipement non trouvé", exception.getMessage());
    }

    @Test
    void desaffecterEquipementRetireLEquipementDuVehicule() {
        vehicule.getEquipements().add(equipement);
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(vehicule));
        when(equipementRepository.findById(7L)).thenReturn(Optional.of(equipement));
        when(vehiculeRepository.save(vehicule)).thenReturn(vehicule);

        Vehicule resultat = vehiculeService.desaffecterEquipement(1L, 7L);

        assertFalse(resultat.getEquipements().contains(equipement));
    }

    @Test
    void desaffecterEquipementLeveUneExceptionSiVehiculeIntrouvable() {
        when(vehiculeRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> vehiculeService.desaffecterEquipement(99L, 7L));

        assertEquals("Véhicule non trouvé", exception.getMessage());
    }

    @Test
    void desaffecterEquipementLeveUneExceptionSiEquipementIntrouvable() {
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(vehicule));
        when(equipementRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> vehiculeService.desaffecterEquipement(1L, 99L));

        assertEquals("Équipement non trouvé", exception.getMessage());
    }

    // ---------- Recherches ----------

    @Test
    void rechercherParMarqueDelegueAuRepository() {
        when(vehiculeRepository.findByMarque("Peugeot")).thenReturn(List.of(vehicule));

        List<Vehicule> resultat = vehiculeService.rechercherParMarque("Peugeot");

        assertEquals(1, resultat.size());
        verify(vehiculeRepository).findByMarque("Peugeot");
    }

    @Test
    void rechercherParMarqueContenantDelegueAuRepository() {
        when(vehiculeRepository.findByMarqueContaining("Peu")).thenReturn(List.of(vehicule));

        List<Vehicule> resultat = vehiculeService.rechercherParMarqueContenant("Peu");

        assertSame(vehicule, resultat.get(0));
    }

    @Test
    void rechercherParTarifSuperieurDelegueAuRepository() {
        BigDecimal tarif = new BigDecimal("40.00");
        when(vehiculeRepository.findByTarifJournalierGreaterThan(tarif)).thenReturn(List.of(vehicule));

        List<Vehicule> resultat = vehiculeService.rechercherParTarifSuperieur(tarif);

        assertEquals(1, resultat.size());
        verify(vehiculeRepository).findByTarifJournalierGreaterThan(tarif);
    }

    @Test
    void rechercherParMarqueEtStatutDelegueAuRepository() {
        when(vehiculeRepository.findByMarqueAndStatut("Peugeot", StatutVehicule.LOUE)).thenReturn(List.of());

        List<Vehicule> resultat = vehiculeService.rechercherParMarqueEtStatut("Peugeot", StatutVehicule.LOUE);

        assertTrue(resultat.isEmpty());
        verify(vehiculeRepository).findByMarqueAndStatut("Peugeot", StatutVehicule.LOUE);
    }

    @Test
    void rechercherDisponiblesParTarifCroissantUtiliseLeStatutDisponible() {
        when(vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE))
                .thenReturn(List.of(vehicule));

        List<Vehicule> resultat = vehiculeService.rechercherDisponiblesParTarifCroissant();

        assertEquals(StatutVehicule.DISPONIBLE, resultat.get(0).getStatut());
    }

    @Test
    void getVehiculesByAgenceDelegueALaRequeteJpql() {
        when(vehiculeRepository.getVehiculesByAgence(5L)).thenReturn(List.of(vehicule));

        List<Vehicule> resultat = vehiculeService.getVehiculesByAgence(5L);

        assertEquals(1, resultat.size());
        verify(vehiculeRepository).getVehiculesByAgence(5L);
    }

    @Test
    void countVehiculesByAgenceRetourneLesStatistiques() {
        List<Object[]> stats = new ArrayList<>();
        stats.add(new Object[]{"Sousse", 4L});
        when(vehiculeRepository.countVehiculesByAgence()).thenReturn(stats);

        List<Object[]> resultat = vehiculeService.countVehiculesByAgence();

        assertEquals(4L, resultat.get(0)[1]);
    }

    // ---------- Tâches planifiées ----------

    @Test
    void actualiserEtatVehiculesConsulteTousLesVehicules() {
        when(vehiculeRepository.findAll()).thenReturn(List.of(vehicule));

        vehiculeService.actualiserEtatVehicules();

        verify(vehiculeRepository).findAll();
    }

    @Test
    void genererRapportVehiculesConsulteTousLesVehicules() {
        when(vehiculeRepository.findAll()).thenReturn(List.of(vehicule));

        vehiculeService.genererRapportVehicules();

        verify(vehiculeRepository).findAll();
    }
}
