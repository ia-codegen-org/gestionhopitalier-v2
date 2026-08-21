package com.gestionhopitalier.rendezvous;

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
import com.gestionhopitalier.medecin.MedecinResponseDTO;
import com.gestionhopitalier.patient.PatientResponseDTO;

@Tag(name = "RendezVous", description = "API de gestion des RendezVous")
@RestController
@RequestMapping("/api/rendezvous")
@RequiredArgsConstructor
public class RendezVousController {

    private final RendezVousService service;

    private final SecurityUtils securityUtils;

    @Operation(
        summary = "Lister tous les RendezVous",
        description = "Retourne la liste complète des RendezVous"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    })
    @PreAuthorize("@permissionService.isAllowed('RendezVous', 'GET')")
    @GetMapping
    public ResponseEntity<List<RendezVousResponseDTO>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @Operation(
        summary = "Compter les RendezVous",
        description = "Retourne le nombre total de RendezVous"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Nombre retourné avec succès")
    })
    @PreAuthorize("@permissionService.isAllowed('RendezVous', 'GET')")
    @GetMapping("/count")
    public ResponseEntity<Long> count() {
        return ResponseEntity.ok(service.count());
    }

    @Operation(
        summary = "Trouver un RendezVous par ID",
        description = "Retourne un RendezVous selon son identifiant"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "RendezVous trouvé"),
        @ApiResponse(responseCode = "404", description = "RendezVous non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('RendezVous', 'GET')")
    @GetMapping("/{id}")
    public ResponseEntity<RendezVousResponseDTO> findById(
            @Parameter(description = "ID du RendezVous") @PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PreAuthorize("@permissionService.isAllowed('RendezVous', 'POST')")
    @PostMapping
    public ResponseEntity<RendezVousResponseDTO> create(
            @Valid @RequestBody RendezVousCreateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(dto));
    }


    // ─── Medecin (ManyToOne) ───
    @Operation(
        summary = "Lister les RendezVous par Medecin",
        description = "Retourne tous les RendezVous liés à un Medecin donné"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    })
    @PreAuthorize("@permissionService.isAllowed('RendezVous', 'GET')")
    @GetMapping("/medecin/{medecinId}")
    public ResponseEntity<List<RendezVousResponseDTO>> getByMedecin(
            @Parameter(description = "ID du Medecin") @PathVariable Long medecinId) {
        return ResponseEntity.ok(service.findByMedecinId(medecinId));
    }

    // ─── Patient (ManyToOne) ───
    @Operation(
        summary = "Lister les RendezVous par Patient",
        description = "Retourne tous les RendezVous liés à un Patient donné"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    })
    @PreAuthorize("@permissionService.isAllowed('RendezVous', 'GET')")
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<RendezVousResponseDTO>> getByPatient(
            @Parameter(description = "ID du Patient") @PathVariable Long patientId) {
        return ResponseEntity.ok(service.findByPatientId(patientId));
    }

    @Operation(
        summary = "Mettre à jour un RendezVous",
        description = "Met à jour les informations d'un RendezVous existant"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "RendezVous mis à jour avec succès"),
        @ApiResponse(responseCode = "400", description = "Données invalides"),
        @ApiResponse(responseCode = "404", description = "RendezVous non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('RendezVous', 'PUT')")
    @PutMapping("/{id}")
    public ResponseEntity<RendezVousResponseDTO> update(
            @Parameter(description = "ID du RendezVous") @PathVariable Long id,
            @Valid @RequestBody RendezVousUpdateDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @Operation(
        summary = "Supprimer un RendezVous",
        description = "Supprime un RendezVous selon son identifiant"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "RendezVous supprimé avec succès"),
        @ApiResponse(responseCode = "404", description = "RendezVous non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('RendezVous', 'DELETE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID du RendezVous") @PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
