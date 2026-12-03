package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface IClientRepository extends JpaRepository<Client,Long> {
    List<Client> findByReservations_DateDebutLessThanEqualAndReservations_DateFinGreaterThanEqual(
            LocalDate dateFin,
            LocalDate dateDebut
    );
}