package com.gestionhopitalier.medecingeneraliste;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import java.util.List;
import com.gestionhopitalier.exception.ResourceNotFoundException;
import com.gestionhopitalier.security.SecurityUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.gestionhopitalier.security.EmailService;

@Service
@Transactional
@RequiredArgsConstructor
public class MedecinGeneralisteService {

    private static final String MEDECINGENERALISTE_NOT_FOUND = "MedecinGeneraliste not found with id: ";

    private static final java.security.SecureRandom RANDOM = new java.security.SecureRandom();

    private final MedecinGeneralisteRepository repository;
    private final MedecinGeneralisteMapper     mapper;
    private final SecurityUtils securityUtils;
    private final PasswordEncoder passwordEncoder;
    private final EmailService    emailService;

    @Transactional(readOnly = true)
    public List<MedecinGeneralisteResponseDTO> findAll() {
        if (securityUtils.isAdmin()) {
            return repository.findAll().stream()
                    .map(mapper::toResponseDTO).toList();
        }

        String connectedRole = securityUtils.getConnectedRole();

        return repository.findAll().stream()
                .map(mapper::toResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public long count() {
        return repository.count();
    }

    @Transactional(readOnly = true)
    public MedecinGeneralisteResponseDTO findById(Long id) {
        MedecinGeneraliste entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        MEDECINGENERALISTE_NOT_FOUND + id));
        if (!securityUtils.isAdmin()) {
            String connectedRole = securityUtils.getConnectedRole();
            final String currentUser = securityUtils.getConnectedUsername();
            boolean hasAccess;
            if ("MEDECIN".equals(connectedRole)) {
                hasAccess = true;
            }
            else {
                hasAccess = true;
            }
            if (!hasAccess) {
                throw new org.springframework.security.access.AccessDeniedException(
                        "Accès refusé");
            }
        }
        MedecinGeneralisteResponseDTO dto = mapper.toResponseDTO(entity);
        return dto;
    }

    public MedecinGeneralisteResponseDTO create(MedecinGeneralisteCreateDTO dto) {
        MedecinGeneraliste entity = mapper.toEntity(dto);

        // ✅ Générer un mot de passe aléatoire sécurisé
        String generatedPassword = generateSecurePassword();
        entity.setPassword(passwordEncoder.encode(generatedPassword));
        entity.setMustChangePassword(true);
        entity.setEnabled(true);

        MedecinGeneraliste saved = repository.save(entity);

        // ✅ Envoyer les identifiants par email
        emailService.sendCredentialsEmail(
                saved.getEmail(),
                saved.getUsername(),
                generatedPassword,
                "MedecinGeneraliste"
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

    public MedecinGeneralisteResponseDTO update(Long id, MedecinGeneralisteUpdateDTO dto) {
        MedecinGeneraliste entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        MEDECINGENERALISTE_NOT_FOUND + id));
        if (!securityUtils.isAdmin()) {
            String connectedRole = securityUtils.getConnectedRole();
            final String currentUser = securityUtils.getConnectedUsername();
            boolean hasAccess;
            if ("MEDECIN".equals(connectedRole)) {
                hasAccess = true;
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
        MedecinGeneraliste entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        MEDECINGENERALISTE_NOT_FOUND + id));
        if (!securityUtils.isAdmin()) {
            String connectedRole = securityUtils.getConnectedRole();
            final String currentUser = securityUtils.getConnectedUsername();
            boolean hasAccess;
            if ("MEDECIN".equals(connectedRole)) {
                hasAccess = true;
            }
            else {
                hasAccess = true;
            }
            if (!hasAccess) {
                throw new org.springframework.security.access.AccessDeniedException(
                        "Vous ne pouvez supprimer que vos propres données");
            }
        }
        repository.deleteById(id);
    }
}
