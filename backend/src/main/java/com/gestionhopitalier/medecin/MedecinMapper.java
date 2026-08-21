package com.gestionhopitalier.medecin;

import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import com.gestionhopitalier.exception.ResourceNotFoundException;
import com.gestionhopitalier.security.Role;
import com.gestionhopitalier.servicehospitalier.ServiceHospitalier;
import com.gestionhopitalier.servicehospitalier.ServiceHospitalierRepository;

@Component
@RequiredArgsConstructor
public class MedecinMapper {

    private final ServiceHospitalierRepository serviceHospitalierRepository;


public MedecinResponseDTO toResponseDTO(Medecin entity) {
    if (entity == null) return null;
    return MedecinResponseDTO.builder()
            .id(entity.getId())
            .username(entity.getUsername())
            .email(entity.getEmail())
            .role(entity.getRole().name())
            .enabled(entity.isEnabled())
                .nom(entity.getNom())
                .prenom(entity.getPrenom())
                .status(entity.getStatus())
                .specialite(entity.getSpecialite())
                .nbRendezVous(entity.getNbRendezVous())
                .serviceHospitalierId(entity.getServiceHospitalier() != null ? entity.getServiceHospitalier().getId() : null)
                .build();
}


public Medecin toEntity(MedecinCreateDTO dto) {
    if (dto == null) return null;
    return Medecin.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                .role(Role.MEDECIN)
                .mustChangePassword(true)
                .nom(dto.getNom())
                .prenom(dto.getPrenom())
                .status(dto.getStatus())
                .specialite(dto.getSpecialite())
        .serviceHospitalier(dto.getServiceHospitalierId() != null
                ? serviceHospitalierRepository.findById(dto.getServiceHospitalierId())
                        .orElseThrow(() -> new ResourceNotFoundException(
                                "ServiceHospitalier not found with id: " + dto.getServiceHospitalierId()))
                : null)
                    .build();
}


public void updateEntity(Medecin entity, MedecinUpdateDTO dto) {
    if (dto == null) return;
        if (dto.getUsername() != null) entity.setUsername(dto.getUsername());
        if (dto.getEmail()    != null) entity.setEmail(dto.getEmail());
        entity.setNom(dto.getNom());
        entity.setPrenom(dto.getPrenom());
        entity.setStatus(dto.getStatus());
        entity.setSpecialite(dto.getSpecialite());
if (dto.getServiceHospitalierId() != null) {
    entity.setServiceHospitalier(serviceHospitalierRepository.findById(dto.getServiceHospitalierId())
            .orElseThrow(() -> new ResourceNotFoundException(
                    "ServiceHospitalier not found with id: " + dto.getServiceHospitalierId())));
}
    }

}
