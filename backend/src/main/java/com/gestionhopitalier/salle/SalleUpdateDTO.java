package com.gestionhopitalier.salle;

import lombok.*;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO de mise à jour pour Salle")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = false)
public class SalleUpdateDTO {

    @Schema(description = "nom de Salle", example = "exemple")
    @NotBlank(message = "nom ne peut pas être vide")
    private String nom;

    @Schema(description = "capaciteMax de Salle", example = "1")
    @Min(value = 0, message = "capaciteMax doit etre positif")
    @NotNull(message = "capaciteMax ne peut pas être null")
    private Integer capaciteMax;

    // Référence vers ServiceHospitalier
    private Long serviceHospitalierId;

}
