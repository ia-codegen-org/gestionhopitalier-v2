package com.gestionhopitalier.medecinspecialiste;

import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import com.gestionhopitalier.exception.ResourceNotFoundException;
import com.gestionhopitalier.security.Role;

@Component
@RequiredArgsConstructor
public class MedecinSpecialisteMapper {



public MedecinSpecialisteResponseDTO toResponseDTO(MedecinSpecialiste entity) {
    if (entity == null) return null;
    return MedecinSpecialisteResponseDTO.builder()
            .id(entity.getId())
            .username(entity.getUsername())
            .email(entity.getEmail())
            .role(entity.getRole().name())
            .enabled(entity.isEnabled())
                .nom(entity.getNom())
                .prenom(entity.getPrenom())
                .status(entity.getStatus())
                .specialite(entity.getSpecialite())
                .sousSpecialite(entity.getSousSpecialite())
                .tarifConsultation(entity.getTarifConsultation())
                .build();
}


public MedecinSpecialiste toEntity(MedecinSpecialisteCreateDTO dto) {
    if (dto == null) return null;
    return MedecinSpecialiste.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                .role(Role.MEDECIN)
                .mustChangePassword(true)
                .nom(dto.getNom())
                .prenom(dto.getPrenom())
                .status(dto.getStatus())
                .specialite(dto.getSpecialite())
                .sousSpecialite(dto.getSousSpecialite())
                .tarifConsultation(dto.getTarifConsultation())
                    .build();
}


public void updateEntity(MedecinSpecialiste entity, MedecinSpecialisteUpdateDTO dto) {
    if (dto == null) return;
        if (dto.getUsername() != null) entity.setUsername(dto.getUsername());
        if (dto.getEmail()    != null) entity.setEmail(dto.getEmail());
        entity.setNom(dto.getNom());
        entity.setPrenom(dto.getPrenom());
        entity.setStatus(dto.getStatus());
        entity.setSpecialite(dto.getSpecialite());
        entity.setSousSpecialite(dto.getSousSpecialite());
        entity.setTarifConsultation(dto.getTarifConsultation());
    }

}
