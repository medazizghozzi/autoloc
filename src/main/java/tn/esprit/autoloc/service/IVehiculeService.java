package tn.esprit.autoloc.service;

import jakarta.transaction.Transactional;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.VehiculeResponseDTO;

import java.util.List;

public interface IVehiculeService {
    Vehicule create (Vehicule vehicule);

    VehiculeResponseDTO findById(Long id);
    List<Vehicule> findAll();
    void deleteById (Long id);
    Vehicule update (Long id, Vehicule vehicule);
    Vehicule assignAgence(Long idVehicule,Long idAgence);
    Vehicule assignEquipement(Long idVehicule,Long idEquipement);
    void unassignEquipement(Long idVehicule,Long idEquipement);
    Vehicule addandassignAgence(Vehicule vehicule,Long Agence);
}