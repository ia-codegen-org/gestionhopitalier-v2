package com.gestionhopitalier.rendezvous;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import java.util.List;
import com.gestionhopitalier.exception.ResourceNotFoundException;
import com.gestionhopitalier.security.SecurityUtils;
import com.gestionhopitalier.medecin.Medecin;
import com.gestionhopitalier.medecin.MedecinRepository;
import com.gestionhopitalier.patient.Patient;
import com.gestionhopitalier.patient.PatientRepository;

@Service
@Transactional
@RequiredArgsConstructor
public class RendezVousService {

    private static final String RENDEZVOUS_NOT_FOUND = "RendezVous not found with id: ";

    private final RendezVousRepository repository;
    private final RendezVousMapper     mapper;
    private final SecurityUtils securityUtils;
    private final MedecinRepository medecinRepository;
    private final PatientRepository patientRepository;

    private java.util.stream.Stream<RendezVous> accessibleStream() {
        if (securityUtils.isAdmin()) return repository.findAll().stream();
        final String currentUser = securityUtils.getConnectedUsername();
        if (currentUser == null) return java.util.stream.Stream.empty();
        return repository.findAll().stream()
                .filter(e ->
                    currentUser.equals(e.getCreatedBy())
                    || (e.getMedecin() != null && currentUser.equals(e.getMedecin().getUsername()))
                    || (e.getPatient() != null && currentUser.equals(e.getPatient().getUsername()))
                );
    }

    private void checkOwnership(RendezVous entity, String message) {
        if (securityUtils.isAdmin()) return;
        final String currentUser = securityUtils.getConnectedUsername();
        if (currentUser == null) return;
        if (!(entity.getCreatedBy() != null
                    && currentUser.equals(entity.getCreatedBy())
                    || (entity.getMedecin() != null && currentUser.equals(entity.getMedecin().getUsername()))
                    || (entity.getPatient() != null && currentUser.equals(entity.getPatient().getUsername())))) {
            throw new org.springframework.security.access.AccessDeniedException(message);
        }
    }

    @Transactional(readOnly = true)
    public List<RendezVousResponseDTO> findAll() {
        return accessibleStream()
                .map(mapper::toResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public long count() {
        return accessibleStream().count();
    }

    @Transactional(readOnly = true)
    public RendezVousResponseDTO findById(Long id) {
        RendezVous entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        RENDEZVOUS_NOT_FOUND + id));
        checkOwnership(entity, "Accès refusé");
        RendezVousResponseDTO dto = mapper.toResponseDTO(entity);
        return dto;
    }

    public RendezVousResponseDTO create(RendezVousCreateDTO dto) {
        RendezVous entity = mapper.toEntity(dto);
        if (!securityUtils.isAdmin()) {
            entity.setCreatedBy(securityUtils.getConnectedUsername());
        }
        return mapper.toResponseDTO(repository.save(entity));
    }

    public RendezVousResponseDTO update(Long id, RendezVousUpdateDTO dto) {
        RendezVous entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        RENDEZVOUS_NOT_FOUND + id));
        checkOwnership(entity, "Vous ne pouvez modifier que vos propres données");
        mapper.updateEntity(entity, dto);
        return mapper.toResponseDTO(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        RendezVous entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        RENDEZVOUS_NOT_FOUND + id));
        checkOwnership(entity, "Vous ne pouvez supprimer que vos propres données");
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<RendezVousResponseDTO> findByMedecinId(Long medecinId) {
        return repository.findByMedecinId(medecinId)
                .stream()
                .map(mapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<RendezVousResponseDTO> findByPatientId(Long patientId) {
        return repository.findByPatientId(patientId)
                .stream()
                .map(mapper::toResponseDTO)
                .toList();
    }
}
