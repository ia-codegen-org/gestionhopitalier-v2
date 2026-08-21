package com.gestionhopitalier.servicehospitalier;

import lombok.*;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO de mise à jour pour ServiceHospitalier")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = false)
public class ServiceHospitalierUpdateDTO {

    @Schema(description = "nom de ServiceHospitalier", example = "exemple")
    @NotBlank(message = "nom ne peut pas être vide")
    private String nom;

    @Schema(description = "description de ServiceHospitalier", example = "exemple")
    private String description;

}
