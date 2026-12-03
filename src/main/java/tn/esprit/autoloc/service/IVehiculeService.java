package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.web.dto.VehiculeResponseDTO;
import tn.esprit.autoloc.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    VehiculeResponseDTO create(VehiculeRequestDTO dto);
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResumeDTO> findAll();
    void deleteById (Long id);
    Vehicule update (Long id, Vehicule vehicule);
    Vehicule assignAgence(Long idVehicule,Long idAgence);
    Vehicule assignEquipement(Long idVehicule,Long idEquipement);
    void unassignEquipement(Long idVehicule,Long idEquipement);
    Vehicule addandassignAgence(Vehicule vehicule,Long Agence);

    // Méthodes Keywords (K1 à K10)
    List<VehiculeResumeDTO> findByMarque(String marque);
    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<VehiculeResumeDTO> findByTarifBetween(BigDecimal min, BigDecimal max);
    List<VehiculeResumeDTO> findByModeleContaining(String motCle);
    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<VehiculeResumeDTO> findTop3MoinsChers();
    List<VehiculeResumeDTO> findByAgenceId(Long agenceId);
    List<VehiculeResumeDTO> findSansAgence();
}