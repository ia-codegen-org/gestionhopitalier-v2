package com.gestionhopitalier.rendezvous;

import lombok.*;
import java.util.List;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.Date;

@Schema(description = "DTO de réponse pour RendezVous")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RendezVousResponseDTO {

    @Schema(description = "Identifiant unique", example = "1")
    private Long id;

    @Schema(description = "Créé par", example = "formateur1")
    private String createdBy;

    @Schema(description = "date de RendezVous", example = "2026-12-01")
    @Future(message = "date doit etre dans le futur")
    @NotNull(message = "date ne peut pas être null")
    private Date date;

    @Schema(description = "heure de RendezVous", example = "exemple")
    @NotBlank(message = "heure ne peut pas être vide")
    private String heure;

    @Schema(description = "ID de Medecin", example = "1")
    private Long medecinId;

    @Schema(description = "ID de Patient", example = "1")
    private Long patientId;

}
