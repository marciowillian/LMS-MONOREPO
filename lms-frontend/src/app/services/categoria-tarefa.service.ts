import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { CategoriaTarefa } from '../models/categoria-tarefa.model';

@Injectable({
  providedIn: 'root'
})
export class CategoriaTarefaService {
  private apiUrl = 'http://localhost:8081/api/categorias';

  constructor(private http: HttpClient) { }

  getAll(): Observable<CategoriaTarefa[]> {
    return this.http.get<CategoriaTarefa[]>(this.apiUrl);
  }

  getById(id: number): Observable<CategoriaTarefa> {
    return this.http.get<CategoriaTarefa>(`${this.apiUrl}/${id}`);
  }

  getByNome(nome: string): Observable<CategoriaTarefa> {
    return this.http.get<CategoriaTarefa>(`${this.apiUrl}/nome/${nome}`);
  }
}
