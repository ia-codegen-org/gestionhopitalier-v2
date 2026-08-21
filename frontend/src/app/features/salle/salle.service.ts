import { Injectable }     from '@angular/core';
import { HttpClient }     from '@angular/common/http';
import { Observable }     from 'rxjs';
import { environment }    from '../../../environments/environment';
import {
  Salle,
  SalleCreateDTO,
  SalleUpdateDTO,
  SalleResponseDTO
} from './models/salle.model';
import { ServiceHospitalierResponseDTO } from '../servicehospitalier/models/servicehospitalier.model';
import { MedecinResponseDTO } from '../medecin/models/medecin.model';

@Injectable({ providedIn: 'root' })
export class SalleService {

  private readonly apiUrl = `${environment.apiUrl}/api/salle`;

  constructor(private readonly http: HttpClient) {}

  findAll(): Observable<SalleResponseDTO[]> {
    return this.http.get<SalleResponseDTO[]>(this.apiUrl);
  }

  count(): Observable<number> {
    return this.http.get<number>(`${this.apiUrl}/count`);
  }

  findById(id: number): Observable<SalleResponseDTO> {
    return this.http.get<SalleResponseDTO>(`${this.apiUrl}/${id}`);
  }

  create(dto: SalleCreateDTO): Observable<SalleResponseDTO> {
    return this.http.post<SalleResponseDTO>(this.apiUrl, dto);
  }

  update(id: number, dto: SalleUpdateDTO): Observable<SalleResponseDTO> {
    return this.http.put<SalleResponseDTO>(`${this.apiUrl}/${id}`, dto);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  getByServiceHospitalier(servicehospitalierId: number): Observable<SalleResponseDTO[]> {
    return this.http.get<SalleResponseDTO[]>(`${this.apiUrl}/servicehospitalier/${servicehospitalierId}`);
  }

  getMedecinsOfSalle(id: number): Observable<MedecinResponseDTO[]> {
    return this.http.get<MedecinResponseDTO[]>(`${this.apiUrl}/${id}/medecins`);
  }

  addMedecinToSalle(entityId: number, targetId: number): Observable<void> {
    return this.http.post<void>(
      `${environment.apiUrl}/api/medecin/${targetId}/salles/${entityId}`, {});
  }

  removeMedecinFromSalle(entityId: number, targetId: number): Observable<void> {
    return this.http.delete<void>(
      `${environment.apiUrl}/api/medecin/${targetId}/salles/${entityId}`);
  }
}
