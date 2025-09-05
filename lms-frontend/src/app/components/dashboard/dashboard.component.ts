import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { EstudanteService } from '../../services/estudante.service';
import { CursoService } from '../../services/curso.service';
import { MatriculaService } from '../../services/matricula.service';
import { TarefaService } from '../../services/tarefa.service';
import { Estudante } from '../../models/estudante.model';
import { Curso } from '../../models/curso.model';
import { Matricula } from '../../models/matricula.model';
import { Tarefa } from '../../models/tarefa.model';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.css']
})
export class DashboardComponent implements OnInit {
  currentUser: string | null = null;
  userRole: string | null = null;
  estudanteInfo: Estudante | null = null;
  cursosMatriculados: Curso[] = [];
  tarefasRecentes: Tarefa[] = [];
  todosCursos: Curso[] = [];
  todosEstudantes: Estudante[] = [];

  constructor(
    private router: Router,
    private estudanteService: EstudanteService,
    private cursoService: CursoService,
    private matriculaService: MatriculaService,
    private tarefaService: TarefaService
  ) { }

  ngOnInit(): void {
    this.currentUser = localStorage.getItem('currentUser');
    this.userRole = localStorage.getItem('userRole');

    if (!this.currentUser || !this.userRole) {
      this.router.navigate(['/login']);
      return;
    }

    if (this.userRole === 'estudante') {
      this.loadEstudanteDashboard();
    } else if (this.userRole === 'admin') {
      this.loadAdminDashboard();
    }
  }

  loadEstudanteDashboard() {
    if (this.currentUser) {
      this.estudanteService.getByEmail(this.currentUser).subscribe({
        next: (estudante) => {
          this.estudanteInfo = estudante;
          if (estudante.id) {
            this.matriculaService.getByEstudante(estudante.id).subscribe({
              next: (matriculas) => {
                const cursoIds = matriculas.map(m => m.cursoId);
                cursoIds.forEach(cursoId => {
                  this.cursoService.getById(cursoId).subscribe(curso => {
                    if (curso) {
                      this.cursosMatriculados.push(curso);
                    }
                  });
                });
              },
              error: (err) => console.error('Erro ao carregar matrículas:', err)
            });

            this.tarefaService.getByEstudante(estudante.id).subscribe({
              next: (tarefas) => {
                this.tarefasRecentes = tarefas.slice(0, 5); // Exibir as 5 tarefas mais recentes
              },
              error: (err) => console.error('Erro ao carregar tarefas:', err)
            });
          }
        },
        error: (err) => console.error('Erro ao carregar informações do estudante:', err)
      });
    }
  }

  loadAdminDashboard() {
    this.cursoService.getAll().subscribe({
      next: (cursos) => this.todosCursos = cursos,
      error: (err) => console.error('Erro ao carregar cursos:', err)
    });

    this.estudanteService.getAll().subscribe({
      next: (estudantes) => this.todosEstudantes = estudantes,
      error: (err) => console.error('Erro ao carregar estudantes:', err)
    });
  }
}
