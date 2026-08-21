package com.gestionhopitalier.medecinspecialiste;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MedecinSpecialisteRepository extends JpaRepository<MedecinSpecialiste, Long> {

    // Recherche par sousSpecialite
    List<MedecinSpecialiste> findBySousSpecialite(String sousSpecialite);
    List<MedecinSpecialiste> findBySousSpecialiteContainingIgnoreCase(String sousSpecialite);
    // Recherche par tarifConsultation
    List<MedecinSpecialiste> findByTarifConsultation(Double tarifConsultation);
    List<MedecinSpecialiste> findByTarifConsultationLessThan(Double tarifConsultation);
    List<MedecinSpecialiste> findByTarifConsultationGreaterThan(Double tarifConsultation);
}
