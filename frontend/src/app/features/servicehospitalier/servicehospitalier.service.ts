import { Injectable }     from '@angular/core';
import { HttpClient }     from '@angular/common/http';
import { Observable }     from 'rxjs';
import { environment }    from '../../../environments/environment';
import {
  ServiceHospitalier,
  ServiceHospitalierCreateDTO,
  ServiceHospitalierUpdateDTO,
  ServiceHospitalierResponseDTO
} from './models/servicehospitalier.model';
import { MedecinResponseDTO } from '../medecin/models/medecin.model';
import { SalleResponseDTO } from '../salle/models/salle.model';

@Injectable({ providedIn: 'root' })
export class ServiceHospitalierService {

  private readonly apiUrl = `${environment.apiUrl}/api/servicehospitalier`;

  constructor(private readonly http: HttpClient) {}

  findAll(): Observable<ServiceHospitalierResponseDTO[]> {
    return this.http.get<ServiceHospitalierResponseDTO[]>(this.apiUrl);
  }

  count(): Observable<number> {
    return this.http.get<number>(`${this.apiUrl}/count`);
  }

  findById(id: number): Observable<ServiceHospitalierResponseDTO> {
    return this.http.get<ServiceHospitalierResponseDTO>(`${this.apiUrl}/${id}`);
  }

  create(dto: ServiceHospitalierCreateDTO): Observable<ServiceHospitalierResponseDTO> {
    return this.http.post<ServiceHospitalierResponseDTO>(this.apiUrl, dto);
  }

  update(id: number, dto: ServiceHospitalierUpdateDTO): Observable<ServiceHospitalierResponseDTO> {
    return this.http.put<ServiceHospitalierResponseDTO>(`${this.apiUrl}/${id}`, dto);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  getMedecinsOfServiceHospitalier(id: number): Observable<MedecinResponseDTO[]> {
    return this.http.get<MedecinResponseDTO[]>(`${this.apiUrl}/${id}/medecins`);
  }

  getSallesOfServiceHospitalier(id: number): Observable<SalleResponseDTO[]> {
    return this.http.get<SalleResponseDTO[]>(`${this.apiUrl}/${id}/salles`);
  }
}
