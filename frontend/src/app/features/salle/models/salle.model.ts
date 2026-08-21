// ─── Modèle généré automatiquement par IACodeGen

export interface Salle {
  id?: number;
  nom: string;
  capaciteMax: number;
  serviceHospitalier?: { id: number };
  medecins?: { id: number }[];
}

export interface SalleCreateDTO {
  nom: string;
  capaciteMax: number;
  serviceHospitalierId: number;
}

export interface SalleUpdateDTO {
  nom?: string;
  capaciteMax?: number;
  serviceHospitalierId?: number;
}

export interface SalleResponseDTO {
  id: number;
  nom: string;
  capaciteMax: number;
  serviceHospitalierId?: number;
  medecinsIds?: number[];
}
