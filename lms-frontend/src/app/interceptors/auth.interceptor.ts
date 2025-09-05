import { Injectable } from '@angular/core';
import { HttpEvent, HttpHandler, HttpInterceptor, HttpRequest } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable()
export class AuthInterceptor implements HttpInterceptor {

  constructor() { }

  intercept(req: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {
    // Pegar usuário e senha do localStorage
    const username = localStorage.getItem('currentUser');
    const password = localStorage.getItem('currentPassword');
    let authReq = req;

    if (username && password) {
      console.log("Usuario: " + username);
      console.log("Senha: " + password);
      const headers = req.headers.set('Authorization', 'Basic ' + btoa(`${username}:${password}`));
      authReq = req.clone({ headers });
      console.log('Header Authorization adicionado:', headers.get('Authorization'));
    }

    return next.handle(authReq);
  }
}
