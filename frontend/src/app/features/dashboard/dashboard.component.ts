import { Component, OnInit, OnDestroy } from '@angular/core';
import { CommonModule }                           from '@angular/common';
import { Router }                                 from '@angular/router';
import { MatIconModule }                          from '@angular/material/icon';
import { PermissionService }                      from '../../core/services/permission.service';
import { Chart, registerables }                   from 'chart.js';
import { MedecinService } from '../medecin/medecin.service';
import { MedecinGeneralisteService } from '../medecingeneraliste/medecingeneraliste.service';
import { MedecinSpecialisteService } from '../medecinspecialiste/medecinspecialiste.service';
import { PatientService } from '../patient/patient.service';
import { ServiceHospitalierService } from '../servicehospitalier/servicehospitalier.service';
import { RendezVousService } from '../rendezvous/rendezvous.service';
import { SalleService } from '../salle/salle.service';
import { DossierMedicalService } from '../dossiermedical/dossiermedical.service';

Chart.register(...registerables);

interface SubStat     { label: string; value: number; color: string; }
interface StatCard    { entity: string; label: string; icon: string; count: number; route: string; color: string; subStats: SubStat[]; }
interface EnumValStat { label: string; count: number; color: string; bg: string; percent: number; }
interface EnumSection { title: string; chartId: string; stats: EnumValStat[]; total: number; }

@Component({
  selector:    'app-dashboard',
  standalone:  true,
  imports:     [CommonModule, MatIconModule],
  templateUrl: './dashboard.component.html',
  styleUrl:    './dashboard.component.css'
})
export class DashboardComponent implements OnInit, OnDestroy {

  username = localStorage.getItem('username') ?? '';
  role     = localStorage.getItem('role')     ?? '';

  medecinCount = 0;
  medecinActiveCount   = 0;
  medecinInactiveCount = 0;
  medecingeneralisteCount = 0;
  medecingeneralisteActiveCount   = 0;
  medecingeneralisteInactiveCount = 0;
  medecinspecialisteCount = 0;
  medecinspecialisteActiveCount   = 0;
  medecinspecialisteInactiveCount = 0;
  patientCount = 0;
  patientActiveCount   = 0;
  patientInactiveCount = 0;
  servicehospitalierCount = 0;
  rendezvousCount = 0;
  salleCount = 0;
  dossiermedicalCount = 0;

  allCards:     StatCard[]    = [];
  visibleCards: StatCard[]    = [];
  enumSections: EnumSection[] = [];

  private readonly enumPalette = [
    { color: '#3B82F6', bg: '#EFF6FF' },
    { color: '#10B981', bg: '#ECFDF5' },
    { color: '#F59E0B', bg: '#FFFBEB' },
    { color: '#EF4444', bg: '#FEF2F2' },
    { color: '#8B5CF6', bg: '#F5F3FF' },
    { color: '#EC4899', bg: '#FDF2F8' },
    { color: '#14B8A6', bg: '#F0FDFA' },
    { color: '#F97316', bg: '#FFF7ED' },
    { color: '#6366F1', bg: '#EEF2FF' },
    { color: '#84CC16', bg: '#F7FEE7' },
  ];

  private chartInstances = new Map<string, Chart>();
  // ✅ Handles des setTimeout d'initChart en attente — sans ça, un
  // setTimeout planifié juste avant une navigation hors de ce composant
  // s'exécute quand même plus tard (setTimeout n'est pas lié au cycle de
  // vie Angular), et Chart.js/ResizeObserver s'accumulent silencieusement
  // à chaque visite du Dashboard jusqu'à saturer le thread principal.
  private chartTimeouts: ReturnType<typeof setTimeout>[] = [];

  constructor(
    private readonly router:            Router,
    readonly         permissionService: PermissionService,
    private readonly medecinService: MedecinService,
    private readonly medecingeneralisteService: MedecinGeneralisteService,
    private readonly medecinspecialisteService: MedecinSpecialisteService,
    private readonly patientService: PatientService,
    private readonly servicehospitalierService: ServiceHospitalierService,
    private readonly rendezvousService: RendezVousService,
    private readonly salleService: SalleService,
    private readonly dossiermedicalService: DossierMedicalService
  ) {}

  ngOnInit(): void {
    let loaded = 0;
    const total: number = 8;
    const done = () => { if (++loaded >= total) this.buildCards(); };

    this.buildCards();

    // ─── Medecin ───
    this.loadEntityStats(
      'Medecin',
      () => this.medecinService.count(),
      (n: number) => this.medecinCount = n,
      done,
      {
        loadActive: () => this.medecinService.findAll(),
        setActiveCounts: (active: number, inactive: number) => {
          this.medecinActiveCount   = active;
          this.medecinInactiveCount = inactive;
        },
      }
    );

    // ─── MedecinGeneraliste ───
    this.loadEntityStats(
      'MedecinGeneraliste',
      () => this.medecingeneralisteService.count(),
      (n: number) => this.medecingeneralisteCount = n,
      done,
      {
        loadActive: () => this.medecingeneralisteService.findAll(),
        setActiveCounts: (active: number, inactive: number) => {
          this.medecingeneralisteActiveCount   = active;
          this.medecingeneralisteInactiveCount = inactive;
        },
      }
    );

    // ─── MedecinSpecialiste ───
    this.loadEntityStats(
      'MedecinSpecialiste',
      () => this.medecinspecialisteService.count(),
      (n: number) => this.medecinspecialisteCount = n,
      done,
      {
        loadActive: () => this.medecinspecialisteService.findAll(),
        setActiveCounts: (active: number, inactive: number) => {
          this.medecinspecialisteActiveCount   = active;
          this.medecinspecialisteInactiveCount = inactive;
        },
      }
    );

    // ─── Patient ───
    this.loadEntityStats(
      'Patient',
      () => this.patientService.count(),
      (n: number) => this.patientCount = n,
      done,
      {
        loadActive: () => this.patientService.findAll(),
        setActiveCounts: (active: number, inactive: number) => {
          this.patientActiveCount   = active;
          this.patientInactiveCount = inactive;
        },
      }
    );

    // ─── ServiceHospitalier ───
    this.loadEntityStats(
      'ServiceHospitalier',
      () => this.servicehospitalierService.count(),
      (n: number) => this.servicehospitalierCount = n,
      done,
      {
      }
    );

    // ─── RendezVous ───
    this.loadEntityStats(
      'RendezVous',
      () => this.rendezvousService.count(),
      (n: number) => this.rendezvousCount = n,
      done,
      {
      }
    );

    // ─── Salle ───
    this.loadEntityStats(
      'Salle',
      () => this.salleService.count(),
      (n: number) => this.salleCount = n,
      done,
      {
      }
    );

    // ─── DossierMedical ───
    this.loadEntityStats(
      'DossierMedical',
      () => this.dossiermedicalService.count(),
      (n: number) => this.dossiermedicalCount = n,
      done,
      {
      }
    );

  }

  buildCards(): void {
    this.allCards = [
    {
      entity:   'Medecin',
      label:    'Medecins',
      icon:     'person',
      count:    this.medecinCount,
      route:    '/medecin',
      color:    '#023773',
      subStats: [
        { label: 'Actifs',   value: this.medecinActiveCount,   color: '#22C55E' },
        { label: 'Inactifs', value: this.medecinInactiveCount, color: '#EF4444' }
      ]
    },
    {
      entity:   'MedecinGeneraliste',
      label:    'MedecinGeneralistes',
      icon:     'person',
      count:    this.medecingeneralisteCount,
      route:    '/medecingeneraliste',
      color:    '#023773',
      subStats: [
        { label: 'Actifs',   value: this.medecingeneralisteActiveCount,   color: '#22C55E' },
        { label: 'Inactifs', value: this.medecingeneralisteInactiveCount, color: '#EF4444' }
      ]
    },
    {
      entity:   'MedecinSpecialiste',
      label:    'MedecinSpecialistes',
      icon:     'person',
      count:    this.medecinspecialisteCount,
      route:    '/medecinspecialiste',
      color:    '#023773',
      subStats: [
        { label: 'Actifs',   value: this.medecinspecialisteActiveCount,   color: '#22C55E' },
        { label: 'Inactifs', value: this.medecinspecialisteInactiveCount, color: '#EF4444' }
      ]
    },
    {
      entity:   'Patient',
      label:    'Patients',
      icon:     'person',
      count:    this.patientCount,
      route:    '/patient',
      color:    '#023773',
      subStats: [
        { label: 'Actifs',   value: this.patientActiveCount,   color: '#22C55E' },
        { label: 'Inactifs', value: this.patientInactiveCount, color: '#EF4444' }
      ]
    },
    {
      entity:   'ServiceHospitalier',
      label:    'ServiceHospitaliers',
      icon:     'article',
      count:    this.servicehospitalierCount,
      route:    '/servicehospitalier',
      color:    '#0284C7',
      subStats: []
    },
    {
      entity:   'RendezVous',
      label:    'RendezVous',
      icon:     'event',
      count:    this.rendezvousCount,
      route:    '/rendezvous',
      color:    '#7C3AED',
      subStats: []
    },
    {
      entity:   'Salle',
      label:    'Salles',
      icon:     'groups',
      count:    this.salleCount,
      route:    '/salle',
      color:    '#64748B',
      subStats: []
    },
    {
      entity:   'DossierMedical',
      label:    'DossierMedicaux',
      icon:     'assignment_turned_in',
      count:    this.dossiermedicalCount,
      route:    '/dossiermedical',
      color:    '#7C3AED',
      subStats: []
    },
    ];
    this.visibleCards = this.allCards.filter(c =>
      this.permissionService.can(c.entity, 'GET')
    );
  }

  loadEntityStats(
    entityName: string,
    loadCount: () => any,
    setCount: (n: number) => void,
    done: () => void,
    options?: {
      loadActive?: () => any;
      setActiveCounts?: (active: number, inactive: number) => void;
      enumStats?: { label: string; chartId: string; load: () => any }[];
    }
  ): void {
    if (!this.permissionService.can(entityName, 'GET')) { done(); return; }

    loadCount().subscribe({
      next: (n: number) => {
        setCount(n);

        if (options?.loadActive && this.permissionService.isAdmin()) {
          options.loadActive().subscribe({
            next: (list: any[]) => {
              const active   = list.filter((u: any) => u.enabled !== false).length;
              const inactive = list.filter((u: any) => u.enabled === false).length;
              options?.setActiveCounts?.(active, inactive);
              done();
            },
            error: () => done()
          });
        } else {
          done();
        }

        (options?.enumStats ?? []).forEach(es => {
          es.load().subscribe({
            next: (data: any) => {
              this.addEnumSection(es.label, data, es.chartId);
              this.initChart(es.chartId, es.label, data);
            },
            error: () => {}
          });
        });
      },
      error: () => done()
    });
  }

  addEnumSection(title: string, data: {[key: string]: number}, chartId: string): void {
    const total = Object.values(data).reduce((a, b) => a + b, 0);
    const stats: EnumValStat[] = Object.entries(data).map(([key, val], i) => ({
      label:   key,
      count:   val as number,
      color:   this.enumPalette[i % this.enumPalette.length].color,
      bg:      this.enumPalette[i % this.enumPalette.length].bg,
      percent: total > 0 ? Math.round(((val as number) / total) * 100) : 0,
    }));
    const idx     = this.enumSections.findIndex(s => s.chartId === chartId);
    const section: EnumSection = { title, chartId, stats, total };
    if (idx >= 0) { this.enumSections[idx] = section; }
    else          { this.enumSections.push(section); }
  }

  initChart(id: string, label: string, data: {[key: string]: number}): void {
    const timeout = setTimeout(() => {
      const canvas = document.getElementById('chart-' + id) as HTMLCanvasElement;
      if (!canvas) return;
      const existing = this.chartInstances.get(id);
      if (existing) existing.destroy();
      const labels = Object.keys(data);
      const values = Object.values(data);
      const bgCols = this.enumPalette.map(p => p.color);
      const chart  = new Chart(canvas, {
        type: 'bar',
        data: {
          labels,
          datasets: [{
            label,
            data:            values,
            backgroundColor: labels.map((_, i) => bgCols[i % bgCols.length]),
            borderColor:     labels.map((_, i) => bgCols[i % bgCols.length]),
            borderWidth:     0,
            borderRadius:    10,
            borderSkipped:   false,
          }]
        },
        options: {
          responsive: true, maintainAspectRatio: false,
          plugins: {
            legend: { display: false },
            tooltip: {
              backgroundColor: 'rgba(15,23,42,0.92)',
              titleColor: '#fff', bodyColor: '#CBD5E1',
              padding: 12, cornerRadius: 8,
              callbacks: { label: ctx => ` ${ctx.parsed.y} enregistrement(s)` }
            }
          },
          scales: {
            x: { grid: { display: false },
                 ticks: { color: '#64748B', font: { size: 12 } } },
            y: { beginAtZero: true, grid: { color: '#F1F5F9' },
                 ticks: { precision: 0, color: '#94A3B8', font: { size: 11 } } }
          }
        }
      });
      this.chartInstances.set(id, chart);
    }, 200);
    this.chartTimeouts.push(timeout);
  }

  // ✅ Sans ceci, les instances Chart.js (+ leurs ResizeObserver internes)
  // survivent à la destruction du composant à chaque navigation hors du
  // Dashboard — répété sur plusieurs visites, l'accumulation finit par
  // geler le thread principal (page qui reste bloquée en "chargement"
  // sur la navigation suivante, sans lien avec la page réellement visée).
  ngOnDestroy(): void {
    this.chartTimeouts.forEach(t => clearTimeout(t));
    this.chartInstances.forEach(chart => chart.destroy());
    this.chartInstances.clear();
  }

  navigate(route: string): void { this.router.navigate([route]); }

  getGreeting(): string {
    const h = new Date().getHours();
    if (h < 12) return 'Bonjour';
    if (h < 18) return 'Bon après-midi';
    return 'Bonsoir';
  }
}
