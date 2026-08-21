package com.gestionhopitalier.rendezvous;

import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import com.gestionhopitalier.exception.ResourceNotFoundException;
import com.gestionhopitalier.medecin.Medecin;
import com.gestionhopitalier.medecin.MedecinRepository;
import com.gestionhopitalier.patient.Patient;
import com.gestionhopitalier.patient.PatientRepository;

@Component
@RequiredArgsConstructor
public class RendezVousMapper {

    private final MedecinRepository medecinRepository;
    private final PatientRepository patientRepository;


public RendezVousResponseDTO toResponseDTO(RendezVous entity) {
    if (entity == null) return null;
    return RendezVousResponseDTO.builder()
            .id(entity.getId())
                .createdBy(entity.getCreatedBy())
                .date(entity.getDate())
                .heure(entity.getHeure())
                .medecinId(entity.getMedecin() != null ? entity.getMedecin().getId() : null)
                .patientId(entity.getPatient() != null ? entity.getPatient().getId() : null)
                .build();
}


public RendezVous toEntity(RendezVousCreateDTO dto) {
    if (dto == null) return null;
    return RendezVous.builder()
                .date(dto.getDate())
                .heure(dto.getHeure())
        .medecin(dto.getMedecinId() != null
                ? medecinRepository.findById(dto.getMedecinId())
                        .orElseThrow(() -> new ResourceNotFoundException(
                                "Medecin not found with id: " + dto.getMedecinId()))
                : null)
        .patient(dto.getPatientId() != null
                ? patientRepository.findById(dto.getPatientId())
                        .orElseThrow(() -> new ResourceNotFoundException(
                                "Patient not found with id: " + dto.getPatientId()))
                : null)
                .build();
}


public void updateEntity(RendezVous entity, RendezVousUpdateDTO dto) {
    if (dto == null) return;
        entity.setDate(dto.getDate());
        entity.setHeure(dto.getHeure());
if (dto.getMedecinId() != null) {
    entity.setMedecin(medecinRepository.findById(dto.getMedecinId())
            .orElseThrow(() -> new ResourceNotFoundException(
                    "Medecin not found with id: " + dto.getMedecinId())));
}
if (dto.getPatientId() != null) {
    entity.setPatient(patientRepository.findById(dto.getPatientId())
            .orElseThrow(() -> new ResourceNotFoundException(
                    "Patient not found with id: " + dto.getPatientId())));
}
    }

}
