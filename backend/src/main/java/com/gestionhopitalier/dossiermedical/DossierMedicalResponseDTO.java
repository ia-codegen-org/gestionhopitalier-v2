package com.gestionhopitalier.dossiermedical;

import lombok.*;
import java.util.List;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.Date;

@Schema(description = "DTO de réponse pour DossierMedical")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DossierMedicalResponseDTO {

    @Schema(description = "Identifiant unique", example = "1")
    private Long id;

    @Schema(description = "Créé par", example = "formateur1")
    private String createdBy;

    @Schema(description = "dateEntree de DossierMedical", example = "2026-12-01")
    @Past(message = "dateEntree doit etre dans le passe")
    @NotNull(message = "dateEntree ne peut pas être null")
    private Date dateEntree;

    @Schema(description = "numeroLicence de DossierMedical", example = "exemple")
    @NotBlank(message = "numeroLicence ne peut pas être vide")
    private String numeroLicence;

    @Schema(description = "statut de DossierMedical", example = "exemple")
    @NotBlank(message = "statut ne peut pas être vide")
    private String statut;

    @Schema(description = "ID de Medecin", example = "1")
    private Long medecinId;

}
