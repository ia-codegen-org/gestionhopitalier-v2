package com.gestionhopitalier.patient;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import java.util.List;
import com.gestionhopitalier.exception.ResourceNotFoundException;
import com.gestionhopitalier.security.SecurityUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.gestionhopitalier.security.EmailService;
import com.gestionhopitalier.rendezvous.RendezVous;
import com.gestionhopitalier.rendezvous.RendezVousRepository;
import com.gestionhopitalier.rendezvous.RendezVousResponseDTO;
import com.gestionhopitalier.rendezvous.RendezVousMapper;

@Service
@Transactional
@RequiredArgsConstructor
public class PatientService {

    private static final String PATIENT_NOT_FOUND = "Patient not found with id: ";

    private static final java.security.SecureRandom RANDOM = new java.security.SecureRandom();

    private final PatientRepository repository;
    private final PatientMapper     mapper;
    private final SecurityUtils securityUtils;
    private final PasswordEncoder passwordEncoder;
    private final EmailService    emailService;
    private final RendezVousRepository rendezVousRepository;
    private final RendezVousMapper rendezVousMapper;

    @Transactional(readOnly = true)
    public List<PatientResponseDTO> findAll() {
        if (securityUtils.isAdmin()) {
            return repository.findAll().stream()
                    .map(mapper::toResponseDTO).toList();
        }

        String connectedRole = securityUtils.getConnectedRole();

        if ("PATIENT".equals(connectedRole)) {
            Long userId = securityUtils.getConnectedUserId();
            return repository.findById(userId)
                    .map(mapper::toResponseDTO)
                    .map(List::of)
                    .orElse(List.of());
        }

        return repository.findAll().stream()
                .map(mapper::toResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public long count() {
        return repository.count();
    }

    @Transactional(readOnly = true)
    public PatientResponseDTO findById(Long id) {
        Patient entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        PATIENT_NOT_FOUND + id));
        if (!securityUtils.isAdmin()) {
            String connectedRole = securityUtils.getConnectedRole();
            final String currentUser = securityUtils.getConnectedUsername();
            boolean hasAccess;
            if ("MEDECIN".equals(connectedRole)) {
                hasAccess = true;
            }
            else if ("PATIENT".equals(connectedRole)) {
                hasAccess = id.equals(securityUtils.getConnectedUserId());
            }
            else {
                hasAccess = true;
            }
            if (!hasAccess) {
                throw new org.springframework.security.access.AccessDeniedException(
                        "Accès refusé");
            }
        }
        PatientResponseDTO dto = mapper.toResponseDTO(entity);
        return dto;
    }

    public PatientResponseDTO create(PatientCreateDTO dto) {
        Patient entity = mapper.toEntity(dto);

        // ✅ Générer un mot de passe aléatoire sécurisé
        String generatedPassword = generateSecurePassword();
        entity.setPassword(passwordEncoder.encode(generatedPassword));
        entity.setMustChangePassword(true);
        entity.setEnabled(true);

        Patient saved = repository.save(entity);

        // ✅ Envoyer les identifiants par email
        emailService.sendCredentialsEmail(
                saved.getEmail(),
                saved.getUsername(),
                generatedPassword,
                "Patient"
        );

        return mapper.toResponseDTO(saved);
    }

    private String generateSecurePassword() {
        String chars = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnpqrstuvwxyz23456789!@#$";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 12; i++) {
            sb.append(chars.charAt(RANDOM.nextInt(chars.length())));
        }
        return sb.toString();
    }

    public PatientResponseDTO update(Long id, PatientUpdateDTO dto) {
        Patient entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        PATIENT_NOT_FOUND + id));
        if (!securityUtils.isAdmin()) {
            String connectedRole = securityUtils.getConnectedRole();
            final String currentUser = securityUtils.getConnectedUsername();
            boolean hasAccess;
            if ("MEDECIN".equals(connectedRole)) {
                hasAccess = true;
            }
            else if ("PATIENT".equals(connectedRole)) {
                hasAccess = id.equals(securityUtils.getConnectedUserId());
            }
            else {
                hasAccess = true;
            }
            if (!hasAccess) {
                throw new org.springframework.security.access.AccessDeniedException(
                        "Vous ne pouvez modifier que vos propres données");
            }
        }
        mapper.updateEntity(entity, dto);
        return mapper.toResponseDTO(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        Patient entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        PATIENT_NOT_FOUND + id));
        if (!securityUtils.isAdmin()) {
            String connectedRole = securityUtils.getConnectedRole();
            final String currentUser = securityUtils.getConnectedUsername();
            boolean hasAccess;
            if ("MEDECIN".equals(connectedRole)) {
                hasAccess = true;
            }
            else if ("PATIENT".equals(connectedRole)) {
                hasAccess = id.equals(securityUtils.getConnectedUserId());
            }
            else {
                hasAccess = true;
            }
            if (!hasAccess) {
                throw new org.springframework.security.access.AccessDeniedException(
                        "Vous ne pouvez supprimer que vos propres données");
            }
        }
        if (entity.getRendezVous() != null && !entity.getRendezVous().isEmpty()) {
            rendezVousRepository
                    .deleteAll(entity.getRendezVous());
        }
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<RendezVousResponseDTO> findRendezVousByPatientId(Long id) {
        Patient entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        PATIENT_NOT_FOUND + id));
        return entity.getRendezVous()
                .stream()
                .map(rendezVousMapper::toResponseDTO)
                .toList();
    }
}
