// ─── Modèle généré automatiquement par IACodeGen

export interface MedecinSpecialiste {
  id?: number;
  username: string;
  email: string;
  role: string;
  nom: string;
  prenom: string;
  status: boolean;
  specialite: string;
  sousSpecialite: string;
  tarifConsultation: number;
}

export interface MedecinSpecialisteCreateDTO {
  username: string;
  email: string;
  password: string;
  nom: string;
  prenom: string;
  status: boolean;
  specialite: string;
  sousSpecialite: string;
  tarifConsultation: number;
}

export interface MedecinSpecialisteUpdateDTO {
  username?: string;
  email?: string;
  nom?: string;
  prenom?: string;
  status?: boolean;
  specialite?: string;
  sousSpecialite?: string;
  tarifConsultation?: number;
}

export interface MedecinSpecialisteResponseDTO {
  id: number;
  username: string;
  email: string;
  role: string;
  nom: string;
  prenom: string;
  status: boolean;
  specialite: string;
  sousSpecialite: string;
  tarifConsultation: number;
}
