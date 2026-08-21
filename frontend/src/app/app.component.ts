import { Component, OnInit, signal } from '@angular/core';
import { RouterOutlet,
         RouterLink,
         RouterLinkActive,
         Router,
         NavigationEnd }       from '@angular/router';
import { CommonModule }        from '@angular/common';
import { MatToolbarModule }    from '@angular/material/toolbar';
import { MatSidenavModule }    from '@angular/material/sidenav';
import { MatListModule }       from '@angular/material/list';
import { MatTooltipModule }    from '@angular/material/tooltip';
import { MatIconModule }       from '@angular/material/icon';
import { MatButtonModule }     from '@angular/material/button';
import { filter }             from 'rxjs/operators';
import { PermissionService }  from './core/services/permission.service';
import { AuthService } from './core/services/auth.service';

@Component({
  selector:    'app-root',
  standalone:  true,
  imports:     [
    RouterOutlet,
    RouterLink,
    RouterLinkActive,
    CommonModule,
    MatToolbarModule,
    MatSidenavModule,
    MatListModule,
    MatIconModule,
    MatButtonModule,
    MatTooltipModule
  ],
  templateUrl: './app.component.html',
  styleUrl:    './app.component.css'
})
export class AppComponent implements OnInit {

  title              = 'gestionhopitalier';
  projectDisplayName = 'GestionHopitalier';
  domainIcon         = 'local_hospital';
  domainColor        = '#DC2626';
  sidenavOpen        = signal(true);
  isAuthPage         = false;
  usersMenuOpen      = signal(false);
  isAdmin            = false;

  navLinks = [
    { path: '/servicehospitalier', label: 'ServiceHospitaliers', icon: 'apartment', entity: 'ServiceHospitalier' },
    { path: '/rendezvous', label: 'RendezVous', icon: 'event', entity: 'RendezVous' },
    { path: '/salle', label: 'Salles', icon: 'meeting_room', entity: 'Salle' },
    { path: '/dossiermedical', label: 'DossierMedicaux', icon: 'folder', entity: 'DossierMedical' },
  ];

  actorLinks = [
    { path: '/medecin', label: 'Medecins', icon: 'medical_services', entity: 'Medecin' },
    { path: '/medecingeneraliste', label: 'MedecinGeneralistes', icon: 'person', entity: 'MedecinGeneraliste' },
    { path: '/medecinspecialiste', label: 'MedecinSpecialistes', icon: 'person', entity: 'MedecinSpecialiste' },
    { path: '/patient', label: 'Patients', icon: 'person', entity: 'Patient' },
  ];

  visibleNavLinks:   any[] = [];
  visibleActorLinks: any[] = [];
  hasVisibleActors       = false;
  private lastLoadedRole = '';

  constructor(
    private readonly router:            Router,
    private readonly permissionService: PermissionService,
    private readonly authService: AuthService,
  ) {}

  ngOnInit(): void {
    this.router.events.pipe(
      filter(e => e instanceof NavigationEnd)
    ).subscribe((e: any) => {
      this.isAuthPage = e.url.includes('/login')
                     || e.url.includes('/change-password')
                     || e.url.includes('/forgot-password')
                     || e.url.includes('/reset-password')
                     || e.url.includes('/account-blocked');
      this.refreshPermissionsIfNeeded();
    });

    this.refreshPermissionsIfNeeded();
  }

  private refreshPermissionsIfNeeded(): void {
    const role = localStorage.getItem('role') ?? '';
    this.isAdmin = role === 'ADMIN';

    if (!role) {
      this.lastLoadedRole    = '';
      this.visibleNavLinks   = [];
      this.visibleActorLinks = [];
      this.hasVisibleActors  = false;
      return;
    }

    if (role === this.lastLoadedRole) {
      this.computeVisibleLinks();
      return;
    }

    this.lastLoadedRole = role;
    this.permissionService.loadMyPermissions().subscribe({
      next:  () => this.computeVisibleLinks(),
      error: () => this.computeVisibleLinks()
    });
  }

  private computeVisibleLinks(): void {
    const isAdmin = this.isAdmin;

    this.visibleNavLinks = isAdmin
      ? [...this.navLinks]
      : this.navLinks.filter((link: any) =>
          this.permissionService.can(link.entity, 'GET')
        );

    this.visibleActorLinks = isAdmin
      ? [...this.actorLinks]
      : this.actorLinks.filter((link: any) =>
          this.permissionService.can(link.entity, 'GET')
        );

    this.hasVisibleActors = this.visibleActorLinks.length > 0;
  }

  toggleSidenav(): void {
    this.sidenavOpen.update(v => !v);
  }

  toggleUsersMenu(): void {
    this.usersMenuOpen.update(v => !v);
  }

  logout(): void {
    this.authService.logout();
  }

}
