package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.Entity.Employe;
import tn.esprit.autoloc.repository.IEmployeRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de EmployeServiceImpl.
 * Le repository est remplacé par un mock (Mockito) : aucune base de données n'est utilisée.
 */
@ExtendWith(MockitoExtension.class)
class EmployeServiceImplTest {

    @Mock
    private IEmployeRepository employeRepository;

    @InjectMocks
    private EmployeServiceImpl employeService;

    private Employe employe;

    @BeforeEach
    void setUp() {
        employe = new Employe();
        employe.setIdEmploye(1L);
    }

    @Test
    void createSauvegardeEtRetourneLEntite() {
        when(employeRepository.save(employe)).thenReturn(employe);

        Employe resultat = employeService.create(employe);

        assertSame(employe, resultat);
        verify(employeRepository).save(employe);
    }

    @Test
    void findAllRetourneTousLesElements() {
        when(employeRepository.findAll()).thenReturn(List.of(employe, new Employe()));

        List<Employe> resultat = employeService.findAll();

        assertEquals(2, resultat.size());
        verify(employeRepository).findAll();
    }

    @Test
    void findByIdRetourneLEntiteQuandElleExiste() {
        when(employeRepository.findById(1L)).thenReturn(Optional.of(employe));

        Optional<Employe> resultat = employeService.findById(1L);

        assertTrue(resultat.isPresent());
        assertSame(employe, resultat.get());
    }

    @Test
    void findByIdRetourneVideQuandElleNExistePas() {
        when(employeRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Employe> resultat = employeService.findById(99L);

        assertTrue(resultat.isEmpty());
    }

    @Test
    void updateSauvegardeLesModifications() {
        when(employeRepository.save(employe)).thenReturn(employe);

        Employe resultat = employeService.update(employe);

        assertSame(employe, resultat);
        verify(employeRepository).save(employe);
    }

    @Test
    void deleteSupprimeParId() {
        employeService.delete(1L);

        verify(employeRepository).deleteById(1L);
    }
}
