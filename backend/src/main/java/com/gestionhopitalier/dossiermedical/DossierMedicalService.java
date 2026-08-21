package com.gestionhopitalier.dossiermedical;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import java.util.List;
import com.gestionhopitalier.exception.ResourceNotFoundException;
import com.gestionhopitalier.exception.DuplicateResourceException;
import com.gestionhopitalier.security.SecurityUtils;
import com.gestionhopitalier.medecin.Medecin;
import com.gestionhopitalier.medecin.MedecinRepository;
import com.gestionhopitalier.medecin.MedecinResponseDTO;
import com.gestionhopitalier.medecin.MedecinMapper;

@Service
@Transactional
@RequiredArgsConstructor
public class DossierMedicalService {

    private static final String DOSSIERMEDICAL_NOT_FOUND = "DossierMedical not found with id: ";

    private final DossierMedicalRepository repository;
    private final DossierMedicalMapper     mapper;
    private final SecurityUtils securityUtils;
    private final MedecinRepository medecinRepository;
    private final MedecinMapper medecinMapper;

    private java.util.stream.Stream<DossierMedical> accessibleStream() {
        if (securityUtils.isAdmin()) return repository.findAll().stream();
        final String currentUser = securityUtils.getConnectedUsername();
        if (currentUser == null) return java.util.stream.Stream.empty();
        return repository.findAll().stream()
                .filter(e ->
                    currentUser.equals(e.getCreatedBy())
                    || (e.getMedecin() != null && currentUser.equals(e.getMedecin().getUsername()))
                );
    }

    private void checkOwnership(DossierMedical entity, String message) {
        if (securityUtils.isAdmin()) return;
        final String currentUser = securityUtils.getConnectedUsername();
        if (currentUser == null) return;
        if (!(entity.getCreatedBy() != null
                    && currentUser.equals(entity.getCreatedBy())
                    || (entity.getMedecin() != null && currentUser.equals(entity.getMedecin().getUsername())))) {
            throw new org.springframework.security.access.AccessDeniedException(message);
        }
    }

    @Transactional(readOnly = true)
    public List<DossierMedicalResponseDTO> findAll() {
        return accessibleStream()
                .map(mapper::toResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public long count() {
        return accessibleStream().count();
    }

    @Transactional(readOnly = true)
    public DossierMedicalResponseDTO findById(Long id) {
        DossierMedical entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        DOSSIERMEDICAL_NOT_FOUND + id));
        checkOwnership(entity, "Accès refusé");
        DossierMedicalResponseDTO dto = mapper.toResponseDTO(entity);
        return dto;
    }

    public DossierMedicalResponseDTO create(DossierMedicalCreateDTO dto) {
        DossierMedical entity = mapper.toEntity(dto);
        if (repository.existsByNumeroLicence(dto.getNumeroLicence())) {
            throw new DuplicateResourceException("numeroLicence déjà utilisé");
        }
        if (!securityUtils.isAdmin()) {
            entity.setCreatedBy(securityUtils.getConnectedUsername());
        }
        return mapper.toResponseDTO(repository.save(entity));
    }

    public DossierMedicalResponseDTO update(Long id, DossierMedicalUpdateDTO dto) {
        DossierMedical entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        DOSSIERMEDICAL_NOT_FOUND + id));
        checkOwnership(entity, "Vous ne pouvez modifier que vos propres données");
        if (repository.existsByNumeroLicenceAndIdNot(dto.getNumeroLicence(), id)) {
            throw new DuplicateResourceException("numeroLicence déjà utilisé");
        }
        mapper.updateEntity(entity, dto);
        return mapper.toResponseDTO(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        DossierMedical entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        DOSSIERMEDICAL_NOT_FOUND + id));
        checkOwnership(entity, "Vous ne pouvez supprimer que vos propres données");
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public MedecinResponseDTO findMedecinByDossierMedicalId(Long id) {
        DossierMedical entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        DOSSIERMEDICAL_NOT_FOUND + id));
        if (entity.getMedecin() == null) {
            throw new ResourceNotFoundException(
                    "Medecin not found for dossierMedical: " + id);
        }
        return medecinMapper.toResponseDTO(entity.getMedecin());
    }
}
