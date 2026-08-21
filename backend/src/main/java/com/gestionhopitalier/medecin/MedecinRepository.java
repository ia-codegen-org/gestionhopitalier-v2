package com.gestionhopitalier.medecin;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MedecinRepository extends JpaRepository<Medecin, Long> {

    // Recherche par serviceHospitalier
    List<Medecin> findByServiceHospitalierId(Long serviceHospitalierId);
    // Recherche par dossierMedical
    List<Medecin> findByDossierMedicalId(Long dossierMedicalId);
    // Recherche par nom
    List<Medecin> findByNom(String nom);
    List<Medecin> findByNomContainingIgnoreCase(String nom);
    // Recherche par prenom
    List<Medecin> findByPrenom(String prenom);
    List<Medecin> findByPrenomContainingIgnoreCase(String prenom);
    // Recherche par status
    List<Medecin> findByStatus(Boolean status);
    // Recherche par specialite
    List<Medecin> findBySpecialite(String specialite);
    List<Medecin> findBySpecialiteContainingIgnoreCase(String specialite);
}
