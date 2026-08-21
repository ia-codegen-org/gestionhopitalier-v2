package com.gestionhopitalier.patient;

import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import com.gestionhopitalier.exception.ResourceNotFoundException;
import com.gestionhopitalier.security.Role;

@Component
@RequiredArgsConstructor
public class PatientMapper {



public PatientResponseDTO toResponseDTO(Patient entity) {
    if (entity == null) return null;
    return PatientResponseDTO.builder()
            .id(entity.getId())
            .username(entity.getUsername())
            .email(entity.getEmail())
            .role(entity.getRole().name())
            .enabled(entity.isEnabled())
                .nom(entity.getNom())
                .prenom(entity.getPrenom())
                .dateNaissance(entity.getDateNaissance())
                .build();
}


public Patient toEntity(PatientCreateDTO dto) {
    if (dto == null) return null;
    return Patient.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                .role(Role.PATIENT)
                .mustChangePassword(true)
                .nom(dto.getNom())
                .prenom(dto.getPrenom())
                .dateNaissance(dto.getDateNaissance())
                    .build();
}


public void updateEntity(Patient entity, PatientUpdateDTO dto) {
    if (dto == null) return;
        if (dto.getUsername() != null) entity.setUsername(dto.getUsername());
        if (dto.getEmail()    != null) entity.setEmail(dto.getEmail());
        entity.setNom(dto.getNom());
        entity.setPrenom(dto.getPrenom());
        entity.setDateNaissance(dto.getDateNaissance());
    }

}
