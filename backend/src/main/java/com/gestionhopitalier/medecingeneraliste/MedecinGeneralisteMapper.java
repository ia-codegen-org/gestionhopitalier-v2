package com.gestionhopitalier.medecingeneraliste;

import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import com.gestionhopitalier.exception.ResourceNotFoundException;
import com.gestionhopitalier.security.Role;

@Component
@RequiredArgsConstructor
public class MedecinGeneralisteMapper {



public MedecinGeneralisteResponseDTO toResponseDTO(MedecinGeneraliste entity) {
    if (entity == null) return null;
    return MedecinGeneralisteResponseDTO.builder()
            .id(entity.getId())
            .username(entity.getUsername())
            .email(entity.getEmail())
            .role(entity.getRole().name())
            .enabled(entity.isEnabled())
                .nom(entity.getNom())
                .prenom(entity.getPrenom())
                .status(entity.getStatus())
                .specialite(entity.getSpecialite())
                .secteur(entity.getSecteur())
                .nbPatientsMax(entity.getNbPatientsMax())
                .build();
}


public MedecinGeneraliste toEntity(MedecinGeneralisteCreateDTO dto) {
    if (dto == null) return null;
    return MedecinGeneraliste.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                .role(Role.MEDECIN)
                .mustChangePassword(true)
                .nom(dto.getNom())
                .prenom(dto.getPrenom())
                .status(dto.getStatus())
                .specialite(dto.getSpecialite())
                .secteur(dto.getSecteur())
                .nbPatientsMax(dto.getNbPatientsMax())
                    .build();
}


public void updateEntity(MedecinGeneraliste entity, MedecinGeneralisteUpdateDTO dto) {
    if (dto == null) return;
        if (dto.getUsername() != null) entity.setUsername(dto.getUsername());
        if (dto.getEmail()    != null) entity.setEmail(dto.getEmail());
        entity.setNom(dto.getNom());
        entity.setPrenom(dto.getPrenom());
        entity.setStatus(dto.getStatus());
        entity.setSpecialite(dto.getSpecialite());
        entity.setSecteur(dto.getSecteur());
        entity.setNbPatientsMax(dto.getNbPatientsMax());
    }

}
