package com.gestionhopitalier.dossiermedical;

import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import com.gestionhopitalier.exception.ResourceNotFoundException;
import com.gestionhopitalier.medecin.Medecin;
import com.gestionhopitalier.medecin.MedecinRepository;

@Component
@RequiredArgsConstructor
public class DossierMedicalMapper {

    private final MedecinRepository medecinRepository;


public DossierMedicalResponseDTO toResponseDTO(DossierMedical entity) {
    if (entity == null) return null;
    return DossierMedicalResponseDTO.builder()
            .id(entity.getId())
                .createdBy(entity.getCreatedBy())
                .dateEntree(entity.getDateEntree())
                .numeroLicence(entity.getNumeroLicence())
                .statut(entity.getStatut())
                .medecinId(entity.getMedecin() != null ? entity.getMedecin().getId() : null)
                .build();
}


public DossierMedical toEntity(DossierMedicalCreateDTO dto) {
    if (dto == null) return null;
    return DossierMedical.builder()
                .dateEntree(dto.getDateEntree())
                .numeroLicence(dto.getNumeroLicence())
                .statut(dto.getStatut())
        .medecin(dto.getMedecinId() != null
                ? medecinRepository.findById(dto.getMedecinId())
                        .orElseThrow(() -> new ResourceNotFoundException(
                                "Medecin not found with id: " + dto.getMedecinId()))
                : null)
                .build();
}


public void updateEntity(DossierMedical entity, DossierMedicalUpdateDTO dto) {
    if (dto == null) return;
        entity.setDateEntree(dto.getDateEntree());
        entity.setNumeroLicence(dto.getNumeroLicence());
        entity.setStatut(dto.getStatut());
if (dto.getMedecinId() != null) {
    entity.setMedecin(medecinRepository.findById(dto.getMedecinId())
            .orElseThrow(() -> new ResourceNotFoundException(
                    "Medecin not found with id: " + dto.getMedecinId())));
}
    }

}
