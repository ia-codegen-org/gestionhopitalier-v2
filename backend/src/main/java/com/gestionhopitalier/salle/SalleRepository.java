package com.gestionhopitalier.salle;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SalleRepository extends JpaRepository<Salle, Long> {

    // Vérification d'unicité — nom
    boolean existsByNom(String nom);
    boolean existsByNomAndIdNot(String nom, Long id);
    // ✅ Données privées (propriétaire) + données publiques (admin)
    List<Salle> findByCreatedByOrCreatedByIsNull(String createdBy);

    // Recherche par serviceHospitalier
    List<Salle> findByServiceHospitalierId(Long serviceHospitalierId);
    // Recherche par nom
    List<Salle> findByNom(String nom);
    List<Salle> findByNomContainingIgnoreCase(String nom);
    // Recherche par capaciteMax
    List<Salle> findByCapaciteMax(Integer capaciteMax);
    List<Salle> findByCapaciteMaxLessThan(Integer capaciteMax);
    List<Salle> findByCapaciteMaxGreaterThan(Integer capaciteMax);
}
