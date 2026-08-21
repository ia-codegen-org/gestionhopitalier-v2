package com.gestionhopitalier.permission;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

// ✅ Semence initiale de la matrice entité×rôle×action, calculée à la
// génération depuis la configuration saisie — puis éditable à chaud par
// l'admin (page "Gestion des permissions") sans jamais retoucher ce fichier.
@Component
@RequiredArgsConstructor
public class PermissionSeeder implements CommandLineRunner {

    private final PermissionRepository permissionRepository;

    @Override
    public void run(String... args) {
        if (permissionRepository.count() > 0) {
            return;
        }
        permissionRepository.saveAll(List.of(
            row("Medecin", "GET", "USER", false, null),
            row("Medecin", "GET", "ADMIN", true, null),
            row("Medecin", "GET", "MEDECIN", true, null),
            row("Medecin", "GET", "PATIENT", true, null),
            row("Medecin", "POST", "USER", false, null),
            row("Medecin", "POST", "ADMIN", true, null),
            row("Medecin", "POST", "MEDECIN", false, null),
            row("Medecin", "POST", "PATIENT", false, null),
            row("Medecin", "PUT", "USER", false, null),
            row("Medecin", "PUT", "ADMIN", true, null),
            row("Medecin", "PUT", "MEDECIN", false, null),
            row("Medecin", "PUT", "PATIENT", false, null),
            row("Medecin", "DELETE", "USER", false, null),
            row("Medecin", "DELETE", "ADMIN", true, null),
            row("Medecin", "DELETE", "MEDECIN", false, null),
            row("Medecin", "DELETE", "PATIENT", false, null),
            row("MedecinGeneraliste", "GET", "USER", false, null),
            row("MedecinGeneraliste", "GET", "ADMIN", true, null),
            row("MedecinGeneraliste", "GET", "MEDECIN", true, null),
            row("MedecinGeneraliste", "GET", "PATIENT", false, null),
            row("MedecinGeneraliste", "POST", "USER", false, null),
            row("MedecinGeneraliste", "POST", "ADMIN", true, null),
            row("MedecinGeneraliste", "POST", "MEDECIN", false, null),
            row("MedecinGeneraliste", "POST", "PATIENT", false, null),
            row("MedecinGeneraliste", "PUT", "USER", false, null),
            row("MedecinGeneraliste", "PUT", "ADMIN", true, null),
            row("MedecinGeneraliste", "PUT", "MEDECIN", false, null),
            row("MedecinGeneraliste", "PUT", "PATIENT", false, null),
            row("MedecinGeneraliste", "DELETE", "USER", false, null),
            row("MedecinGeneraliste", "DELETE", "ADMIN", true, null),
            row("MedecinGeneraliste", "DELETE", "MEDECIN", false, null),
            row("MedecinGeneraliste", "DELETE", "PATIENT", false, null),
            row("MedecinSpecialiste", "GET", "USER", false, null),
            row("MedecinSpecialiste", "GET", "ADMIN", true, null),
            row("MedecinSpecialiste", "GET", "MEDECIN", true, null),
            row("MedecinSpecialiste", "GET", "PATIENT", false, null),
            row("MedecinSpecialiste", "POST", "USER", false, null),
            row("MedecinSpecialiste", "POST", "ADMIN", true, null),
            row("MedecinSpecialiste", "POST", "MEDECIN", false, null),
            row("MedecinSpecialiste", "POST", "PATIENT", false, null),
            row("MedecinSpecialiste", "PUT", "USER", false, null),
            row("MedecinSpecialiste", "PUT", "ADMIN", true, null),
            row("MedecinSpecialiste", "PUT", "MEDECIN", false, null),
            row("MedecinSpecialiste", "PUT", "PATIENT", false, null),
            row("MedecinSpecialiste", "DELETE", "USER", false, null),
            row("MedecinSpecialiste", "DELETE", "ADMIN", true, null),
            row("MedecinSpecialiste", "DELETE", "MEDECIN", false, null),
            row("MedecinSpecialiste", "DELETE", "PATIENT", false, null),
            row("Patient", "GET", "USER", false, null),
            row("Patient", "GET", "ADMIN", true, null),
            row("Patient", "GET", "MEDECIN", true, null),
            row("Patient", "GET", "PATIENT", true, null),
            row("Patient", "POST", "USER", false, null),
            row("Patient", "POST", "ADMIN", true, null),
            row("Patient", "POST", "MEDECIN", false, null),
            row("Patient", "POST", "PATIENT", true, null),
            row("Patient", "PUT", "USER", false, null),
            row("Patient", "PUT", "ADMIN", true, null),
            row("Patient", "PUT", "MEDECIN", false, null),
            row("Patient", "PUT", "PATIENT", true, null),
            row("Patient", "DELETE", "USER", false, null),
            row("Patient", "DELETE", "ADMIN", true, null),
            row("Patient", "DELETE", "MEDECIN", false, null),
            row("Patient", "DELETE", "PATIENT", true, null),
            row("ServiceHospitalier", "GET", "USER", false, null),
            row("ServiceHospitalier", "GET", "ADMIN", true, null),
            row("ServiceHospitalier", "GET", "MEDECIN", true, null),
            row("ServiceHospitalier", "GET", "PATIENT", false, null),
            row("ServiceHospitalier", "POST", "USER", false, null),
            row("ServiceHospitalier", "POST", "ADMIN", true, null),
            row("ServiceHospitalier", "POST", "MEDECIN", false, null),
            row("ServiceHospitalier", "POST", "PATIENT", false, null),
            row("ServiceHospitalier", "PUT", "USER", false, null),
            row("ServiceHospitalier", "PUT", "ADMIN", true, null),
            row("ServiceHospitalier", "PUT", "MEDECIN", false, null),
            row("ServiceHospitalier", "PUT", "PATIENT", false, null),
            row("ServiceHospitalier", "DELETE", "USER", false, null),
            row("ServiceHospitalier", "DELETE", "ADMIN", true, null),
            row("ServiceHospitalier", "DELETE", "MEDECIN", false, null),
            row("ServiceHospitalier", "DELETE", "PATIENT", false, null),
            row("RendezVous", "GET", "USER", false, null),
            row("RendezVous", "GET", "ADMIN", true, null),
            row("RendezVous", "GET", "MEDECIN", true, null),
            row("RendezVous", "GET", "PATIENT", true, null),
            row("RendezVous", "POST", "USER", false, null),
            row("RendezVous", "POST", "ADMIN", true, null),
            row("RendezVous", "POST", "MEDECIN", false, null),
            row("RendezVous", "POST", "PATIENT", true, null),
            row("RendezVous", "PUT", "USER", false, null),
            row("RendezVous", "PUT", "ADMIN", true, null),
            row("RendezVous", "PUT", "MEDECIN", false, null),
            row("RendezVous", "PUT", "PATIENT", true, null),
            row("RendezVous", "DELETE", "USER", false, null),
            row("RendezVous", "DELETE", "ADMIN", true, null),
            row("RendezVous", "DELETE", "MEDECIN", false, null),
            row("RendezVous", "DELETE", "PATIENT", true, null),
            row("Salle", "GET", "USER", false, null),
            row("Salle", "GET", "ADMIN", true, null),
            row("Salle", "GET", "MEDECIN", true, null),
            row("Salle", "GET", "PATIENT", false, null),
            row("Salle", "POST", "USER", false, null),
            row("Salle", "POST", "ADMIN", true, null),
            row("Salle", "POST", "MEDECIN", false, null),
            row("Salle", "POST", "PATIENT", false, null),
            row("Salle", "PUT", "USER", false, null),
            row("Salle", "PUT", "ADMIN", true, null),
            row("Salle", "PUT", "MEDECIN", false, null),
            row("Salle", "PUT", "PATIENT", false, null),
            row("Salle", "DELETE", "USER", false, null),
            row("Salle", "DELETE", "ADMIN", true, null),
            row("Salle", "DELETE", "MEDECIN", false, null),
            row("Salle", "DELETE", "PATIENT", false, null),
            row("DossierMedical", "GET", "USER", false, null),
            row("DossierMedical", "GET", "ADMIN", true, null),
            row("DossierMedical", "GET", "MEDECIN", true, null),
            row("DossierMedical", "GET", "PATIENT", false, null),
            row("DossierMedical", "POST", "USER", false, null),
            row("DossierMedical", "POST", "ADMIN", true, null),
            row("DossierMedical", "POST", "MEDECIN", false, null),
            row("DossierMedical", "POST", "PATIENT", false, null),
            row("DossierMedical", "PUT", "USER", false, null),
            row("DossierMedical", "PUT", "ADMIN", true, null),
            row("DossierMedical", "PUT", "MEDECIN", false, null),
            row("DossierMedical", "PUT", "PATIENT", false, null),
            row("DossierMedical", "DELETE", "USER", false, null),
            row("DossierMedical", "DELETE", "ADMIN", true, null),
            row("DossierMedical", "DELETE", "MEDECIN", false, null),
            row("DossierMedical", "DELETE", "PATIENT", false, null)
        ));
    }

    private Permission row(String entityName, String action, String role,
            boolean allowed, String readScope) {
        return Permission.builder()
                .entityName(entityName)
                .action(action)
                .role(role)
                .allowed(allowed)
                .readScope(readScope)
                .build();
    }
}
