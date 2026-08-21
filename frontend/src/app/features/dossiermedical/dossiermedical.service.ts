import { Injectable }     from '@angular/core';
import { HttpClient }     from '@angular/common/http';
import { Observable }     from 'rxjs';
import { environment }    from '../../../environments/environment';
import {
  DossierMedical,
  DossierMedicalCreateDTO,
  DossierMedicalUpdateDTO,
  DossierMedicalResponseDTO
} from './models/dossiermedical.model';
import { MedecinResponseDTO } from '../medecin/models/medecin.model';

@Injectable({ providedIn: 'root' })
export class DossierMedicalService {

  private readonly apiUrl = `${environment.apiUrl}/api/dossiermedical`;

  constructor(private readonly http: HttpClient) {}

  findAll(): Observable<DossierMedicalResponseDTO[]> {
    return this.http.get<DossierMedicalResponseDTO[]>(this.apiUrl);
  }

  count(): Observable<number> {
    return this.http.get<number>(`${this.apiUrl}/count`);
  }

  findById(id: number): Observable<DossierMedicalResponseDTO> {
    return this.http.get<DossierMedicalResponseDTO>(`${this.apiUrl}/${id}`);
  }

  create(dto: DossierMedicalCreateDTO): Observable<DossierMedicalResponseDTO> {
    return this.http.post<DossierMedicalResponseDTO>(this.apiUrl, dto);
  }

  update(id: number, dto: DossierMedicalUpdateDTO): Observable<DossierMedicalResponseDTO> {
    return this.http.put<DossierMedicalResponseDTO>(`${this.apiUrl}/${id}`, dto);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  getMedecinOfDossierMedical(id: number): Observable<MedecinResponseDTO> {
    return this.http.get<MedecinResponseDTO>(`${this.apiUrl}/${id}/medecin`);
  }
}
