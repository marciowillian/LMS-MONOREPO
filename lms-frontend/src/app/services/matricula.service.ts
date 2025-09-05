import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Matricula } from '../models/matricula.model';

@Injectable({
  providedIn: 'root'
})
export class MatriculaService {
  private apiUrl = 'http://localhost:8081/api/matriculas';

  constructor(private http: HttpClient) { }

  getAll(): Observable<Matricula[]> {
    return this.http.get<Matricula[]>(this.apiUrl);
  }

  getById(id: number): Observable<Matricula> {
    return this.http.get<Matricula>(`${this.apiUrl}/${id}`);
  }

  getByEstudante(estudanteId: number): Observable<Matricula[]> {
    return this.http.get<Matricula[]>(`${this.apiUrl}/estudante/${estudanteId}`);
  }

  getByCurso(cursoId: number): Observable<Matricula[]> {
    return this.http.get<Matricula[]>(`${this.apiUrl}/curso/${cursoId}`);
  }

  create(matricula: Matricula): Observable<Matricula> {
    return this.http.post<Matricula>(this.apiUrl, matricula);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
