package com.gestionhopitalier.servicehospitalier;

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
import com.gestionhopitalier.salle.SalleResponseDTO;

@Tag(name = "ServiceHospitalier", description = "API de gestion des ServiceHospitalier")
@RestController
@RequestMapping("/api/servicehospitalier")
@RequiredArgsConstructor
public class ServiceHospitalierController {

    private final ServiceHospitalierService service;

    private final SecurityUtils securityUtils;

    @Operation(
        summary = "Lister tous les ServiceHospitalier",
        description = "Retourne la liste complète des ServiceHospitalier"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    })
    @PreAuthorize("@permissionService.isAllowed('ServiceHospitalier', 'GET')")
    @GetMapping
    public ResponseEntity<List<ServiceHospitalierResponseDTO>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @Operation(
        summary = "Compter les ServiceHospitalier",
        description = "Retourne le nombre total de ServiceHospitalier"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Nombre retourné avec succès")
    })
    @PreAuthorize("@permissionService.isAllowed('ServiceHospitalier', 'GET')")
    @GetMapping("/count")
    public ResponseEntity<Long> count() {
        return ResponseEntity.ok(service.count());
    }

    @Operation(
        summary = "Trouver un ServiceHospitalier par ID",
        description = "Retourne un ServiceHospitalier selon son identifiant"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "ServiceHospitalier trouvé"),
        @ApiResponse(responseCode = "404", description = "ServiceHospitalier non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('ServiceHospitalier', 'GET')")
    @GetMapping("/{id}")
    public ResponseEntity<ServiceHospitalierResponseDTO> findById(
            @Parameter(description = "ID du ServiceHospitalier") @PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PreAuthorize("@permissionService.isAllowed('ServiceHospitalier', 'POST')")
    @PostMapping
    public ResponseEntity<ServiceHospitalierResponseDTO> create(
            @Valid @RequestBody ServiceHospitalierCreateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(dto));
    }


    // ─── Medecin (OneToMany) ───
    @Operation(
        summary = "Lister les Medecin de ServiceHospitalier",
        description = "Retourne tous les Medecin liés à un ServiceHospitalier donné"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Liste retournée avec succès"),
        @ApiResponse(responseCode = "404", description = "ServiceHospitalier non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('ServiceHospitalier', 'GET')")
    @GetMapping("/{id}/medecins")
    public ResponseEntity<List<MedecinResponseDTO>> getMedecinsOfServiceHospitalier(
            @Parameter(description = "ID du ServiceHospitalier") @PathVariable Long id) {
        return ResponseEntity.ok(service.findMedecinsByServiceHospitalierId(id));
    }

    // ─── Salle (OneToMany) ───
    @Operation(
        summary = "Lister les Salle de ServiceHospitalier",
        description = "Retourne tous les Salle liés à un ServiceHospitalier donné"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Liste retournée avec succès"),
        @ApiResponse(responseCode = "404", description = "ServiceHospitalier non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('ServiceHospitalier', 'GET')")
    @GetMapping("/{id}/salles")
    public ResponseEntity<List<SalleResponseDTO>> getSallesOfServiceHospitalier(
            @Parameter(description = "ID du ServiceHospitalier") @PathVariable Long id) {
        return ResponseEntity.ok(service.findSallesByServiceHospitalierId(id));
    }

    @Operation(
        summary = "Mettre à jour un ServiceHospitalier",
        description = "Met à jour les informations d'un ServiceHospitalier existant"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "ServiceHospitalier mis à jour avec succès"),
        @ApiResponse(responseCode = "400", description = "Données invalides"),
        @ApiResponse(responseCode = "404", description = "ServiceHospitalier non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('ServiceHospitalier', 'PUT')")
    @PutMapping("/{id}")
    public ResponseEntity<ServiceHospitalierResponseDTO> update(
            @Parameter(description = "ID du ServiceHospitalier") @PathVariable Long id,
            @Valid @RequestBody ServiceHospitalierUpdateDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @Operation(
        summary = "Supprimer un ServiceHospitalier",
        description = "Supprime un ServiceHospitalier selon son identifiant"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "ServiceHospitalier supprimé avec succès"),
        @ApiResponse(responseCode = "404", description = "ServiceHospitalier non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('ServiceHospitalier', 'DELETE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID du ServiceHospitalier") @PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
