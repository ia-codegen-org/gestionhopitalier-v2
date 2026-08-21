import { Injectable }     from '@angular/core';
import { HttpClient }     from '@angular/common/http';
import { Observable }     from 'rxjs';
import { environment }    from '../../../environments/environment';
import {
  Medecin,
  MedecinCreateDTO,
  MedecinUpdateDTO,
  MedecinResponseDTO
} from './models/medecin.model';
import { ServiceHospitalierResponseDTO } from '../servicehospitalier/models/servicehospitalier.model';
import { RendezVousResponseDTO } from '../rendezvous/models/rendezvous.model';
import { SalleResponseDTO } from '../salle/models/salle.model';
import { DossierMedicalResponseDTO } from '../dossiermedical/models/dossiermedical.model';

@Injectable({ providedIn: 'root' })
export class MedecinService {

  private readonly apiUrl = `${environment.apiUrl}/api/medecin`;

  constructor(private readonly http: HttpClient) {}

  findAll(): Observable<MedecinResponseDTO[]> {
    return this.http.get<MedecinResponseDTO[]>(this.apiUrl);
  }

  count(): Observable<number> {
    return this.http.get<number>(`${this.apiUrl}/count`);
  }

  findById(id: number): Observable<MedecinResponseDTO> {
    return this.http.get<MedecinResponseDTO>(`${this.apiUrl}/${id}`);
  }

  create(dto: MedecinCreateDTO): Observable<MedecinResponseDTO> {
    return this.http.post<MedecinResponseDTO>(this.apiUrl, dto);
  }

  update(id: number, dto: MedecinUpdateDTO): Observable<MedecinResponseDTO> {
    return this.http.put<MedecinResponseDTO>(`${this.apiUrl}/${id}`, dto);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  getByServiceHospitalier(servicehospitalierId: number): Observable<MedecinResponseDTO[]> {
    return this.http.get<MedecinResponseDTO[]>(`${this.apiUrl}/servicehospitalier/${servicehospitalierId}`);
  }

  getRendezVousOfMedecin(id: number): Observable<RendezVousResponseDTO[]> {
    return this.http.get<RendezVousResponseDTO[]>(`${this.apiUrl}/${id}/rendezVous`);
  }

  getSallesOfMedecin(id: number): Observable<SalleResponseDTO[]> {
    return this.http.get<SalleResponseDTO[]>(`${this.apiUrl}/${id}/salles`);
  }

  addSalleToMedecin(entityId: number, targetId: number): Observable<void> {
    return this.http.post<void>(
      `${this.apiUrl}/${entityId}/salles/${targetId}`, {});
  }

  removeSalleFromMedecin(entityId: number, targetId: number): Observable<void> {
    return this.http.delete<void>(
      `${this.apiUrl}/${entityId}/salles/${targetId}`);
  }

  getDossierMedicalOfMedecin(id: number): Observable<DossierMedicalResponseDTO> {
    return this.http.get<DossierMedicalResponseDTO>(`${this.apiUrl}/${id}/dossiermedical`);
  }

  blockUser(id: number): Observable<void> {
    return this.http.patch<void>(
      `${environment.apiUrl}/auth/users/${id}/block`, {});
  }

  unblockUser(id: number): Observable<void> {
    return this.http.patch<void>(
      `${environment.apiUrl}/auth/users/${id}/unblock`, {});
  }
}
