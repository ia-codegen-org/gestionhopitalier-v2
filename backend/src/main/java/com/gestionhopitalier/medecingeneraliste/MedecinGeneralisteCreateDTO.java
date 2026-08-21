package com.gestionhopitalier.medecingeneraliste;

import lombok.*;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO de création pour MedecinGeneraliste")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = false)
public class MedecinGeneralisteCreateDTO {

    @Schema(description = "Nom d'utilisateur unique", example = "medecingeneraliste.exemple")
    @NotBlank(message = "Le username ne peut pas être vide")
    private String username;

    @Schema(description = "Email", example = "medecingeneraliste@exemple.com")
    @NotBlank(message = "L'email ne peut pas être vide")
    @Email(message = "Format email invalide")
    private String email;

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
