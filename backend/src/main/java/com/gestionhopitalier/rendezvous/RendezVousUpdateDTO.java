package com.gestionhopitalier.rendezvous;

import lombok.*;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.Date;

@Schema(description = "DTO de mise à jour pour RendezVous")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = false)
public class RendezVousUpdateDTO {

    @Schema(description = "date de RendezVous", example = "2026-12-01")
    @Future(message = "date doit etre dans le futur")
    @NotNull(message = "date ne peut pas être null")
    private Date date;

    @Schema(description = "heure de RendezVous", example = "exemple")
    @NotBlank(message = "heure ne peut pas être vide")
    private String heure;

    // Référence vers Medecin
    private Long medecinId;

    // Référence vers Patient
    private Long patientId;

}
