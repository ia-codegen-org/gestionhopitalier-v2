package com.gestionhopitalier.medecingeneraliste;

import lombok.*;
import java.util.List;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO de réponse pour MedecinGeneraliste")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedecinGeneralisteResponseDTO {

    @Schema(description = "Identifiant unique", example = "1")
    private Long id;

    @Schema(description = "Nom d'utilisateur", example = "medecingeneraliste.exemple")
    private String username;

    @Schema(description = "Email", example = "medecingeneraliste@exemple.com")
    private String email;

    @Schema(description = "Rôle", example = "FORMATEUR")
    private String role;

    @Schema(description = "Compte actif", example = "true")
    private boolean enabled;

    @Schema(description = "nom de MedecinGeneraliste", example = "exemple")
    @NotBlank(message = "nom ne peut pas être vide")
    private String nom;

    @Schema(description = "prenom de MedecinGeneraliste", example = "exemple")
    @NotBlank(message = "prenom ne peut pas être vide")
    private String prenom;

    @Schema(description = "status de MedecinGeneraliste", example = "true")
    @NotNull(message = "status ne peut pas être null")
    private Boolean status;

    @Schema(description = "specialite de MedecinGeneraliste", example = "exemple")
    @NotBlank(message = "specialite ne peut pas être vide")
    private String specialite;

    @Schema(description = "secteur de MedecinGeneraliste", example = "exemple")
    @NotBlank(message = "secteur ne peut pas être vide")
    private String secteur;

    @Schema(description = "nbPatientsMax de MedecinGeneraliste", example = "1")
    @Min(value = 0, message = "nbPatientsMax doit etre positif")
    @NotNull(message = "nbPatientsMax ne peut pas être null")
    private Integer nbPatientsMax;

}
