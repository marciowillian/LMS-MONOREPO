import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { EstudanteService } from '../../services/estudante.service';
import { CursoService } from '../../services/curso.service';
import { MatriculaService } from '../../services/matricula.service';
import { Estudante } from '../../models/estudante.model';
import { Curso } from '../../models/curso.model';
import { Matricula } from '../../models/matricula.model';

@Component({
  selector: 'app-matricula',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './matricula.component.html',
  styleUrl: './matricula.component.css'
})
export class MatriculaComponent implements OnInit {
  currentUserEmail: string | null = null;
  currentEstudante: Estudante | null = null;
  cursosDisponiveis: Curso[] = [];
  minhasMatriculas: Matricula[] = [];
  selectedCursoId: number | null = null;
  successMessage: string = '';
  errorMessage: string = '';

  constructor(
    private estudanteService: EstudanteService,
    private cursoService: CursoService,
    private matriculaService: MatriculaService
  ) { }

  ngOnInit(): void {
    this.currentUserEmail = localStorage.getItem('currentUser');
    if (this.currentUserEmail) {
      this.loadEstudanteInfo();
      this.loadCursosDisponiveis();
    }
  }

  loadEstudanteInfo() {
    if (this.currentUserEmail) {
      this.estudanteService.getByEmail(this.currentUserEmail).subscribe({
        next: (estudante) => {
          this.currentEstudante = estudante;
          if (estudante.id) {
            this.loadMinhasMatriculas(estudante.id);
          }
        },
        error: (err) => this.errorMessage = 'Erro ao carregar informações do estudante: ' + (err.error || err.message)
      });
    }
  }

  loadCursosDisponiveis() {
    this.cursoService.getAll().subscribe({
      next: (cursos) => this.cursosDisponiveis = cursos,
      error: (err) => this.errorMessage = 'Erro ao carregar cursos disponíveis: ' + (err.error || err.message)
    });
  }

  loadMinhasMatriculas(estudanteId: number) {
    this.matriculaService.getByEstudante(estudanteId).subscribe({
      next: (matriculas) => {
        this.minhasMatriculas = matriculas;
      },
      error: (err) => this.errorMessage = 'Erro ao carregar minhas matrículas: ' + (err.error || err.message)
    });
  }

  matricularCurso() {
    this.successMessage = '';
    this.errorMessage = '';

    if (!this.currentEstudante || !this.currentEstudante.id || !this.selectedCursoId) {
      this.errorMessage = 'Selecione um curso e certifique-se de que suas informações de estudante estão carregadas.';
      return;
    }

    const novaMatricula: Matricula = {
      estudanteId: this.currentEstudante.id,
      cursoId: this.selectedCursoId,
      dataMatricula: new Date().toISOString().split('T')[0] // Data atual
    };

    this.matriculaService.create(novaMatricula).subscribe({
      next: (res) => {
        this.successMessage = 'Matrícula realizada com sucesso!';
        this.selectedCursoId = null;
        if (this.currentEstudante && this.currentEstudante.id) {
          this.loadMinhasMatriculas(this.currentEstudante.id);
        }
      },
      error: (err) => {
        this.errorMessage = err.error || 'Erro ao matricular no curso.';
      }
    });
  }

  cancelarMatricula(matriculaId: number) {
    this.successMessage = '';
    this.errorMessage = '';

    if (confirm('Tem certeza que deseja cancelar esta matrícula?')) {
      this.matriculaService.delete(matriculaId).subscribe({
        next: () => {
          this.successMessage = 'Matrícula cancelada com sucesso!';
          if (this.currentEstudante && this.currentEstudante.id) {
            this.loadMinhasMatriculas(this.currentEstudante.id);
          }
        },
        error: (err) => this.errorMessage = 'Erro ao cancelar matrícula: ' + (err.error || err.message)
      });
    }
  }
}