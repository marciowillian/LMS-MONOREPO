import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
  username = '';
  password = '';
  errorMessage = '';

  constructor(private router: Router, private authService: AuthService) { }

  login() {
    this.authService.login(this.username, this.password).subscribe({
      next: (response) => {
        console.log('Login bem-sucedido:', response);
        localStorage.setItem('currentUser', this.username);
        localStorage.setItem('currentPassword', this.password);

        //Solução temporaria, necessario retorno do back com as roles
        if(this.username == "admin") {
          localStorage.setItem('userRole', 'admin')
        } else {
          localStorage.setItem('userRole', 'estudante');
        }
        this.router.navigate(['/dashboard']);
      },
      error: (error) => {
        console.error('Erro no login:', error);
        this.errorMessage = 'Usuário ou senha inválidos.';
      }
    });
  }
}
