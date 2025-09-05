


import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { EstudanteService } from '../../services/estudante.service';
import { CursoService } from '../../services/curso.service';
import { TarefaService } from '../../services/tarefa.service';
import { CategoriaTarefaService } from '../../services/categoria-tarefa.service';
import { Estudante } from '../../models/estudante.model';
import { Curso } from '../../models/curso.model';
import { Tarefa } from '../../models/tarefa.model';
import { CategoriaTarefa } from '../../models/categoria-tarefa.model';

@Component({
  selector: 'app-tarefas',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './tarefas.component.html',
  styleUrl: './tarefas.component.css'
})
export class TarefasComponent implements OnInit {
  currentUserEmail: string | null = null;
  currentEstudante: Estudante | null = null;
  cursosMatriculados: Curso[] = [];
  categoriasTarefa: CategoriaTarefa[] = [];
  tarefasDoDia: Tarefa[] = [];
  
  novaTarefa: Tarefa = {
    data: new Date().toISOString().split('T')[0],
    categoriaId: 0,
    descricao: '',
    tempoGasto: '00:30',
    estudanteId: 0,
    cursoId: 0
  };

  selectedTarefa: Tarefa | null = null;
  successMessage: string = '';
  errorMessage: string = '';

  constructor(
    private estudanteService: EstudanteService,
    private cursoService: CursoService,
    private tarefaService: TarefaService,
    private categoriaTarefaService: CategoriaTarefaService
  ) { }

  ngOnInit(): void {
    this.currentUserEmail = localStorage.getItem('currentUser');
    if (this.currentUserEmail) {
      this.loadEstudanteInfo();
      this.loadCategoriasTarefa();
    }
  }

  loadEstudanteInfo() {
    if (this.currentUserEmail) {
      this.estudanteService.getByEmail(this.currentUserEmail).subscribe({
        next: (estudante) => {
          this.currentEstudante = estudante;
          if (estudante.id) {
            this.novaTarefa.estudanteId = estudante.id;
            this.loadCursosMatriculados(estudante.id);
            this.loadTarefasDoDia(estudante.id, this.novaTarefa.data);
          }
        },
        error: (err) => this.errorMessage = 'Erro ao carregar informações do estudante: ' + (err.error || err.message)
      });
    }
  }

  loadCursosMatriculados(estudanteId: number) {
    // Em um cenário real, você buscaria apenas os cursos matriculados pelo estudante.
    // Para simplificar, vamos carregar todos os cursos e filtrar no frontend.
    this.cursoService.getAll().subscribe({
      next: (cursos) => {
        this.cursosMatriculados = cursos;
        // Se o estudante tiver matrículas, você pode filtrar aqui.
        // Ex: this.matriculaService.getByEstudante(estudanteId).subscribe(matriculas => {
        //   this.cursosMatriculados = cursos.filter(c => matriculas.some(m => m.cursoId === c.id));
        // });
      },
      error: (err) => this.errorMessage = 'Erro ao carregar cursos matriculados: ' + (err.error || err.message)
    });
  }

  loadCategoriasTarefa() {
    this.categoriaTarefaService.getAll().subscribe({
      next: (categorias) => this.categoriasTarefa = categorias,
      error: (err) => this.errorMessage = 'Erro ao carregar categorias de tarefa: ' + (err.error || err.message)
    });
  }

  loadTarefasDoDia(estudanteId: number, data: string) {
    this.tarefaService.getByEstudanteAndData(estudanteId, data).subscribe({
      next: (tarefas) => this.tarefasDoDia = tarefas,
      error: (err) => this.errorMessage = 'Erro ao carregar tarefas do dia: ' + (err.error || err.message)
    });
  }

  addTarefa() {
    this.successMessage = '';
    this.errorMessage = '';

    if (!this.novaTarefa.estudanteId || !this.novaTarefa.cursoId || !this.novaTarefa.categoriaId || !this.novaTarefa.descricao || !this.novaTarefa.tempoGasto) {
      this.errorMessage = 'Por favor, preencha todos os campos obrigatórios.';
      return;
    }

    this.tarefaService.create(this.novaTarefa).subscribe({
      next: (tarefa) => {
        this.successMessage = 'Tarefa adicionada com sucesso!';
        this.novaTarefa.descricao = ''; // Limpa a descrição para nova tarefa
        if (this.currentEstudante && this.currentEstudante.id) {
          this.loadTarefasDoDia(this.currentEstudante.id, this.novaTarefa.data);
        }
      },
      error: (err) => this.errorMessage = 'Erro ao adicionar tarefa: ' + (err.error || err.message)
    });
  }

  editTarefa(tarefa: Tarefa) {
    this.selectedTarefa = { ...tarefa }; // Cria uma cópia para edição
  }

  updateTarefa() {
    if (this.selectedTarefa && this.selectedTarefa.id) {
      this.successMessage = '';
      this.errorMessage = '';
      this.tarefaService.update(this.selectedTarefa.id, this.selectedTarefa).subscribe({
        next: (tarefa) => {
          this.successMessage = 'Tarefa atualizada com sucesso!';
          this.selectedTarefa = null;
          if (this.currentEstudante && this.currentEstudante.id) {
            this.loadTarefasDoDia(this.currentEstudante.id, this.novaTarefa.data);
          }
        },
        error: (err) => this.errorMessage = 'Erro ao atualizar tarefa: ' + (err.error || err.message)
      });
    }
  }

  deleteTarefa(id: number) {
    this.successMessage = '';
    this.errorMessage = '';
    if (confirm('Tem certeza que deseja remover esta tarefa?')) {
      this.tarefaService.delete(id).subscribe({
        next: () => {
          this.successMessage = 'Tarefa removida com sucesso!';
          if (this.currentEstudante && this.currentEstudante.id) {
            this.loadTarefasDoDia(this.currentEstudante.id, this.novaTarefa.data);
          }
        },
        error: (err) => this.errorMessage = 'Erro ao remover tarefa: ' + (err.error || err.message)
      });
    }
  }

  cancelEdit() {
    this.selectedTarefa = null;
  }

  onDateChange() {
    if (this.currentEstudante && this.currentEstudante.id && this.novaTarefa.data) {
      this.loadTarefasDoDia(this.currentEstudante.id, this.novaTarefa.data);
    }
  }
}

