import { Component, OnInit, Inject } from '@angular/core';
import { CommonModule }                            from '@angular/common';
import { ReactiveFormsModule, FormBuilder,
         FormGroup, Validators }                   from '@angular/forms';
import { MatFormFieldModule }                      from '@angular/material/form-field';
import { MatInputModule }                          from '@angular/material/input';
import { MatSelectModule }                         from '@angular/material/select';
import { MatButtonModule }                         from '@angular/material/button';
import { MatIconModule }                           from '@angular/material/icon';
import { MatSnackBar, MatSnackBarModule }          from '@angular/material/snack-bar';
import { MatCheckboxModule }                       from '@angular/material/checkbox';
import { MatDatepickerModule }                     from '@angular/material/datepicker';
import { MatNativeDateModule }                     from '@angular/material/core';
import { PermissionService }                       from '../../../core/services/permission.service';
import { MatDialogRef, MAT_DIALOG_DATA,
         MatDialogModule }              from '@angular/material/dialog';
import { DossierMedicalService }               from '../dossiermedical.service';
import { DossierMedicalCreateDTO,
         DossierMedicalUpdateDTO }             from '../models/dossiermedical.model';
import { MedecinService } from '../../medecin/medecin.service';
import { MedecinResponseDTO } from '../../medecin/models/medecin.model';

@Component({
  selector:    'app-dossiermedical-form',
  standalone:  true,
  imports:     [
    CommonModule,
    ReactiveFormsModule,
    MatFormFieldModule,
    MatInputModule,
    MatSelectModule,
    MatButtonModule,
    MatIconModule,
    MatSnackBarModule,
    MatCheckboxModule,
    MatDatepickerModule,
    MatNativeDateModule,
    MatDialogModule,
  ],
  templateUrl: './dossiermedical-form.component.html',
  styleUrl:    './dossiermedical-form.component.css'
})
export class DossierMedicalFormComponent implements OnInit {

  form!:       FormGroup;
  isEditMode = false;
  isLoading  = false;
  isReadOnly = false;
  entityId?: number;
  isAutoFilled_medecin = false;
  medecinList: MedecinResponseDTO[] = [];

  constructor(
    private readonly fb:                FormBuilder,
    private readonly service:           DossierMedicalService,
    private readonly snackBar:          MatSnackBar,
    private readonly permissionService: PermissionService,
    private readonly medecinService: MedecinService,
    private readonly dialogRef: MatDialogRef<DossierMedicalFormComponent>,
    @Inject(MAT_DIALOG_DATA) public dialogData: { id?: number; readOnly?: boolean }
  ) {}

  ngOnInit(): void {
    this.form = this.fb.group({
      dateEntree: ['', [Validators.required, Validators.minLength(2)]],
      numeroLicence: ['', [Validators.required, Validators.minLength(2)]],
      statut: ['', [Validators.required, Validators.minLength(2)]],
      medecinId: [null, Validators.required],
    });

    const forcedReadOnly = this.dialogData?.readOnly ?? false;
    const id = this.dialogData?.id;
    if (id) {
      this.isEditMode = true;
      this.entityId   = +id;
      if (forcedReadOnly || (!this.permissionService.can('DossierMedical', 'PUT'))) {
        this.isReadOnly = true;
        this.form.disable();
      }
      this.loadEntity(this.entityId);
    } else {
      if (!this.permissionService.can('DossierMedical', 'POST')) {
        this.isReadOnly = true;
        this.form.disable();
      }
    }

    const connected_role_medecin = localStorage.getItem('role') ?? '';
    const connected_id_medecin   = localStorage.getItem('userId');
    if (connected_role_medecin.toUpperCase() === 'MEDECIN' && connected_id_medecin) {
      this.form.patchValue({ medecinId: +connected_id_medecin });
      this.isAutoFilled_medecin = true;
    } else if (this.permissionService.can('Medecin', 'GET')) {
      this.medecinService.findAll().subscribe({
        next:  data => this.medecinList = data,
        error: ()   => this.medecinList = []
      });
    }

    Object.keys(this.form.controls).forEach(key => {
      this.form.get(key)?.valueChanges.subscribe(() => {
        const ctrl = this.form.get(key);
        if (ctrl?.errors?.['serverError']) {
          const errors = { ...ctrl.errors };
          delete errors['serverError'];
          ctrl.setErrors(Object.keys(errors).length > 0 ? errors : null);
        }
      });
    });
  }

  loadEntity(id: number): void {
    this.isLoading = true;
    this.service.findById(id).subscribe({
      next:  data => {
        this.form.patchValue(data);
        this.isLoading = false;
        if (!this.isReadOnly && !this.permissionService.canEditRow(data)) {
          this.isReadOnly = true;
        }
        if (this.isReadOnly) this.form.disable();
      },
      error: () => {
        this.isLoading = false;
        this.snackBar.open('Erreur de chargement', 'Fermer',
          { duration: 3000, panelClass: ['snack-error'] });
      }
    });
  }

  onSubmit(): void {
    if (this.isReadOnly) return;
    if (this.form.invalid) { this.form.markAllAsTouched(); return; }
    this.isLoading = true;
    const raw        = this.form.getRawValue();
    const value: any = { ...raw };
    if (raw.dateEntree instanceof Date) {
      value.dateEntree = raw.dateEntree.toISOString();
    } else if (raw.dateEntree) {
      value.dateEntree = new Date(raw.dateEntree).toISOString();
    }

    if (this.isEditMode && this.entityId) {
      this.service.update(this.entityId, value as DossierMedicalUpdateDTO).subscribe({
        next: () => {
          this.snackBar.open('DossierMedical modifié avec succès', 'Fermer',
            { duration: 3000, panelClass: ['snack-success'] });
          this.dialogRef.close(true);
        },
        error: (err: any) => this.handleSubmitError(err)
      });
    } else {
      this.service.create(value as DossierMedicalCreateDTO).subscribe({
        next: () => {
          this.snackBar.open('DossierMedical créé avec succès', 'Fermer',
            { duration: 3000, panelClass: ['snack-success'] });
          this.dialogRef.close(true);
        },
        error: (err: any) => this.handleSubmitError(err)
      });
    }
  }

  private handleSubmitError(err: any): void {
    this.isLoading = false;
    const apiError = err?.error;

    if (apiError?.errors) {
      Object.keys(apiError.errors).forEach(fieldName => {
        const ctrl = this.form.get(fieldName);
        if (ctrl) {
          ctrl.setErrors({ serverError: apiError.errors[fieldName] });
          ctrl.markAsTouched();
        }
      });
      const messages = Object.values(apiError.errors).join(' — ');
      this.snackBar.open(messages, 'Fermer',
        { duration: 6000, panelClass: ['snack-error'] });
    } else {
      this.snackBar.open(
        apiError?.message ?? 'Erreur lors de l\'enregistrement',
        'Fermer',
        { duration: 4000, panelClass: ['snack-error'] }
      );
    }
  }

  onCancel(): void {
    this.dialogRef.close(false);
  }

  isInvalid(field: string): boolean {
    const ctrl = this.form.get(field);
    return !!(ctrl && ctrl.invalid && ctrl.touched);
  }

  getErrorMessage(field: string): string {
    const ctrl = this.form.get(field);
    if (!ctrl?.errors) return '';
    if (ctrl.errors['serverError']) return ctrl.errors['serverError'];
    if (ctrl.errors['required'])     return 'Ce champ est requis';
    if (ctrl.errors['email'])        return 'Format email invalide';
    if (ctrl.errors['minlength'])
      return 'Trop court (min. ' + ctrl.errors['minlength'].requiredLength
             + ' caractères)';
    if (ctrl.errors['min'])          return 'Valeur doit être positive';
    return 'Champ invalide';
  }
}
