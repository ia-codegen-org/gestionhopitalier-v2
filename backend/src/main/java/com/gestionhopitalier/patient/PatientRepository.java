package com.gestionhopitalier.patient;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Date;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    // Recherche par nom
    List<Patient> findByNom(String nom);
    List<Patient> findByNomContainingIgnoreCase(String nom);
    // Recherche par prenom
    List<Patient> findByPrenom(String prenom);
    List<Patient> findByPrenomContainingIgnoreCase(String prenom);
    // Recherche par dateNaissance
    List<Patient> findByDateNaissance(Date dateNaissance);
    List<Patient> findByDateNaissanceBetween(Date start, Date end);
}
