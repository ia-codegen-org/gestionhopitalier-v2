package com.gestionhopitalier.medecin;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import java.util.List;
import com.gestionhopitalier.exception.ResourceNotFoundException;
import com.gestionhopitalier.security.SecurityUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.gestionhopitalier.security.EmailService;
import com.gestionhopitalier.servicehospitalier.ServiceHospitalier;
import com.gestionhopitalier.servicehospitalier.ServiceHospitalierRepository;
import com.gestionhopitalier.rendezvous.RendezVous;
import com.gestionhopitalier.rendezvous.RendezVousRepository;
import com.gestionhopitalier.rendezvous.RendezVousResponseDTO;
import com.gestionhopitalier.rendezvous.RendezVousMapper;
import com.gestionhopitalier.salle.Salle;
import com.gestionhopitalier.salle.SalleRepository;
import com.gestionhopitalier.salle.SalleResponseDTO;
import com.gestionhopitalier.salle.SalleMapper;
import com.gestionhopitalier.dossiermedical.DossierMedical;
import com.gestionhopitalier.dossiermedical.DossierMedicalRepository;
import com.gestionhopitalier.dossiermedical.DossierMedicalResponseDTO;
import com.gestionhopitalier.dossiermedical.DossierMedicalMapper;

@Service
@Transactional
@RequiredArgsConstructor
public class MedecinService {

    private static final String MEDECIN_NOT_FOUND = "Medecin not found with id: ";

    private static final java.security.SecureRandom RANDOM = new java.security.SecureRandom();

    private final MedecinRepository repository;
    private final MedecinMapper     mapper;
    private final SecurityUtils securityUtils;
    private final PasswordEncoder passwordEncoder;
    private final EmailService    emailService;
    private final ServiceHospitalierRepository serviceHospitalierRepository;
    private final RendezVousRepository rendezVousRepository;
    private final RendezVousMapper rendezVousMapper;
    private final SalleRepository salleRepository;
    private final SalleMapper salleMapper;
    private final DossierMedicalRepository dossierMedicalRepository;
    private final DossierMedicalMapper dossierMedicalMapper;

    @Transactional(readOnly = true)
    public List<MedecinResponseDTO> findAll() {
        if (securityUtils.isAdmin()) {
            return repository.findAll().stream()
                    .map(mapper::toResponseDTO).toList();
        }

        String connectedRole = securityUtils.getConnectedRole();

        if ("MEDECIN".equals(connectedRole)) {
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
    public MedecinResponseDTO findById(Long id) {
        Medecin entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        MEDECIN_NOT_FOUND + id));
        if (!securityUtils.isAdmin()) {
            String connectedRole = securityUtils.getConnectedRole();
            final String currentUser = securityUtils.getConnectedUsername();
            boolean hasAccess;
            if ("MEDECIN".equals(connectedRole)) {
                hasAccess = id.equals(securityUtils.getConnectedUserId());
            }
            else if ("PATIENT".equals(connectedRole)) {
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
        MedecinResponseDTO dto = mapper.toResponseDTO(entity);
        return dto;
    }

    public MedecinResponseDTO create(MedecinCreateDTO dto) {
        Medecin entity = mapper.toEntity(dto);

        // ✅ Générer un mot de passe aléatoire sécurisé
        String generatedPassword = generateSecurePassword();
        entity.setPassword(passwordEncoder.encode(generatedPassword));
        entity.setMustChangePassword(true);
        entity.setEnabled(true);

        Medecin saved = repository.save(entity);

        // ✅ Envoyer les identifiants par email
        emailService.sendCredentialsEmail(
                saved.getEmail(),
                saved.getUsername(),
                generatedPassword,
                "Medecin"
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

    public MedecinResponseDTO update(Long id, MedecinUpdateDTO dto) {
        Medecin entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        MEDECIN_NOT_FOUND + id));
        if (!securityUtils.isAdmin()) {
            String connectedRole = securityUtils.getConnectedRole();
            final String currentUser = securityUtils.getConnectedUsername();
            boolean hasAccess;
            if ("MEDECIN".equals(connectedRole)) {
                hasAccess = id.equals(securityUtils.getConnectedUserId());
            }
            else if ("PATIENT".equals(connectedRole)) {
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
        Medecin entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        MEDECIN_NOT_FOUND + id));
        if (!securityUtils.isAdmin()) {
            String connectedRole = securityUtils.getConnectedRole();
            final String currentUser = securityUtils.getConnectedUsername();
            boolean hasAccess;
            if ("MEDECIN".equals(connectedRole)) {
                hasAccess = id.equals(securityUtils.getConnectedUserId());
            }
            else if ("PATIENT".equals(connectedRole)) {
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
        if (entity.getRendezVous() != null && !entity.getRendezVous().isEmpty()) {
            rendezVousRepository
                    .deleteAll(entity.getRendezVous());
        }
        entity.getSalles().clear();
        repository.save(entity);
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<MedecinResponseDTO> findByServiceHospitalierId(Long serviceHospitalierId) {
        return repository.findByServiceHospitalierId(serviceHospitalierId)
                .stream()
                .map(mapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<RendezVousResponseDTO> findRendezVousByMedecinId(Long id) {
        Medecin entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        MEDECIN_NOT_FOUND + id));
        return entity.getRendezVous()
                .stream()
                .map(rendezVousMapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<SalleResponseDTO> findSallesByMedecinId(Long id) {
        Medecin entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        MEDECIN_NOT_FOUND + id));
        return entity.getSalles()
                .stream()
                .map(salleMapper::toResponseDTO)
                .toList();
    }

    public void addSalleToMedecin(Long medecinId, Long salleId) {
        Medecin medecin = repository.findById(medecinId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        MEDECIN_NOT_FOUND + medecinId));
        Salle salle = salleRepository.findById(salleId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Salle not found with id: " + salleId));
        boolean alreadyLinked = medecin.getSalles().stream().anyMatch(item -> item.getId().equals(salleId));
        if (!alreadyLinked) {
            medecin.getSalles().add(salle);
            repository.save(medecin);
        }
    }

    public void removeSalleFromMedecin(Long medecinId, Long salleId) {
        Medecin medecin = repository.findById(medecinId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        MEDECIN_NOT_FOUND + medecinId));
        medecin.getSalles().removeIf(item -> item.getId().equals(salleId));
        repository.save(medecin);
    }

    @Transactional(readOnly = true)
    public DossierMedicalResponseDTO findDossierMedicalByMedecinId(Long id) {
        Medecin entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        MEDECIN_NOT_FOUND + id));
        if (entity.getDossierMedical() == null) {
            throw new ResourceNotFoundException(
                    "DossierMedical not found for medecin: " + id);
        }
        return dossierMedicalMapper.toResponseDTO(entity.getDossierMedical());
    }
}
