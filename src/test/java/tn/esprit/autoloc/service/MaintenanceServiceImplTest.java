package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.Entity.Maintenance;
import tn.esprit.autoloc.repository.IMaintenanceRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de MaintenanceServiceImpl.
 * Le repository est remplacé par un mock (Mockito) : aucune base de données n'est utilisée.
 */
@ExtendWith(MockitoExtension.class)
class MaintenanceServiceImplTest {

    @Mock
    private IMaintenanceRepository maintenanceRepository;

    @InjectMocks
    private MaintenanceServiceImpl maintenanceService;

    private Maintenance maintenance;

    @BeforeEach
    void setUp() {
        maintenance = new Maintenance();
        maintenance.setIdMaintenance(1L);
    }

    @Test
    void createSauvegardeEtRetourneLEntite() {
        when(maintenanceRepository.save(maintenance)).thenReturn(maintenance);

        Maintenance resultat = maintenanceService.create(maintenance);

        assertSame(maintenance, resultat);
        verify(maintenanceRepository).save(maintenance);
    }

    @Test
    void findAllRetourneTousLesElements() {
        when(maintenanceRepository.findAll()).thenReturn(List.of(maintenance, new Maintenance()));

        List<Maintenance> resultat = maintenanceService.findAll();

        assertEquals(2, resultat.size());
        verify(maintenanceRepository).findAll();
    }

    @Test
    void findByIdRetourneLEntiteQuandElleExiste() {
        when(maintenanceRepository.findById(1L)).thenReturn(Optional.of(maintenance));

        Optional<Maintenance> resultat = maintenanceService.findById(1L);

        assertTrue(resultat.isPresent());
        assertSame(maintenance, resultat.get());
    }

    @Test
    void findByIdRetourneVideQuandElleNExistePas() {
        when(maintenanceRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Maintenance> resultat = maintenanceService.findById(99L);

        assertTrue(resultat.isEmpty());
    }

    @Test
    void updateSauvegardeLesModifications() {
        when(maintenanceRepository.save(maintenance)).thenReturn(maintenance);

        Maintenance resultat = maintenanceService.update(maintenance);

        assertSame(maintenance, resultat);
        verify(maintenanceRepository).save(maintenance);
    }

    @Test
    void deleteSupprimeParId() {
        maintenanceService.delete(1L);

        verify(maintenanceRepository).deleteById(1L);
    }
}
