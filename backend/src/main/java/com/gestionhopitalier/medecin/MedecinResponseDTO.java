package com.gestionhopitalier.medecin;

import lombok.*;
import java.util.List;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO de réponse pour Medecin")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedecinResponseDTO {

    @Schema(description = "Identifiant unique", example = "1")
    private Long id;

    @Schema(description = "Nom d'utilisateur", example = "medecin.exemple")
    private String username;

    @Schema(description = "Email", example = "medecin@exemple.com")
    private String email;

    @Schema(description = "Rôle", example = "FORMATEUR")
    private String role;

    @Schema(description = "Compte actif", example = "true")
    private boolean enabled;

    @Schema(description = "nom de Medecin", example = "exemple")
    @NotBlank(message = "nom ne peut pas être vide")
    private String nom;

    @Schema(description = "prenom de Medecin", example = "exemple")
    @NotBlank(message = "prenom ne peut pas être vide")
    private String prenom;

    @Schema(description = "status de Medecin", example = "true")
    @NotNull(message = "status ne peut pas être null")
    private Boolean status;

    @Schema(description = "specialite de Medecin", example = "exemple")
    @NotBlank(message = "specialite ne peut pas être vide")
    private String specialite;

    @Schema(description = "ID de ServiceHospitalier", example = "1")
    private Long serviceHospitalierId;

    @Schema(description = "nbRendezVous")
    private Integer nbRendezVous;

}
