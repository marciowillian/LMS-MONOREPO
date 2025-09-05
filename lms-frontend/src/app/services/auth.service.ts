import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { tap, catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private apiUrl = 'http://localhost:8081/api/auth';

  constructor(private http: HttpClient) { }

  login(email: string, password: string): Observable<any> {
    localStorage.setItem('currentUser', email);
    localStorage.setItem('currentPassword', password);
    const headers = new HttpHeaders({
      'Content-Type': 'application/json'
    });

    const body = { email, password };
    console.log('Fazendo requisição de login:', body);
    console.log('URL:', `${this.apiUrl}/login`);

    return this.http.post(`${this.apiUrl}/login`, body, {
      headers,
      responseType: 'text'
    }).pipe(
      tap(response => {
        console.log('Resposta de login bem-sucedida:', response);
      }),
      catchError(error => {
        console.error('Erro detalhado no login:', error);
        console.error('Status:', error.status);
        console.error('Message:', error.message);
        console.error('Error body:', error.error);
        return throwError(() => error);
      })
    );
  }
}
