package com.gestionhopitalier.medecinspecialiste;

import lombok.*;
import java.util.List;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO de réponse pour MedecinSpecialiste")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedecinSpecialisteResponseDTO {

    @Schema(description = "Identifiant unique", example = "1")
    private Long id;

    @Schema(description = "Nom d'utilisateur", example = "medecinspecialiste.exemple")
    private String username;

    @Schema(description = "Email", example = "medecinspecialiste@exemple.com")
    private String email;

    @Schema(description = "Rôle", example = "FORMATEUR")
    private String role;

    @Schema(description = "Compte actif", example = "true")
    private boolean enabled;

    @Schema(description = "nom de MedecinSpecialiste", example = "exemple")
    @NotBlank(message = "nom ne peut pas être vide")
    private String nom;

    @Schema(description = "prenom de MedecinSpecialiste", example = "exemple")
    @NotBlank(message = "prenom ne peut pas être vide")
    private String prenom;

    @Schema(description = "status de MedecinSpecialiste", example = "true")
    @NotNull(message = "status ne peut pas être null")
    private Boolean status;

    @Schema(description = "specialite de MedecinSpecialiste", example = "exemple")
    @NotBlank(message = "specialite ne peut pas être vide")
    private String specialite;

    @Schema(description = "sousSpecialite de MedecinSpecialiste", example = "exemple")
    @NotBlank(message = "sousSpecialite ne peut pas être vide")
    private String sousSpecialite;

    @Schema(description = "tarifConsultation de MedecinSpecialiste", example = "1.0")
    @Min(value = 0, message = "tarifConsultation doit etre positif")
    @NotNull(message = "tarifConsultation ne peut pas être null")
    private Double tarifConsultation;

}
