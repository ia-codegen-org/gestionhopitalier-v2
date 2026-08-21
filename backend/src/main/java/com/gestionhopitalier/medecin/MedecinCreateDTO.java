package com.gestionhopitalier.medecin;

import lombok.*;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO de création pour Medecin")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = false)
public class MedecinCreateDTO {

    @Schema(description = "Nom d'utilisateur unique", example = "medecin.exemple")
    @NotBlank(message = "Le username ne peut pas être vide")
    private String username;

    @Schema(description = "Email", example = "medecin@exemple.com")
    @NotBlank(message = "L'email ne peut pas être vide")
    @Email(message = "Format email invalide")
    private String email;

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

    // Référence vers ServiceHospitalier
    private Long serviceHospitalierId;

}
