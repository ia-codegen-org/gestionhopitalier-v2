package com.gestionhopitalier.dossiermedical;

import jakarta.persistence.*;
import lombok.*;
import com.gestionhopitalier.medecin.Medecin;
import java.util.Date;
@Entity
@Table(name = "dossiermedical")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DossierMedical {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "created_by")
    private String createdBy;

    @Column(nullable = false)
    private Date dateEntree;

    @Column(nullable = false, unique = true)
    private String numeroLicence;

    @Column(nullable = false)
    private String statut;

    @OneToOne
    @JoinColumn(name = "medecin_id")
    private Medecin medecin;

}
