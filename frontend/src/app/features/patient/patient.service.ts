import { Injectable }     from '@angular/core';
import { HttpClient }     from '@angular/common/http';
import { Observable }     from 'rxjs';
import { environment }    from '../../../environments/environment';
import {
  Patient,
  PatientCreateDTO,
  PatientUpdateDTO,
  PatientResponseDTO
} from './models/patient.model';
import { RendezVousResponseDTO } from '../rendezvous/models/rendezvous.model';

@Injectable({ providedIn: 'root' })
export class PatientService {

  private readonly apiUrl = `${environment.apiUrl}/api/patient`;

  constructor(private readonly http: HttpClient) {}

  findAll(): Observable<PatientResponseDTO[]> {
    return this.http.get<PatientResponseDTO[]>(this.apiUrl);
  }

  count(): Observable<number> {
    return this.http.get<number>(`${this.apiUrl}/count`);
  }

  findById(id: number): Observable<PatientResponseDTO> {
    return this.http.get<PatientResponseDTO>(`${this.apiUrl}/${id}`);
  }

  create(dto: PatientCreateDTO): Observable<PatientResponseDTO> {
    return this.http.post<PatientResponseDTO>(this.apiUrl, dto);
  }

  update(id: number, dto: PatientUpdateDTO): Observable<PatientResponseDTO> {
    return this.http.put<PatientResponseDTO>(`${this.apiUrl}/${id}`, dto);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  getRendezVousOfPatient(id: number): Observable<RendezVousResponseDTO[]> {
    return this.http.get<RendezVousResponseDTO[]>(`${this.apiUrl}/${id}/rendezVous`);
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
