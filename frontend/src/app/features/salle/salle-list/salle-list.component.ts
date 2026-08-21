import { Component, OnInit, ViewChild } from '@angular/core';
import { CommonModule }                   from '@angular/common';
import { Router } from '@angular/router';
import { MatTableModule, MatTableDataSource } from '@angular/material/table';
import { MatSortModule, MatSort }         from '@angular/material/sort';
import { MatPaginatorModule, MatPaginator } from '@angular/material/paginator';
import { MatButtonModule }                from '@angular/material/button';
import { MatIconModule }                  from '@angular/material/icon';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';
import { MatDialog, MatDialogModule }     from '@angular/material/dialog';
import { MatTooltipModule }               from '@angular/material/tooltip';
import { ConfirmDialogComponent }         from '../../../shared/confirm-dialog/confirm-dialog.component';
import { AssignDialogComponent }          from '../../../shared/assign-dialog/assign-dialog.component';
import { PermissionService }              from '../../../core/services/permission.service';
import { MedecinService } from '../../medecin/medecin.service';
import { MedecinResponseDTO } from '../../medecin/models/medecin.model';
import { MatNativeDateModule }            from '@angular/material/core';
import { SalleFormComponent } from '../salle-form/salle-form.component';
import { SalleService }      from '../salle.service';
import { SalleResponseDTO }  from '../models/salle.model';

@Component({
  selector:    'app-salle-list',
  standalone:  true,
  imports:     [
    CommonModule,
    MatTableModule, MatSortModule, MatPaginatorModule,
    MatButtonModule, MatIconModule,
    MatSnackBarModule, MatDialogModule, MatTooltipModule,
    MatNativeDateModule,
  ],
  templateUrl: './salle-list.component.html',
  styleUrl:    './salle-list.component.css'
})
export class SalleListComponent implements OnInit {

  displayedColumns: string[] = ['id', 'nom', 'capaciteMax', 'actions'];
  dataSource = new MatTableDataSource<SalleResponseDTO>();
  isLoading  = false;
  totalCount = 0;


  readonly entityName = 'Salle';

  get canCreate(): boolean { return this.permissionService.can(this.entityName, 'POST'); }
  get canUpdate(): boolean { return this.permissionService.can(this.entityName, 'PUT'); }
  get canDelete(): boolean { return this.permissionService.can(this.entityName, 'DELETE'); }
  get canAssign(): boolean { return this.permissionService.canAssign(); }

  @ViewChild(MatSort)      sort!:      MatSort;
  @ViewChild(MatPaginator) paginator!: MatPaginator;

  constructor(
    private readonly service:           SalleService,
    private readonly router:            Router,
    private readonly snackBar:          MatSnackBar,
    private readonly dialog:            MatDialog,
    readonly         permissionService: PermissionService,
    private readonly medecinService: MedecinService
  ) {}

  ngOnInit(): void {
    this.loadData();
    this.loadStats();
  }

  loadData(): void {
    this.isLoading = true;
    this.service.findAll().subscribe({
      next: (data: SalleResponseDTO[]) => {
        this.dataSource.data      = data;
        this.dataSource.sort      = this.sort;
        this.dataSource.paginator = this.paginator;
        this.isLoading            = false;
      },
      error: () => {
        this.isLoading = false;
        this.snackBar.open('Erreur lors du chargement', 'Fermer',
          { duration: 3000, panelClass: ['snack-error'] });
      }
    });
  }

  loadStats(): void {
    this.service.count().subscribe({
      next: count => this.totalCount = count,
      error: ()   => this.totalCount = 0
    });
  }

  onCreate(): void {
    const ref = this.dialog.open(SalleFormComponent, {
      width: '560px', maxWidth: '95vw', maxHeight: '90vh',
      panelClass: 'dialog-square', data: { readOnly: false }
    });
    ref.afterClosed().subscribe(result => {
      if (result) { this.loadData(); this.loadStats(); }
    });
  }

  onEdit(id: number): void {
    const ref = this.dialog.open(SalleFormComponent, {
      width: '560px', maxWidth: '95vw', maxHeight: '90vh',
      panelClass: 'dialog-square', data: { id, readOnly: false }
    });
    ref.afterClosed().subscribe(result => {
      if (result) { this.loadData(); this.loadStats(); }
    });
  }

  onView(id: number): void {
    const ref = this.dialog.open(SalleFormComponent, {
      width: '560px', maxWidth: '95vw', maxHeight: '90vh',
      panelClass: 'dialog-square', data: { id, readOnly: true }
    });
    ref.afterClosed().subscribe(() => this.loadData());
  }

  onDelete(id: number): void {
    const dialogRef = this.dialog.open(ConfirmDialogComponent, {
      width: '420px',
      data: { title: 'Confirmer la suppression',
              message: 'Êtes-vous sûr de vouloir supprimer cet enregistrement ? Cette action est irréversible.' }
    });
    dialogRef.afterClosed().subscribe((confirmed: boolean) => {
      if (!confirmed) return;
      this.service.delete(id).subscribe({
        next: () => {
          this.snackBar.open('Supprimé avec succès', 'Fermer',
            { duration: 3000, panelClass: ['snack-success'] });
          this.loadData();
          this.loadStats();
        },
        error: (err: any) => {
          const status  = err?.status;
          const message = err?.error?.message;
          if (status === 409) {
            this.snackBar.open(
              message ?? 'Impossible de supprimer : des enregistrements liés existent.',
              'Fermer', { duration: 6000, panelClass: ['snack-error'] });
          } else {
            this.snackBar.open('Erreur lors de la suppression', 'Fermer',
              { duration: 3000, panelClass: ['snack-error'] });
          }
        }
      });
    });
  }

  canEdit(row: any): boolean {
    return this.canUpdate && this.permissionService.canEditRow(row);
  }

  getEnumClass(value: string): string {
    if (!value) return 'tag-default';
    const colors = ['tag-blue','tag-green','tag-orange',
                     'tag-purple','tag-red','tag-teal','tag-pink','tag-indigo'];
    let hash = 0;
    for (let i = 0; i < value.length; i++) {
      hash = (value.codePointAt(i) ?? 0) + ((hash << 5) - hash);
    }
    return colors[Math.abs(hash) % colors.length];
  }

  onAssignMedecin(entityId: number): void {
    this.medecinService.findAll().subscribe({
      next: (list: MedecinResponseDTO[]) => {
        const dialogRef = this.dialog.open(AssignDialogComponent, {
          width: '480px',
          data: {
            title:        'Assigner Medecin',
            items:        list,
            displayField: 'nom'
          }
        });
        dialogRef.afterClosed()
          .subscribe((selectedId: number | null) => {
            if (!selectedId) return;
            this.service.addMedecinToSalle(entityId, selectedId).subscribe({
              next: () => {
                this.snackBar.open('Medecin assigné avec succès', 'Fermer',
                  { duration: 3000, panelClass: ['snack-success'] });
                this.loadData();
                this.loadStats();
              },
              error: () => this.snackBar.open(
                'Erreur lors de l\'assignation', 'Fermer',
                { duration: 3000, panelClass: ['snack-error'] })
            });
          });
      },
      error: () => this.snackBar.open(
        'Impossible de charger les Medecins', 'Fermer',
        { duration: 3000, panelClass: ['snack-error'] })
    });
  }

  onUnassignMedecin(entityId: number): void {
    this.service.getMedecinsOfSalle(entityId).subscribe({
      next: (list: MedecinResponseDTO[]) => {
        if (!list.length) {
          this.snackBar.open('Aucun Medecin assigné à retirer', 'Fermer',
            { duration: 3000 });
          return;
        }
        const dialogRef = this.dialog.open(AssignDialogComponent, {
          width: '480px',
          data: {
            title:        'Retirer Medecin',
            items:        list,
            displayField: 'nom'
          }
        });
        dialogRef.afterClosed()
          .subscribe((selectedId: number | null) => {
            if (!selectedId) return;
            this.service.removeMedecinFromSalle(entityId, selectedId).subscribe({
              next: () => {
                this.snackBar.open('Medecin retiré avec succès', 'Fermer',
                  { duration: 3000, panelClass: ['snack-success'] });
                this.loadData();
                this.loadStats();
              },
              error: () => this.snackBar.open(
                'Erreur lors du retrait', 'Fermer',
                { duration: 3000, panelClass: ['snack-error'] })
            });
          });
      },
      error: () => this.snackBar.open(
        'Impossible de charger les Medecins assignés', 'Fermer',
        { duration: 3000, panelClass: ['snack-error'] })
    });
  }

}
