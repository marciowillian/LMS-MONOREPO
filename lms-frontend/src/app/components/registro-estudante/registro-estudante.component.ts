import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { EstudanteService } from '../../services/estudante.service';
import { Estudante } from '../../models/estudante.model';

@Component({
  selector: 'app-registro-estudante',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './registro-estudante.component.html',
  styleUrl: './registro-estudante.component.css'
})
export class RegistroEstudanteComponent {
  estudante: Estudante = {
    primeiroNome: '',
    ultimoNome: '',
    dataNascimento: '',
    email: '',
    telefone: ''
  };
  successMessage: string = '';
  errorMessage: string = '';

  constructor(private estudanteService: EstudanteService, private router: Router) { }

  register() {
    this.successMessage = '';
    this.errorMessage = '';

    this.estudanteService.create(this.estudante).subscribe({
      next: (res) => {
        this.successMessage = 'Estudante registrado com sucesso!';
        this.estudante = {
          primeiroNome: '',
          ultimoNome: '',
          dataNascimento: '',
          email: '',
          telefone: ''
        };
        // Opcional: redirecionar para a página de login após o registro
        this.router.navigate(['/login']);
      },
      error: (err) => {
        this.errorMessage = err.error || 'Erro ao registrar estudante.';
      }
    });
  }
}
