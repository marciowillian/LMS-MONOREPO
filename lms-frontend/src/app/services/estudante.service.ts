import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Estudante } from '../models/estudante.model';

@Injectable({
  providedIn: 'root'
})
export class EstudanteService {
  private apiUrl = 'http://localhost:8081/api/estudantes';

  constructor(private http: HttpClient) { }

  getAll(): Observable<Estudante[]> {
    return this.http.get<Estudante[]>(this.apiUrl);
  }

  getById(id: number): Observable<Estudante> {
    return this.http.get<Estudante>(`${this.apiUrl}/${id}`);
  }

  getByEmail(email: string): Observable<Estudante> {
    return this.http.get<Estudante>(`${this.apiUrl}/email/${email}`, {      withCredentials: true
    });
}

  create(estudante: Estudante): Observable<Estudante> {
    return this.http.post<Estudante>(this.apiUrl, estudante);
  }

  update(id: number, estudante: Estudante): Observable<Estudante> {
    return this.http.put<Estudante>(`${this.apiUrl}/${id}`, estudante);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  countMatriculas(id: number): Observable<number> {
    return this.http.get<number>(`${this.apiUrl}/${id}/matriculas/count`);
  }
}
