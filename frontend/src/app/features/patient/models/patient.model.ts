// ─── Modèle généré automatiquement par IACodeGen

export interface Patient {
  id?: number;
  username: string;
  email: string;
  role: string;
  nom: string;
  prenom: string;
  dateNaissance: string;
  rendezVous?: { id: number }[];
}

export interface PatientCreateDTO {
  username: string;
  email: string;
  password: string;
  nom: string;
  prenom: string;
  dateNaissance: string;
}

export interface PatientUpdateDTO {
  username?: string;
  email?: string;
  nom?: string;
  prenom?: string;
  dateNaissance?: string;
}

export interface PatientResponseDTO {
  id: number;
  username: string;
  email: string;
  role: string;
  nom: string;
  prenom: string;
  dateNaissance: string;
  rendezVousIds?: number[];
}
