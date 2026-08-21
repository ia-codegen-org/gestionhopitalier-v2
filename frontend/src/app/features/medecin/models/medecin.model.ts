// ─── Modèle généré automatiquement par IACodeGen

export interface Medecin {
  id?: number;
  username: string;
  email: string;
  role: string;
  nom: string;
  prenom: string;
  status: boolean;
  specialite: string;
  serviceHospitalier?: { id: number };
  rendezVous?: { id: number }[];
  salles?: { id: number }[];
  dossierMedical?: { id: number };
  nbRendezVous?: number;
}

export interface MedecinCreateDTO {
  username: string;
  email: string;
  password: string;
  nom: string;
  prenom: string;
  status: boolean;
  specialite: string;
  serviceHospitalierId: number;
  dossierMedicalId: number;
}

export interface MedecinUpdateDTO {
  username?: string;
  email?: string;
  nom?: string;
  prenom?: string;
  status?: boolean;
  specialite?: string;
  serviceHospitalierId?: number;
  dossierMedicalId?: number;
}

export interface MedecinResponseDTO {
  id: number;
  username: string;
  email: string;
  role: string;
  nom: string;
  prenom: string;
  status: boolean;
  specialite: string;
  serviceHospitalierId?: number;
  rendezVousIds?: number[];
  sallesIds?: number[];
  dossierMedicalId?: number;
  nbRendezVous?: number;
}
