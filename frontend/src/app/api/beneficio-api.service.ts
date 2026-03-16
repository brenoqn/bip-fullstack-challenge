import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Beneficio, CreateBeneficioPayload, TransferPayload, UpdateBeneficioPayload } from '../models/beneficio.model';

@Injectable({ providedIn: 'root' })
export class BeneficioApiService {
  private readonly baseUrl = '/api/v1/beneficios';

  constructor(private readonly http: HttpClient) {}

  list(): Observable<Beneficio[]> {
    return this.http.get<Beneficio[]>(this.baseUrl);
  }

  getById(id: number): Observable<Beneficio> {
    return this.http.get<Beneficio>(`${this.baseUrl}/${id}`);
  }

  create(payload: CreateBeneficioPayload): Observable<Beneficio> {
    return this.http.post<Beneficio>(this.baseUrl, payload);
  }

  update(id: number, payload: UpdateBeneficioPayload): Observable<Beneficio> {
    return this.http.put<Beneficio>(`${this.baseUrl}/${id}`, payload);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }

  transfer(payload: TransferPayload): Observable<void> {
    return this.http.post<void>(`${this.baseUrl}/transfer`, payload);
  }
}
