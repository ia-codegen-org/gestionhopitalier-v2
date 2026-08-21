package com.gestionhopitalier.servicehospitalier;

import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import com.gestionhopitalier.exception.ResourceNotFoundException;

@Component
@RequiredArgsConstructor
public class ServiceHospitalierMapper {



public ServiceHospitalierResponseDTO toResponseDTO(ServiceHospitalier entity) {
    if (entity == null) return null;
    return ServiceHospitalierResponseDTO.builder()
            .id(entity.getId())
                .createdBy(entity.getCreatedBy())
                .nom(entity.getNom())
                .description(entity.getDescription())
                .build();
}


public ServiceHospitalier toEntity(ServiceHospitalierCreateDTO dto) {
    if (dto == null) return null;
    return ServiceHospitalier.builder()
                .nom(dto.getNom())
                .description(dto.getDescription())
                .build();
}


public void updateEntity(ServiceHospitalier entity, ServiceHospitalierUpdateDTO dto) {
    if (dto == null) return;
        entity.setNom(dto.getNom());
        entity.setDescription(dto.getDescription());
    }

}
