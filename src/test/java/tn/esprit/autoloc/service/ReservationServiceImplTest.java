package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.Entity.Reservation;
import tn.esprit.autoloc.repository.IReservationRepository;
import java.util.ArrayList;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de ReservationServiceImpl.
 * Le repository est remplacé par un mock (Mockito) : aucune base de données n'est utilisée.
 */
@ExtendWith(MockitoExtension.class)
class ReservationServiceImplTest {

    @Mock
    private IReservationRepository reservationRepository;

    @InjectMocks
    private ReservationServiceImpl reservationService;

    private Reservation reservation;

    @BeforeEach
    void setUp() {
        reservation = new Reservation();
        reservation.setIdReservation(1L);
    }

    @Test
    void createSauvegardeEtRetourneLEntite() {
        when(reservationRepository.save(reservation)).thenReturn(reservation);

        Reservation resultat = reservationService.create(reservation);

        assertSame(reservation, resultat);
        verify(reservationRepository).save(reservation);
    }

    @Test
    void findAllRetourneTousLesElements() {
        when(reservationRepository.findAll()).thenReturn(List.of(reservation, new Reservation()));

        List<Reservation> resultat = reservationService.findAll();

        assertEquals(2, resultat.size());
        verify(reservationRepository).findAll();
    }

    @Test
    void findByIdRetourneLEntiteQuandElleExiste() {
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(reservation));

        Optional<Reservation> resultat = reservationService.findById(1L);

        assertTrue(resultat.isPresent());
        assertSame(reservation, resultat.get());
    }

    @Test
    void findByIdRetourneVideQuandElleNExistePas() {
        when(reservationRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Reservation> resultat = reservationService.findById(99L);

        assertTrue(resultat.isEmpty());
    }

    @Test
    void updateSauvegardeLesModifications() {
        when(reservationRepository.save(reservation)).thenReturn(reservation);

        Reservation resultat = reservationService.update(reservation);

        assertSame(reservation, resultat);
        verify(reservationRepository).save(reservation);
    }

    @Test
    void deleteSupprimeParId() {
        reservationService.delete(1L);

        verify(reservationRepository).deleteById(1L);
    }

    @Test
    void getReservationsByClientDelegueAuRepository() {
        when(reservationRepository.getReservationsByClient(5L)).thenReturn(List.of(reservation));

        List<Reservation> resultat = reservationService.getReservationsByClient(5L);

        assertEquals(1, resultat.size());
        verify(reservationRepository).getReservationsByClient(5L);
    }

    @Test
    void countReservationsByClientRetourneLesStatistiques() {
        List<Object[]> stats = new ArrayList<>();
        stats.add(new Object[]{"Ben Ali", 3L});
        when(reservationRepository.countReservationsByClient()).thenReturn(stats);

        List<Object[]> resultat = reservationService.countReservationsByClient();

        assertSame(stats, resultat);
        assertEquals("Ben Ali", resultat.get(0)[0]);
    }
}
