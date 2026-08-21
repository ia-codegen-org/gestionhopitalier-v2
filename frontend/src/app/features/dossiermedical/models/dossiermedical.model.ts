// ─── Modèle généré automatiquement par IACodeGen

export interface DossierMedical {
  id?: number;
  dateEntree: string;
  numeroLicence: string;
  statut: string;
  medecin?: { id: number };
}

export interface DossierMedicalCreateDTO {
  dateEntree: string;
  numeroLicence: string;
  statut: string;
  medecinId: number;
}

export interface DossierMedicalUpdateDTO {
  dateEntree?: string;
  numeroLicence?: string;
  statut?: string;
  medecinId?: number;
}

export interface DossierMedicalResponseDTO {
  id: number;
  dateEntree: string;
  numeroLicence: string;
  statut: string;
  medecinId?: number;
}
