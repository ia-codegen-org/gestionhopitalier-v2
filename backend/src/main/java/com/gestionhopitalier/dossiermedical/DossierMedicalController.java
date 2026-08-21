package com.gestionhopitalier.dossiermedical;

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

@Tag(name = "DossierMedical", description = "API de gestion des DossierMedical")
@RestController
@RequestMapping("/api/dossiermedical")
@RequiredArgsConstructor
public class DossierMedicalController {

    private final DossierMedicalService service;

    private final SecurityUtils securityUtils;

    @Operation(
        summary = "Lister tous les DossierMedical",
        description = "Retourne la liste complète des DossierMedical"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    })
    @PreAuthorize("@permissionService.isAllowed('DossierMedical', 'GET')")
    @GetMapping
    public ResponseEntity<List<DossierMedicalResponseDTO>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @Operation(
        summary = "Compter les DossierMedical",
        description = "Retourne le nombre total de DossierMedical"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Nombre retourné avec succès")
    })
    @PreAuthorize("@permissionService.isAllowed('DossierMedical', 'GET')")
    @GetMapping("/count")
    public ResponseEntity<Long> count() {
        return ResponseEntity.ok(service.count());
    }

    @Operation(
        summary = "Trouver un DossierMedical par ID",
        description = "Retourne un DossierMedical selon son identifiant"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "DossierMedical trouvé"),
        @ApiResponse(responseCode = "404", description = "DossierMedical non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('DossierMedical', 'GET')")
    @GetMapping("/{id}")
    public ResponseEntity<DossierMedicalResponseDTO> findById(
            @Parameter(description = "ID du DossierMedical") @PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PreAuthorize("@permissionService.isAllowed('DossierMedical', 'POST')")
    @PostMapping
    public ResponseEntity<DossierMedicalResponseDTO> create(
            @Valid @RequestBody DossierMedicalCreateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(dto));
    }


    // ─── Medecin (OneToOne) ───
    @Operation(
        summary = "Obtenir le Medecin d'un DossierMedical",
        description = "Retourne le Medecin associé à un DossierMedical"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Medecin retourné avec succès"),
        @ApiResponse(responseCode = "404", description = "DossierMedical non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('DossierMedical', 'GET')")
    @GetMapping("/{id}/medecin")
    public ResponseEntity<MedecinResponseDTO> getMedecinOfDossierMedical(
            @Parameter(description = "ID du DossierMedical") @PathVariable Long id) {
        return ResponseEntity.ok(service.findMedecinByDossierMedicalId(id));
    }

    @Operation(
        summary = "Mettre à jour un DossierMedical",
        description = "Met à jour les informations d'un DossierMedical existant"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "DossierMedical mis à jour avec succès"),
        @ApiResponse(responseCode = "400", description = "Données invalides"),
        @ApiResponse(responseCode = "404", description = "DossierMedical non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('DossierMedical', 'PUT')")
    @PutMapping("/{id}")
    public ResponseEntity<DossierMedicalResponseDTO> update(
            @Parameter(description = "ID du DossierMedical") @PathVariable Long id,
            @Valid @RequestBody DossierMedicalUpdateDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @Operation(
        summary = "Supprimer un DossierMedical",
        description = "Supprime un DossierMedical selon son identifiant"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "DossierMedical supprimé avec succès"),
        @ApiResponse(responseCode = "404", description = "DossierMedical non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('DossierMedical', 'DELETE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID du DossierMedical") @PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
