package com.gestionhopitalier.medecinspecialiste;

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

@Tag(name = "MedecinSpecialiste", description = "API de gestion des MedecinSpecialiste")
@RestController
@RequestMapping("/api/medecinspecialiste")
@RequiredArgsConstructor
public class MedecinSpecialisteController {

    private final MedecinSpecialisteService service;

    private final SecurityUtils securityUtils;

    @Operation(
        summary = "Lister tous les MedecinSpecialiste",
        description = "Retourne la liste complète des MedecinSpecialiste"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    })
    @PreAuthorize("@permissionService.isAllowed('MedecinSpecialiste', 'GET')")
    @GetMapping
    public ResponseEntity<List<MedecinSpecialisteResponseDTO>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @Operation(
        summary = "Compter les MedecinSpecialiste",
        description = "Retourne le nombre total de MedecinSpecialiste"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Nombre retourné avec succès")
    })
    @PreAuthorize("@permissionService.isAllowed('MedecinSpecialiste', 'GET')")
    @GetMapping("/count")
    public ResponseEntity<Long> count() {
        return ResponseEntity.ok(service.count());
    }

    @Operation(
        summary = "Trouver un MedecinSpecialiste par ID",
        description = "Retourne un MedecinSpecialiste selon son identifiant"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "MedecinSpecialiste trouvé"),
        @ApiResponse(responseCode = "404", description = "MedecinSpecialiste non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('MedecinSpecialiste', 'GET')")
    @GetMapping("/{id}")
    public ResponseEntity<MedecinSpecialisteResponseDTO> findById(
            @Parameter(description = "ID du MedecinSpecialiste") @PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PreAuthorize("@permissionService.isAllowed('MedecinSpecialiste', 'POST')")
    @PostMapping
    public ResponseEntity<MedecinSpecialisteResponseDTO> create(
            @Valid @RequestBody MedecinSpecialisteCreateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(dto));
    }


    @Operation(
        summary = "Mettre à jour un MedecinSpecialiste",
        description = "Met à jour les informations d'un MedecinSpecialiste existant"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "MedecinSpecialiste mis à jour avec succès"),
        @ApiResponse(responseCode = "400", description = "Données invalides"),
        @ApiResponse(responseCode = "404", description = "MedecinSpecialiste non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('MedecinSpecialiste', 'PUT')")
    @PutMapping("/{id}")
    public ResponseEntity<MedecinSpecialisteResponseDTO> update(
            @Parameter(description = "ID du MedecinSpecialiste") @PathVariable Long id,
            @Valid @RequestBody MedecinSpecialisteUpdateDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @Operation(
        summary = "Supprimer un MedecinSpecialiste",
        description = "Supprime un MedecinSpecialiste selon son identifiant"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "MedecinSpecialiste supprimé avec succès"),
        @ApiResponse(responseCode = "404", description = "MedecinSpecialiste non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('MedecinSpecialiste', 'DELETE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID du MedecinSpecialiste") @PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
