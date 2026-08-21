// ─── Modèle généré automatiquement par IACodeGen

export interface ServiceHospitalier {
  id?: number;
  nom: string;
  description?: string;
  medecins?: { id: number }[];
  salles?: { id: number }[];
}

export interface ServiceHospitalierCreateDTO {
  nom: string;
  description?: string;
}

export interface ServiceHospitalierUpdateDTO {
  nom?: string;
  description?: string;
}

export interface ServiceHospitalierResponseDTO {
  id: number;
  nom: string;
  description: string;
  medecinsIds?: number[];
  sallesIds?: number[];
}
