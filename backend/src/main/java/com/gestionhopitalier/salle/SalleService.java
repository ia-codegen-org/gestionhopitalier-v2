package com.gestionhopitalier.salle;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import java.util.List;
import com.gestionhopitalier.exception.ResourceNotFoundException;
import com.gestionhopitalier.exception.DuplicateResourceException;
import com.gestionhopitalier.security.SecurityUtils;
import com.gestionhopitalier.servicehospitalier.ServiceHospitalier;
import com.gestionhopitalier.servicehospitalier.ServiceHospitalierRepository;
import com.gestionhopitalier.medecin.Medecin;
import com.gestionhopitalier.medecin.MedecinRepository;
import com.gestionhopitalier.medecin.MedecinResponseDTO;
import com.gestionhopitalier.medecin.MedecinMapper;

@Service
@Transactional
@RequiredArgsConstructor
public class SalleService {

    private static final String SALLE_NOT_FOUND = "Salle not found with id: ";

    private final SalleRepository repository;
    private final SalleMapper     mapper;
    private final SecurityUtils securityUtils;
    private final ServiceHospitalierRepository serviceHospitalierRepository;
    private final MedecinRepository medecinRepository;
    private final MedecinMapper medecinMapper;

    private java.util.stream.Stream<Salle> accessibleStream() {
        if (securityUtils.isAdmin()) return repository.findAll().stream();
        final String currentUser = securityUtils.getConnectedUsername();
        if (currentUser == null) return java.util.stream.Stream.empty();
        return repository.findAll().stream()
                .filter(e ->
                    currentUser.equals(e.getCreatedBy())
                    || (e.getMedecins() != null && e.getMedecins().stream().anyMatch(a -> currentUser.equals(a.getUsername())))
                );
    }

    private void checkOwnership(Salle entity, String message) {
        if (securityUtils.isAdmin()) return;
        final String currentUser = securityUtils.getConnectedUsername();
        if (currentUser == null) return;
        if (!(entity.getCreatedBy() != null
                    && currentUser.equals(entity.getCreatedBy())
                    || (entity.getMedecins() != null && entity.getMedecins().stream().anyMatch(a -> currentUser.equals(a.getUsername()))))) {
            throw new org.springframework.security.access.AccessDeniedException(message);
        }
    }

    @Transactional(readOnly = true)
    public List<SalleResponseDTO> findAll() {
        return accessibleStream()
                .map(mapper::toResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public long count() {
        return accessibleStream().count();
    }

    @Transactional(readOnly = true)
    public SalleResponseDTO findById(Long id) {
        Salle entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        SALLE_NOT_FOUND + id));
        checkOwnership(entity, "Accès refusé");
        SalleResponseDTO dto = mapper.toResponseDTO(entity);
        return dto;
    }

    public SalleResponseDTO create(SalleCreateDTO dto) {
        Salle entity = mapper.toEntity(dto);
        if (repository.existsByNom(dto.getNom())) {
            throw new DuplicateResourceException("nom déjà utilisé");
        }
        if (!securityUtils.isAdmin()) {
            entity.setCreatedBy(securityUtils.getConnectedUsername());
        }
        return mapper.toResponseDTO(repository.save(entity));
    }

    public SalleResponseDTO update(Long id, SalleUpdateDTO dto) {
        Salle entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        SALLE_NOT_FOUND + id));
        checkOwnership(entity, "Vous ne pouvez modifier que vos propres données");
        if (repository.existsByNomAndIdNot(dto.getNom(), id)) {
            throw new DuplicateResourceException("nom déjà utilisé");
        }
        mapper.updateEntity(entity, dto);
        return mapper.toResponseDTO(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        Salle entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        SALLE_NOT_FOUND + id));
        checkOwnership(entity, "Vous ne pouvez supprimer que vos propres données");
        medecinRepository.findAll().forEach(owner -> {
            if (owner.getSalles() != null) {
                owner.getSalles().removeIf(e -> e.getId().equals(id));
                medecinRepository.save(owner);
            }
        });
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<SalleResponseDTO> findByServiceHospitalierId(Long serviceHospitalierId) {
        return repository.findByServiceHospitalierId(serviceHospitalierId)
                .stream()
                .map(mapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<MedecinResponseDTO> findMedecinsBySalleId(Long id) {
        Salle entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        SALLE_NOT_FOUND + id));
        return entity.getMedecins()
                .stream()
                .map(medecinMapper::toResponseDTO)
                .toList();
    }
}
