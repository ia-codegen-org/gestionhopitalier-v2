package com.gestionhopitalier.servicehospitalier;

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
import com.gestionhopitalier.salle.Salle;
import com.gestionhopitalier.salle.SalleRepository;
import com.gestionhopitalier.salle.SalleResponseDTO;
import com.gestionhopitalier.salle.SalleMapper;

@Service
@Transactional
@RequiredArgsConstructor
public class ServiceHospitalierService {

    private static final String SERVICEHOSPITALIER_NOT_FOUND = "ServiceHospitalier not found with id: ";

    private final ServiceHospitalierRepository repository;
    private final ServiceHospitalierMapper     mapper;
    private final SecurityUtils securityUtils;
    private final MedecinRepository medecinRepository;
    private final MedecinMapper medecinMapper;
    private final SalleRepository salleRepository;
    private final SalleMapper salleMapper;

    private java.util.stream.Stream<ServiceHospitalier> accessibleStream() {
        if (securityUtils.isAdmin()) return repository.findAll().stream();
        final String currentUser = securityUtils.getConnectedUsername();
        if (currentUser == null) return java.util.stream.Stream.empty();
        return repository.findAll().stream()
                .filter(e ->
                    e.getCreatedBy() == null
                    || currentUser.equals(e.getCreatedBy())
                );
    }

    private void checkOwnership(ServiceHospitalier entity, String message) {
        if (securityUtils.isAdmin()) return;
        final String currentUser = securityUtils.getConnectedUsername();
        if (currentUser == null) return;
        if (!(entity.getCreatedBy() == null
                    || currentUser.equals(entity.getCreatedBy()))) {
            throw new org.springframework.security.access.AccessDeniedException(message);
        }
    }

    @Transactional(readOnly = true)
    public List<ServiceHospitalierResponseDTO> findAll() {
        return accessibleStream()
                .map(mapper::toResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public long count() {
        return accessibleStream().count();
    }

    @Transactional(readOnly = true)
    public ServiceHospitalierResponseDTO findById(Long id) {
        ServiceHospitalier entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        SERVICEHOSPITALIER_NOT_FOUND + id));
        checkOwnership(entity, "Accès refusé");
        ServiceHospitalierResponseDTO dto = mapper.toResponseDTO(entity);
        return dto;
    }

    public ServiceHospitalierResponseDTO create(ServiceHospitalierCreateDTO dto) {
        ServiceHospitalier entity = mapper.toEntity(dto);
        if (repository.existsByNom(dto.getNom())) {
            throw new DuplicateResourceException("nom déjà utilisé");
        }
        if (!securityUtils.isAdmin()) {
            entity.setCreatedBy(securityUtils.getConnectedUsername());
        }
        return mapper.toResponseDTO(repository.save(entity));
    }

    public ServiceHospitalierResponseDTO update(Long id, ServiceHospitalierUpdateDTO dto) {
        ServiceHospitalier entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        SERVICEHOSPITALIER_NOT_FOUND + id));
        checkOwnership(entity, "Vous ne pouvez modifier que vos propres données");
        if (repository.existsByNomAndIdNot(dto.getNom(), id)) {
            throw new DuplicateResourceException("nom déjà utilisé");
        }
        mapper.updateEntity(entity, dto);
        return mapper.toResponseDTO(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        ServiceHospitalier entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        SERVICEHOSPITALIER_NOT_FOUND + id));
        checkOwnership(entity, "Vous ne pouvez supprimer que vos propres données");
        if (entity.getMedecins() != null && !entity.getMedecins().isEmpty()) {
            medecinRepository
                    .deleteAll(entity.getMedecins());
        }
        if (entity.getSalles() != null && !entity.getSalles().isEmpty()) {
            salleRepository
                    .deleteAll(entity.getSalles());
        }
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<MedecinResponseDTO> findMedecinsByServiceHospitalierId(Long id) {
        ServiceHospitalier entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        SERVICEHOSPITALIER_NOT_FOUND + id));
        return entity.getMedecins()
                .stream()
                .map(medecinMapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<SalleResponseDTO> findSallesByServiceHospitalierId(Long id) {
        ServiceHospitalier entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        SERVICEHOSPITALIER_NOT_FOUND + id));
        return entity.getSalles()
                .stream()
                .map(salleMapper::toResponseDTO)
                .toList();
    }
}
