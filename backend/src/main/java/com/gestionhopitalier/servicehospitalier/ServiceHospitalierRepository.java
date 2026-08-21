package com.gestionhopitalier.servicehospitalier;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ServiceHospitalierRepository extends JpaRepository<ServiceHospitalier, Long> {

    // Vérification d'unicité — nom
    boolean existsByNom(String nom);
    boolean existsByNomAndIdNot(String nom, Long id);
    // ✅ Données privées (propriétaire) + données publiques (admin)
    List<ServiceHospitalier> findByCreatedByOrCreatedByIsNull(String createdBy);

    // Recherche par nom
    List<ServiceHospitalier> findByNom(String nom);
    List<ServiceHospitalier> findByNomContainingIgnoreCase(String nom);
    // Recherche par description
    List<ServiceHospitalier> findByDescription(String description);
    List<ServiceHospitalier> findByDescriptionContainingIgnoreCase(String description);
}
