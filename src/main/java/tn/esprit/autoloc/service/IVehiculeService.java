package tn.esprit.autoloc.service;

import tn.esprit.autoloc.Entity.Vehicule;
import java.util.List;
import java.util.Optional;
import tn.esprit.autoloc.Entity.StatutVehicule;
import java.math.BigDecimal;

public interface IVehiculeService {
    Vehicule create(Vehicule vehicule);
    List<Vehicule> findAll();
    Optional<Vehicule> findById(Long id);
    Vehicule update(Vehicule vehicule);
    void delete(Long id);

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    List<Vehicule> rechercherParMarque(String marque);
    List<Vehicule> rechercherParMarqueContenant(String marque);
    List<Vehicule> rechercherParTarifSuperieur(BigDecimal tarif);
    List<Vehicule> rechercherParMarqueEtStatut(String marque, StatutVehicule statut);
    List<Vehicule> rechercherDisponiblesParTarifCroissant();

    // JPQL
    List<Vehicule> getVehiculesByAgence(Long idAgence);

    List<Object[]> countVehiculesByAgence();

}