import { Injectable }     from '@angular/core';
import { HttpClient }     from '@angular/common/http';
import { Observable }     from 'rxjs';
import { environment }    from '../../../environments/environment';
import {
  MedecinSpecialiste,
  MedecinSpecialisteCreateDTO,
  MedecinSpecialisteUpdateDTO,
  MedecinSpecialisteResponseDTO
} from './models/medecinspecialiste.model';

@Injectable({ providedIn: 'root' })
export class MedecinSpecialisteService {

  private readonly apiUrl = `${environment.apiUrl}/api/medecinspecialiste`;

  constructor(private readonly http: HttpClient) {}

  findAll(): Observable<MedecinSpecialisteResponseDTO[]> {
    return this.http.get<MedecinSpecialisteResponseDTO[]>(this.apiUrl);
  }

  count(): Observable<number> {
    return this.http.get<number>(`${this.apiUrl}/count`);
  }

  findById(id: number): Observable<MedecinSpecialisteResponseDTO> {
    return this.http.get<MedecinSpecialisteResponseDTO>(`${this.apiUrl}/${id}`);
  }

  create(dto: MedecinSpecialisteCreateDTO): Observable<MedecinSpecialisteResponseDTO> {
    return this.http.post<MedecinSpecialisteResponseDTO>(this.apiUrl, dto);
  }

  update(id: number, dto: MedecinSpecialisteUpdateDTO): Observable<MedecinSpecialisteResponseDTO> {
    return this.http.put<MedecinSpecialisteResponseDTO>(`${this.apiUrl}/${id}`, dto);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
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
