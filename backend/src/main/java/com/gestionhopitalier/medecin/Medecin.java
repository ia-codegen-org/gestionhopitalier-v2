package com.gestionhopitalier.medecin;

import jakarta.persistence.*;
import lombok.*;
import com.gestionhopitalier.servicehospitalier.ServiceHospitalier;
import com.gestionhopitalier.rendezvous.RendezVous;
import java.util.List;
import com.gestionhopitalier.salle.Salle;
import com.gestionhopitalier.dossiermedical.DossierMedical;
import com.gestionhopitalier.user.User;
import lombok.experimental.SuperBuilder;
@Entity
@Table(name = "medecin")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "dtype")
@DiscriminatorValue("MEDECIN")
@PrimaryKeyJoinColumn
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class Medecin extends User {

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    @Column(nullable = false)
    private Boolean status;

    @Column(nullable = false)
    private String specialite;


    // ✅ Champ calculé
    @Transient
    public Integer getNbRendezVous() {
        return rendezVous != null ? rendezVous.size() : 0;
    }

    @ManyToOne
    @JoinColumn(name = "serviceHospitalier_id")
    private ServiceHospitalier serviceHospitalier;

    @OneToMany(mappedBy = "medecin")
    private List<RendezVous> rendezVous;

    @ManyToMany
    @JoinTable(name = "medecin_salle",
        joinColumns = @JoinColumn(name = "medecin_id"),
        inverseJoinColumns = @JoinColumn(name = "salle_id"))
    private List<Salle> salles;

    @OneToOne(mappedBy = "medecin")
    private DossierMedical dossierMedical;

}
