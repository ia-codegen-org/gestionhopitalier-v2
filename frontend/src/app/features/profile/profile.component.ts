import { Component, OnInit } from '@angular/core';
import { CommonModule }           from '@angular/common';
import { MatIconModule }          from '@angular/material/icon';
import { MatButtonModule }        from '@angular/material/button';
import { Router }                 from '@angular/router';
import { MedecinService } from '../medecin/medecin.service';
import { MedecinGeneralisteService } from '../medecingeneraliste/medecingeneraliste.service';
import { MedecinSpecialisteService } from '../medecinspecialiste/medecinspecialiste.service';
import { PatientService } from '../patient/patient.service';

@Component({
  selector:    'app-profile',
  standalone:  true,
  imports:     [CommonModule, MatIconModule, MatButtonModule],
  templateUrl: './profile.component.html',
  styleUrl:    './profile.component.css'
})
export class ProfileComponent implements OnInit {

  username   = '';
  email      = '';
  role       = '';
  userId     = '';
  fields:     { label: string; value: string }[]                       = [];
  actorStats: { label: string; count: number; icon: string; color: string }[] = [];

  constructor(
    private readonly medecinService: MedecinService,
    private readonly medecingeneralisteService: MedecinGeneralisteService,
    private readonly medecinspecialisteService: MedecinSpecialisteService,
    private readonly patientService: PatientService,
    private readonly router: Router
  ) {}

  ngOnInit(): void {
    this.username = localStorage.getItem('username') ?? '';
    this.email    = localStorage.getItem('email')    ?? '';
    this.role     = localStorage.getItem('role')     ?? '';
    this.userId   = localStorage.getItem('userId')   ?? '';

    this.fields = [
      { label: "Nom d'utilisateur", value: this.username },
      { label: 'Adresse email',     value: this.email    },
      { label: 'Rôle',              value: this.role     },
    ].filter(f => f.value !== '');

    // ✅ Stats calculées asynchrones — erreurs silencieuses
    if (this.userId) {
      const role = this.role.trim().toUpperCase();
      switch (role) {
      case 'MEDECIN':
        this.medecinService
          .getRendezVousOfMedecin(+this.userId).subscribe({
            next: (list: any[]) => {
              this.actorStats.push({
                label: 'Rendez Vous',
                count: list.length,
                icon:  'event',
                color: '#7C3AED'
              });
            },
            error: () => {}
          });
        this.medecinService
          .getSallesOfMedecin(+this.userId).subscribe({
            next: (list: any[]) => {
              this.actorStats.push({
                label: 'Salles',
                count: list.length,
                icon:  'groups',
                color: '#64748B'
              });
            },
            error: () => {}
          });
        break;
      case 'PATIENT':
        this.patientService
          .getRendezVousOfPatient(+this.userId).subscribe({
            next: (list: any[]) => {
              this.actorStats.push({
                label: 'Rendez Vous',
                count: list.length,
                icon:  'event',
                color: '#7C3AED'
              });
            },
            error: () => {}
          });
        break;
        default: break;
      }
    }
  }

  private readonly editableRoles: string[] = ['MEDECIN', 'MEDECINGENERALISTE', 'MEDECINSPECIALISTE', 'PATIENT'];

  canEditProfile(): boolean {
    return this.editableRoles.includes(this.role.toUpperCase());
  }

  editProfile(): void {
    const role = this.role.trim().toUpperCase();
    switch (role) {
      case 'MEDECIN':
        this.router.navigate(['/medecin/edit', this.userId]);
        break;
      case 'MEDECINGENERALISTE':
        this.router.navigate(['/medecingeneraliste/edit', this.userId]);
        break;
      case 'MEDECINSPECIALISTE':
        this.router.navigate(['/medecinspecialiste/edit', this.userId]);
        break;
      case 'PATIENT':
        this.router.navigate(['/patient/edit', this.userId]);
        break;
      default: break;
    }
  }
}
