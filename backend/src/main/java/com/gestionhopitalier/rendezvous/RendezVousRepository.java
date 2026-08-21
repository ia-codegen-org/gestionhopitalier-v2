package com.gestionhopitalier.rendezvous;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Date;

public interface RendezVousRepository extends JpaRepository<RendezVous, Long> {

    // ✅ Données privées (propriétaire) + données publiques (admin)
    List<RendezVous> findByCreatedByOrCreatedByIsNull(String createdBy);

    // Recherche par medecin
    List<RendezVous> findByMedecinId(Long medecinId);
    // Recherche par patient
    List<RendezVous> findByPatientId(Long patientId);
    // Recherche par date
    List<RendezVous> findByDate(Date date);
    List<RendezVous> findByDateBetween(Date start, Date end);
    // Recherche par heure
    List<RendezVous> findByHeure(String heure);
    List<RendezVous> findByHeureContainingIgnoreCase(String heure);
}
