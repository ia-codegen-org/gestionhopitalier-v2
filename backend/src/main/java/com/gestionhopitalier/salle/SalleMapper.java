package com.gestionhopitalier.salle;

import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import com.gestionhopitalier.exception.ResourceNotFoundException;
import com.gestionhopitalier.servicehospitalier.ServiceHospitalier;
import com.gestionhopitalier.servicehospitalier.ServiceHospitalierRepository;

@Component
@RequiredArgsConstructor
public class SalleMapper {

    private final ServiceHospitalierRepository serviceHospitalierRepository;


public SalleResponseDTO toResponseDTO(Salle entity) {
    if (entity == null) return null;
    return SalleResponseDTO.builder()
            .id(entity.getId())
                .createdBy(entity.getCreatedBy())
                .nom(entity.getNom())
                .capaciteMax(entity.getCapaciteMax())
                .serviceHospitalierId(entity.getServiceHospitalier() != null ? entity.getServiceHospitalier().getId() : null)
                .medecinsUsernames(entity.getMedecins() != null
                        ? entity.getMedecins().stream()
                                .map(u -> u.getUsername())
                                .collect(java.util.stream.Collectors.toList())
                        : java.util.List.of())
                .build();
}


public Salle toEntity(SalleCreateDTO dto) {
    if (dto == null) return null;
    return Salle.builder()
                .nom(dto.getNom())
                .capaciteMax(dto.getCapaciteMax())
        .serviceHospitalier(dto.getServiceHospitalierId() != null
                ? serviceHospitalierRepository.findById(dto.getServiceHospitalierId())
                        .orElseThrow(() -> new ResourceNotFoundException(
                                "ServiceHospitalier not found with id: " + dto.getServiceHospitalierId()))
                : null)
                .build();
}


public void updateEntity(Salle entity, SalleUpdateDTO dto) {
    if (dto == null) return;
        entity.setNom(dto.getNom());
        entity.setCapaciteMax(dto.getCapaciteMax());
if (dto.getServiceHospitalierId() != null) {
    entity.setServiceHospitalier(serviceHospitalierRepository.findById(dto.getServiceHospitalierId())
            .orElseThrow(() -> new ResourceNotFoundException(
                    "ServiceHospitalier not found with id: " + dto.getServiceHospitalierId())));
}
    }

}
