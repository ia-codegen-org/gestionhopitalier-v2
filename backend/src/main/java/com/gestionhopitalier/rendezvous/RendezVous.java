package com.gestionhopitalier.rendezvous;

import jakarta.persistence.*;
import lombok.*;
import com.gestionhopitalier.medecin.Medecin;
import com.gestionhopitalier.patient.Patient;
import java.util.Date;
@Entity
@Table(name = "rendezvous")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RendezVous {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "created_by")
    private String createdBy;

    @Column(nullable = false)
    private Date date;

    @Column(nullable = false)
    private String heure;

    @ManyToOne
    @JoinColumn(name = "medecin_id")
    private Medecin medecin;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

}
