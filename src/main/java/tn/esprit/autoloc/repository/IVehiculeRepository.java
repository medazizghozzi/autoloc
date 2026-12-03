package tn.esprit.autoloc.repository;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;


public interface IVehiculeRepository extends JpaRepository<Vehicule,Long> {
    // K1
    List<Vehicule> findByMarque(String marque);

    // K2
    List<Vehicule> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);

    // K3
    List<Vehicule> findByTarifJournalierBetweenOrderByTarifJournalierAsc(BigDecimal min, BigDecimal max);

    // K4
    List<Vehicule> findByModeleContainingIgnoreCase(String motCle);

    // K5
    List<Vehicule> findByCategorieIn(List<CategorieVehicule> categories);

    // K6
    boolean existsByImmatriculation(String immatriculation);

    // K7
    long countByStatut(StatutVehicule statut);

    // K8
    List<Vehicule> findTop3ByOrderByTarifJournalierAsc();

    // K9 : l'identifiant de l'agence s'appelle idAgence dans l'entité Agence
    List<Vehicule> findByAgence_IdAgence(Long agenceId);

    // K10
    List<Vehicule> findByAgenceIsNull();
}