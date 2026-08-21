// ─── Modèle généré automatiquement par IACodeGen

export interface MedecinGeneraliste {
  id?: number;
  username: string;
  email: string;
  role: string;
  nom: string;
  prenom: string;
  status: boolean;
  specialite: string;
  secteur: string;
  nbPatientsMax: number;
}

export interface MedecinGeneralisteCreateDTO {
  username: string;
  email: string;
  password: string;
  nom: string;
  prenom: string;
  status: boolean;
  specialite: string;
  secteur: string;
  nbPatientsMax: number;
}

export interface MedecinGeneralisteUpdateDTO {
  username?: string;
  email?: string;
  nom?: string;
  prenom?: string;
  status?: boolean;
  specialite?: string;
  secteur?: string;
  nbPatientsMax?: number;
}

export interface MedecinGeneralisteResponseDTO {
  id: number;
  username: string;
  email: string;
  role: string;
  nom: string;
  prenom: string;
  status: boolean;
  specialite: string;
  secteur: string;
  nbPatientsMax: number;
}
