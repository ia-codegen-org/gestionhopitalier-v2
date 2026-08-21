package com.gestionhopitalier.medecingeneraliste;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MedecinGeneralisteRepository extends JpaRepository<MedecinGeneraliste, Long> {

    // Recherche par secteur
    List<MedecinGeneraliste> findBySecteur(String secteur);
    List<MedecinGeneraliste> findBySecteurContainingIgnoreCase(String secteur);
    // Recherche par nbPatientsMax
    List<MedecinGeneraliste> findByNbPatientsMax(Integer nbPatientsMax);
    List<MedecinGeneraliste> findByNbPatientsMaxLessThan(Integer nbPatientsMax);
    List<MedecinGeneraliste> findByNbPatientsMaxGreaterThan(Integer nbPatientsMax);
}
