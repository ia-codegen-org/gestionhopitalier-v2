package com.gestionhopitalier.patient;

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
import com.gestionhopitalier.rendezvous.RendezVousResponseDTO;

@Tag(name = "Patient", description = "API de gestion des Patient")
@RestController
@RequestMapping("/api/patient")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService service;

    private final SecurityUtils securityUtils;

    @Operation(
        summary = "Lister tous les Patient",
        description = "Retourne la liste complète des Patient"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    })
    @PreAuthorize("@permissionService.isAllowed('Patient', 'GET')")
    @GetMapping
    public ResponseEntity<List<PatientResponseDTO>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @Operation(
        summary = "Compter les Patient",
        description = "Retourne le nombre total de Patient"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Nombre retourné avec succès")
    })
    @PreAuthorize("@permissionService.isAllowed('Patient', 'GET')")
    @GetMapping("/count")
    public ResponseEntity<Long> count() {
        return ResponseEntity.ok(service.count());
    }

    @Operation(
        summary = "Trouver un Patient par ID",
        description = "Retourne un Patient selon son identifiant"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Patient trouvé"),
        @ApiResponse(responseCode = "404", description = "Patient non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('Patient', 'GET')")
    @GetMapping("/{id}")
    public ResponseEntity<PatientResponseDTO> findById(
            @Parameter(description = "ID du Patient") @PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PreAuthorize("@permissionService.isAllowed('Patient', 'POST')")
    @PostMapping
    public ResponseEntity<PatientResponseDTO> create(
            @Valid @RequestBody PatientCreateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(dto));
    }


    // ─── RendezVous (OneToMany) ───
    @Operation(
        summary = "Lister les RendezVous de Patient",
        description = "Retourne tous les RendezVous liés à un Patient donné"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Liste retournée avec succès"),
        @ApiResponse(responseCode = "404", description = "Patient non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('Patient', 'GET')")
    @GetMapping("/{id}/rendezVous")
    public ResponseEntity<List<RendezVousResponseDTO>> getRendezVousOfPatient(
            @Parameter(description = "ID du Patient") @PathVariable Long id) {
        return ResponseEntity.ok(service.findRendezVousByPatientId(id));
    }

    @Operation(
        summary = "Mettre à jour un Patient",
        description = "Met à jour les informations d'un Patient existant"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Patient mis à jour avec succès"),
        @ApiResponse(responseCode = "400", description = "Données invalides"),
        @ApiResponse(responseCode = "404", description = "Patient non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('Patient', 'PUT')")
    @PutMapping("/{id}")
    public ResponseEntity<PatientResponseDTO> update(
            @Parameter(description = "ID du Patient") @PathVariable Long id,
            @Valid @RequestBody PatientUpdateDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @Operation(
        summary = "Supprimer un Patient",
        description = "Supprime un Patient selon son identifiant"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Patient supprimé avec succès"),
        @ApiResponse(responseCode = "404", description = "Patient non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('Patient', 'DELETE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID du Patient") @PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
