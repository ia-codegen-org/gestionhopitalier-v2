package com.gestionhopitalier.dossiermedical;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Date;

public interface DossierMedicalRepository extends JpaRepository<DossierMedical, Long> {

    // Vérification d'unicité — numeroLicence
    boolean existsByNumeroLicence(String numeroLicence);
    boolean existsByNumeroLicenceAndIdNot(String numeroLicence, Long id);
    // ✅ Données privées (propriétaire) + données publiques (admin)
    List<DossierMedical> findByCreatedByOrCreatedByIsNull(String createdBy);

    // Recherche par medecin
    List<DossierMedical> findByMedecinId(Long medecinId);
    // Recherche par dateEntree
    List<DossierMedical> findByDateEntree(Date dateEntree);
    List<DossierMedical> findByDateEntreeBetween(Date start, Date end);
    // Recherche par numeroLicence
    List<DossierMedical> findByNumeroLicence(String numeroLicence);
    List<DossierMedical> findByNumeroLicenceContainingIgnoreCase(String numeroLicence);
    // Recherche par statut
    List<DossierMedical> findByStatut(String statut);
    List<DossierMedical> findByStatutContainingIgnoreCase(String statut);
}
