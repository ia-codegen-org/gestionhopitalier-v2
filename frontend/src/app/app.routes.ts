import { Routes }          from '@angular/router';
import { authGuard }        from './core/guards/auth.guard';
import { permissionGuard }  from './core/guards/permission.guard';
import { adminGuard }       from './core/guards/admin.guard';

export const routes: Routes = [

  // ─── Publiques
  {
    path:          'login',
    loadComponent: () =>
      import('./features/auth/login/login.component')
        .then(m => m.LoginComponent)
  },

      {
        path: 'forgot-password',
        loadComponent: () => import('./features/auth/forgot-password/forgot-password.component')
            .then(m => m.ForgotPasswordComponent)
      },
      {
        path: 'reset-password',
        loadComponent: () => import('./features/auth/reset-password/reset-password.component')
            .then(m => m.ResetPasswordComponent)
      },

  {
    path:          'account-blocked',
    loadComponent: () =>
      import('./features/auth/blocked-account/blocked-account.component')
        .then(m => m.BlockedAccountComponent)
  },

  // ─── Privées
  {
    path:        '',
    canActivate: [authGuard],
    children: [

      {
        path:          'change-password',
        loadComponent: () =>
          import('./features/auth/change-password/change-password.component')
            .then(m => m.ChangePasswordComponent)
      },

      {
        path:          'profile',
        loadComponent: () =>
          import('./features/profile/profile.component')
            .then(m => m.ProfileComponent)
      },

      {
        path:          'dashboard',
        loadComponent: () =>
          import('./features/dashboard/dashboard.component')
            .then(m => m.DashboardComponent)
      },

      {
        path:          '',
        loadComponent: () =>
          import('./features/home/home.component')
            .then(m => m.HomeComponent)
      },

      {
        path:          'access-denied',
        loadComponent: () =>
          import('./features/access-denied/access-denied.component')
            .then(m => m.AccessDeniedComponent)
      },

      {
        path:          'admin/permissions',
        loadComponent: () =>
          import('./features/admin/permission-management/permission-management.component')
            .then(m => m.PermissionManagementComponent),
        canActivate:   [adminGuard]
      },

      {
        path:          'medecin',
        loadComponent: () =>
          import('./features/medecin/medecin-list/medecin-list.component').then(m => m.MedecinListComponent),
        canActivate:   [permissionGuard],
        data:          { entity: 'Medecin', method: 'GET' }
      },
      {
        path:          'medecin/new',
        loadComponent: () =>
          import('./features/medecin/medecin-form/medecin-form.component').then(m => m.MedecinFormComponent),
        canActivate:   [permissionGuard],
        data:          { entity: 'Medecin', method: 'GET' }
      },
      {
        path:          'medecin/edit/:id',
        loadComponent: () =>
          import('./features/medecin/medecin-form/medecin-form.component').then(m => m.MedecinFormComponent),
        canActivate:   [permissionGuard],
        data:          { entity: 'Medecin', method: 'GET' }
      },
      {
        path:          'medecin/view/:id',
        loadComponent: () =>
          import('./features/medecin/medecin-form/medecin-form.component').then(m => m.MedecinFormComponent),
        canActivate:   [permissionGuard],
        data:          { entity: 'Medecin', method: 'GET' }
      },
      {
        path:          'medecingeneraliste',
        loadComponent: () =>
          import('./features/medecingeneraliste/medecingeneraliste-list/medecingeneraliste-list.component').then(m => m.MedecinGeneralisteListComponent),
        canActivate:   [permissionGuard],
        data:          { entity: 'MedecinGeneraliste', method: 'GET' }
      },
      {
        path:          'medecingeneraliste/new',
        loadComponent: () =>
          import('./features/medecingeneraliste/medecingeneraliste-form/medecingeneraliste-form.component').then(m => m.MedecinGeneralisteFormComponent),
        canActivate:   [permissionGuard],
        data:          { entity: 'MedecinGeneraliste', method: 'GET' }
      },
      {
        path:          'medecingeneraliste/edit/:id',
        loadComponent: () =>
          import('./features/medecingeneraliste/medecingeneraliste-form/medecingeneraliste-form.component').then(m => m.MedecinGeneralisteFormComponent),
        canActivate:   [permissionGuard],
        data:          { entity: 'MedecinGeneraliste', method: 'GET' }
      },
      {
        path:          'medecingeneraliste/view/:id',
        loadComponent: () =>
          import('./features/medecingeneraliste/medecingeneraliste-form/medecingeneraliste-form.component').then(m => m.MedecinGeneralisteFormComponent),
        canActivate:   [permissionGuard],
        data:          { entity: 'MedecinGeneraliste', method: 'GET' }
      },
      {
        path:          'medecinspecialiste',
        loadComponent: () =>
          import('./features/medecinspecialiste/medecinspecialiste-list/medecinspecialiste-list.component').then(m => m.MedecinSpecialisteListComponent),
        canActivate:   [permissionGuard],
        data:          { entity: 'MedecinSpecialiste', method: 'GET' }
      },
      {
        path:          'medecinspecialiste/new',
        loadComponent: () =>
          import('./features/medecinspecialiste/medecinspecialiste-form/medecinspecialiste-form.component').then(m => m.MedecinSpecialisteFormComponent),
        canActivate:   [permissionGuard],
        data:          { entity: 'MedecinSpecialiste', method: 'GET' }
      },
      {
        path:          'medecinspecialiste/edit/:id',
        loadComponent: () =>
          import('./features/medecinspecialiste/medecinspecialiste-form/medecinspecialiste-form.component').then(m => m.MedecinSpecialisteFormComponent),
        canActivate:   [permissionGuard],
        data:          { entity: 'MedecinSpecialiste', method: 'GET' }
      },
      {
        path:          'medecinspecialiste/view/:id',
        loadComponent: () =>
          import('./features/medecinspecialiste/medecinspecialiste-form/medecinspecialiste-form.component').then(m => m.MedecinSpecialisteFormComponent),
        canActivate:   [permissionGuard],
        data:          { entity: 'MedecinSpecialiste', method: 'GET' }
      },
      {
        path:          'patient',
        loadComponent: () =>
          import('./features/patient/patient-list/patient-list.component').then(m => m.PatientListComponent),
        canActivate:   [permissionGuard],
        data:          { entity: 'Patient', method: 'GET' }
      },
      {
        path:          'patient/new',
        loadComponent: () =>
          import('./features/patient/patient-form/patient-form.component').then(m => m.PatientFormComponent),
        canActivate:   [permissionGuard],
        data:          { entity: 'Patient', method: 'GET' }
      },
      {
        path:          'patient/edit/:id',
        loadComponent: () =>
          import('./features/patient/patient-form/patient-form.component').then(m => m.PatientFormComponent),
        canActivate:   [permissionGuard],
        data:          { entity: 'Patient', method: 'GET' }
      },
      {
        path:          'patient/view/:id',
        loadComponent: () =>
          import('./features/patient/patient-form/patient-form.component').then(m => m.PatientFormComponent),
        canActivate:   [permissionGuard],
        data:          { entity: 'Patient', method: 'GET' }
      },
      {
        path:          'servicehospitalier',
        loadComponent: () =>
          import('./features/servicehospitalier/servicehospitalier-list/servicehospitalier-list.component').then(m => m.ServiceHospitalierListComponent),
        canActivate:   [permissionGuard],
        data:          { entity: 'ServiceHospitalier', method: 'GET' }
      },
      {
        path:          'rendezvous',
        loadComponent: () =>
          import('./features/rendezvous/rendezvous-list/rendezvous-list.component').then(m => m.RendezVousListComponent),
        canActivate:   [permissionGuard],
        data:          { entity: 'RendezVous', method: 'GET' }
      },
      {
        path:          'salle',
        loadComponent: () =>
          import('./features/salle/salle-list/salle-list.component').then(m => m.SalleListComponent),
        canActivate:   [permissionGuard],
        data:          { entity: 'Salle', method: 'GET' }
      },
      {
        path:          'dossiermedical',
        loadComponent: () =>
          import('./features/dossiermedical/dossiermedical-list/dossiermedical-list.component').then(m => m.DossierMedicalListComponent),
        canActivate:   [permissionGuard],
        data:          { entity: 'DossierMedical', method: 'GET' }
      },
    ]
  },

  // ─── 404
  {
    path:          '**',
    loadComponent: () =>
      import('./features/not-found/not-found.component')
        .then(m => m.NotFoundComponent)
  }

];
