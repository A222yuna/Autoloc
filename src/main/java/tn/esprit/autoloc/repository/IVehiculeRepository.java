package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.Entity.Vehicule;
import tn.esprit.autoloc.Entity.StatutVehicule;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    // S1 marque precise
    List<Vehicule> findByMarque(String marque);

    // S5 marque contient une chaîne
    List<Vehicule> findByMarqueContaining(String marque);

    // S8 tarif supérieur à une valeur
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);
    // S11  marque donnée ET statut
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);
    // S17  par statut, triés par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);


    // JPQL
    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    @Query("SELECT v.agence.nom, COUNT(v) FROM Vehicule v GROUP BY v.agence.nom")
    List<Object[]> countVehiculesByAgence();



}