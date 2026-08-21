import { Injectable }     from '@angular/core';
import { HttpClient }     from '@angular/common/http';
import { Observable }     from 'rxjs';
import { environment }    from '../../../environments/environment';
import {
  RendezVous,
  RendezVousCreateDTO,
  RendezVousUpdateDTO,
  RendezVousResponseDTO
} from './models/rendezvous.model';
import { MedecinResponseDTO } from '../medecin/models/medecin.model';
import { PatientResponseDTO } from '../patient/models/patient.model';

@Injectable({ providedIn: 'root' })
export class RendezVousService {

  private readonly apiUrl = `${environment.apiUrl}/api/rendezvous`;

  constructor(private readonly http: HttpClient) {}

  findAll(): Observable<RendezVousResponseDTO[]> {
    return this.http.get<RendezVousResponseDTO[]>(this.apiUrl);
  }

  count(): Observable<number> {
    return this.http.get<number>(`${this.apiUrl}/count`);
  }

  findById(id: number): Observable<RendezVousResponseDTO> {
    return this.http.get<RendezVousResponseDTO>(`${this.apiUrl}/${id}`);
  }

  create(dto: RendezVousCreateDTO): Observable<RendezVousResponseDTO> {
    return this.http.post<RendezVousResponseDTO>(this.apiUrl, dto);
  }

  update(id: number, dto: RendezVousUpdateDTO): Observable<RendezVousResponseDTO> {
    return this.http.put<RendezVousResponseDTO>(`${this.apiUrl}/${id}`, dto);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  getByMedecin(medecinId: number): Observable<RendezVousResponseDTO[]> {
    return this.http.get<RendezVousResponseDTO[]>(`${this.apiUrl}/medecin/${medecinId}`);
  }

  getByPatient(patientId: number): Observable<RendezVousResponseDTO[]> {
    return this.http.get<RendezVousResponseDTO[]>(`${this.apiUrl}/patient/${patientId}`);
  }
}
