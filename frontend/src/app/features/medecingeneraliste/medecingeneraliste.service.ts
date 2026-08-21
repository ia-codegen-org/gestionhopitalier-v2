import { Injectable }     from '@angular/core';
import { HttpClient }     from '@angular/common/http';
import { Observable }     from 'rxjs';
import { environment }    from '../../../environments/environment';
import {
  MedecinGeneraliste,
  MedecinGeneralisteCreateDTO,
  MedecinGeneralisteUpdateDTO,
  MedecinGeneralisteResponseDTO
} from './models/medecingeneraliste.model';

@Injectable({ providedIn: 'root' })
export class MedecinGeneralisteService {

  private readonly apiUrl = `${environment.apiUrl}/api/medecingeneraliste`;

  constructor(private readonly http: HttpClient) {}

  findAll(): Observable<MedecinGeneralisteResponseDTO[]> {
    return this.http.get<MedecinGeneralisteResponseDTO[]>(this.apiUrl);
  }

  count(): Observable<number> {
    return this.http.get<number>(`${this.apiUrl}/count`);
  }

  findById(id: number): Observable<MedecinGeneralisteResponseDTO> {
    return this.http.get<MedecinGeneralisteResponseDTO>(`${this.apiUrl}/${id}`);
  }

  create(dto: MedecinGeneralisteCreateDTO): Observable<MedecinGeneralisteResponseDTO> {
    return this.http.post<MedecinGeneralisteResponseDTO>(this.apiUrl, dto);
  }

  update(id: number, dto: MedecinGeneralisteUpdateDTO): Observable<MedecinGeneralisteResponseDTO> {
    return this.http.put<MedecinGeneralisteResponseDTO>(`${this.apiUrl}/${id}`, dto);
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
