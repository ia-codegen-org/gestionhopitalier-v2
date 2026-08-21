// ─── Modèle généré automatiquement par IACodeGen

export interface RendezVous {
  id?: number;
  date: string;
  heure: string;
  medecin?: { id: number };
  patient?: { id: number };
}

export interface RendezVousCreateDTO {
  date: string;
  heure: string;
  medecinId: number;
  patientId: number;
}

export interface RendezVousUpdateDTO {
  date?: string;
  heure?: string;
  medecinId?: number;
  patientId?: number;
}

export interface RendezVousResponseDTO {
  id: number;
  date: string;
  heure: string;
  medecinId?: number;
  patientId?: number;
}
