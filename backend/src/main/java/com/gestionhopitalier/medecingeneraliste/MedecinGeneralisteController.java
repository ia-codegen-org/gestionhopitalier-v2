package com.gestionhopitalier.medecingeneraliste;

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

@Tag(name = "MedecinGeneraliste", description = "API de gestion des MedecinGeneraliste")
@RestController
@RequestMapping("/api/medecingeneraliste")
@RequiredArgsConstructor
public class MedecinGeneralisteController {

    private final MedecinGeneralisteService service;

    private final SecurityUtils securityUtils;

    @Operation(
        summary = "Lister tous les MedecinGeneraliste",
        description = "Retourne la liste complète des MedecinGeneraliste"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    })
    @PreAuthorize("@permissionService.isAllowed('MedecinGeneraliste', 'GET')")
    @GetMapping
    public ResponseEntity<List<MedecinGeneralisteResponseDTO>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @Operation(
        summary = "Compter les MedecinGeneraliste",
        description = "Retourne le nombre total de MedecinGeneraliste"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Nombre retourné avec succès")
    })
    @PreAuthorize("@permissionService.isAllowed('MedecinGeneraliste', 'GET')")
    @GetMapping("/count")
    public ResponseEntity<Long> count() {
        return ResponseEntity.ok(service.count());
    }

    @Operation(
        summary = "Trouver un MedecinGeneraliste par ID",
        description = "Retourne un MedecinGeneraliste selon son identifiant"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "MedecinGeneraliste trouvé"),
        @ApiResponse(responseCode = "404", description = "MedecinGeneraliste non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('MedecinGeneraliste', 'GET')")
    @GetMapping("/{id}")
    public ResponseEntity<MedecinGeneralisteResponseDTO> findById(
            @Parameter(description = "ID du MedecinGeneraliste") @PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PreAuthorize("@permissionService.isAllowed('MedecinGeneraliste', 'POST')")
    @PostMapping
    public ResponseEntity<MedecinGeneralisteResponseDTO> create(
            @Valid @RequestBody MedecinGeneralisteCreateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(dto));
    }


    @Operation(
        summary = "Mettre à jour un MedecinGeneraliste",
        description = "Met à jour les informations d'un MedecinGeneraliste existant"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "MedecinGeneraliste mis à jour avec succès"),
        @ApiResponse(responseCode = "400", description = "Données invalides"),
        @ApiResponse(responseCode = "404", description = "MedecinGeneraliste non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('MedecinGeneraliste', 'PUT')")
    @PutMapping("/{id}")
    public ResponseEntity<MedecinGeneralisteResponseDTO> update(
            @Parameter(description = "ID du MedecinGeneraliste") @PathVariable Long id,
            @Valid @RequestBody MedecinGeneralisteUpdateDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @Operation(
        summary = "Supprimer un MedecinGeneraliste",
        description = "Supprime un MedecinGeneraliste selon son identifiant"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "MedecinGeneraliste supprimé avec succès"),
        @ApiResponse(responseCode = "404", description = "MedecinGeneraliste non trouvé")
    })
    @PreAuthorize("@permissionService.isAllowed('MedecinGeneraliste', 'DELETE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID du MedecinGeneraliste") @PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
