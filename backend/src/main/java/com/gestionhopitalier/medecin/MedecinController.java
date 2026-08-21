package com.gestionhopitalier.medecin;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import com.gestionhopitalier.security.SecurityUtils;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.gestionhopitalier.servicehospitalier.ServiceHospitalierResponseDTO;
import com.gestionhopitalier.rendezvous.RendezVousResponseDTO;
import com.gestionhopitalier.salle.SalleResponseDTO;
import com.gestionhopitalier.dossiermedical.DossierMedicalResponseDTO;

@Tag(name = "Medecin", description = "API de gestion des Medecin")
@RestController
@RequestMapping("/api/medecin")
@RequiredArgsConstructor
public class MedecinController {

    private final MedecinService service;

    private final SecurityUtils securityUtils;

    @Operation(
        summary = "Lister tous les Medecin",
        description = "Retourne la liste complète des Medecin"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    })
    @PreAuthorize("@permissionService.isAllowed('Medecin', 'GET')")
    @GetMapping
    public ResponseEntity<List<MedecinResponseDTO>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @Operation(
        summary = "Compter les Medecin",
        description = "Retourne le nombre total de Medecin"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Nombre retourné avec succès")
    })
    @PreAuthorize("@permissionService.isAllowed('Medecin', 'GET')")
    @GetMapping("/count")
    public ResponseEntity<Long> count() {
        return ResponseEntity.ok(service.count());
    }

    @Operation(
        summary = "Trouver un Medecin par ID",
        description = "Retourne un Medecin selon son identifiant"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Medecin trouvé"),
        @ApiResponse(responseCode = "404", description = "Medecin non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('Medecin', 'GET')")
    @GetMapping("/{id}")
    public ResponseEntity<MedecinResponseDTO> findById(
            @Parameter(description = "ID du Medecin") @PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PreAuthorize("@permissionService.isAllowed('Medecin', 'POST')")
    @PostMapping
    public ResponseEntity<MedecinResponseDTO> create(
            @Valid @RequestBody MedecinCreateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(dto));
    }


    // ─── ServiceHospitalier (ManyToOne) ───
    @Operation(
        summary = "Lister les Medecin par ServiceHospitalier",
        description = "Retourne tous les Medecin liés à un ServiceHospitalier donné"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    })
    @PreAuthorize("@permissionService.isAllowed('Medecin', 'GET')")
    @GetMapping("/serviceHospitalier/{serviceHospitalierId}")
    public ResponseEntity<List<MedecinResponseDTO>> getByServiceHospitalier(
            @Parameter(description = "ID du ServiceHospitalier") @PathVariable Long serviceHospitalierId) {
        return ResponseEntity.ok(service.findByServiceHospitalierId(serviceHospitalierId));
    }

    // ─── RendezVous (OneToMany) ───
    @Operation(
        summary = "Lister les RendezVous de Medecin",
        description = "Retourne tous les RendezVous liés à un Medecin donné"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Liste retournée avec succès"),
        @ApiResponse(responseCode = "404", description = "Medecin non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('Medecin', 'GET')")
    @GetMapping("/{id}/rendezVous")
    public ResponseEntity<List<RendezVousResponseDTO>> getRendezVousOfMedecin(
            @Parameter(description = "ID du Medecin") @PathVariable Long id) {
        return ResponseEntity.ok(service.findRendezVousByMedecinId(id));
    }

    // ─── Salle (ManyToMany) ───
    @Operation(
        summary = "Lister les Salle de Medecin",
        description = "Retourne tous les Salle associés à un Medecin"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Liste retournée avec succès"),
        @ApiResponse(responseCode = "404", description = "Medecin non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('Medecin', 'GET')")
    @GetMapping("/{id}/salles")
    public ResponseEntity<List<SalleResponseDTO>> getSallesOfMedecin(
            @Parameter(description = "ID du Medecin") @PathVariable Long id) {
        return ResponseEntity.ok(service.findSallesByMedecinId(id));
    }

    @Operation(
        summary = "Ajouter Salle à Medecin",
        description = "Associe un Salle à un Medecin"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Association effectuée"),
        @ApiResponse(responseCode = "404", description = "Entité non trouvée")
    })
    @PreAuthorize("@permissionService.isAllowed('Medecin', 'POST')")
    @PostMapping("/{medecinId}/salles/{salleId}")
    public ResponseEntity<Void> addSalleToMedecin(
            @Parameter(description = "ID du Medecin") @PathVariable Long medecinId,
            @Parameter(description = "ID du Salle") @PathVariable Long salleId) {
        service.addSalleToMedecin(medecinId, salleId);
        return ResponseEntity.ok().build();
    }

    @Operation(
        summary = "Retirer Salle de Medecin",
        description = "Supprime l'association entre un Salle et un Medecin"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Association supprimée"),
        @ApiResponse(responseCode = "404", description = "Entité non trouvée")
    })
    @PreAuthorize("@permissionService.isAllowed('Medecin', 'DELETE')")
    @DeleteMapping("/{medecinId}/salles/{salleId}")
    public ResponseEntity<Void> removeSalleFromMedecin(
            @Parameter(description = "ID du Medecin") @PathVariable Long medecinId,
            @Parameter(description = "ID du Salle") @PathVariable Long salleId) {
        service.removeSalleFromMedecin(medecinId, salleId);
        return ResponseEntity.noContent().build();
    }

    // ─── DossierMedical (OneToOne) ───
    @Operation(
        summary = "Obtenir le DossierMedical d'un Medecin",
        description = "Retourne le DossierMedical associé à un Medecin"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "DossierMedical retourné avec succès"),
        @ApiResponse(responseCode = "404", description = "Medecin non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('Medecin', 'GET')")
    @GetMapping("/{id}/dossierMedical")
    public ResponseEntity<DossierMedicalResponseDTO> getDossierMedicalOfMedecin(
            @Parameter(description = "ID du Medecin") @PathVariable Long id) {
        return ResponseEntity.ok(service.findDossierMedicalByMedecinId(id));
    }

    @Operation(
        summary = "Mettre à jour un Medecin",
        description = "Met à jour les informations d'un Medecin existant"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Medecin mis à jour avec succès"),
        @ApiResponse(responseCode = "400", description = "Données invalides"),
        @ApiResponse(responseCode = "404", description = "Medecin non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('Medecin', 'PUT')")
    @PutMapping("/{id}")
    public ResponseEntity<MedecinResponseDTO> update(
            @Parameter(description = "ID du Medecin") @PathVariable Long id,
            @Valid @RequestBody MedecinUpdateDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @Operation(
        summary = "Supprimer un Medecin",
        description = "Supprime un Medecin selon son identifiant"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Medecin supprimé avec succès"),
        @ApiResponse(responseCode = "404", description = "Medecin non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('Medecin', 'DELETE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID du Medecin") @PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
