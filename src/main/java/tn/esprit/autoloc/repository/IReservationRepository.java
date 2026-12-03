package tn.esprit.autoloc.repository;

import tn.esprit.autoloc.domain.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByClient_Email(String clientEmail);

}