import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { CursoService } from '../../services/curso.service';
import { Curso } from '../../models/curso.model';

@Component({
  selector: 'app-admin-cursos',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './admin-cursos.component.html',
  styleUrl: './admin-cursos.component.css'
})
export class AdminCursosComponent implements OnInit {
  cursos: Curso[] = [];
  formCurso: Curso = { nome: '', descricao: '', dataInicio: '' };
  isEditing: boolean = false;
  successMessage: string = '';
  errorMessage: string = '';

  constructor(private cursoService: CursoService) { }

  ngOnInit(): void {
    this.loadCursos();
  }

  loadCursos() {
    this.cursoService.getAll().subscribe({
      next: (data) => this.cursos = data,
      error: (err) => this.errorMessage = 'Erro ao carregar cursos: ' + (err.error || err.message)
    });
  }

submitForm() {
    this.successMessage = '';
    this.errorMessage = '';
    if (this.isEditing) {
      this.updateCurso();
    } else {
      this.addCurso();
    }
  }

  addCurso() {
    this.cursoService.create(this.formCurso).subscribe({
      next: (curso) => {
        this.successMessage = 'Curso adicionado com sucesso!';
        this.resetForm();
        this.loadCursos();
      },
      error: (err) => this.errorMessage = 'Erro ao adicionar curso: ' + (err.error || err.message)
    });
  }

  editCurso(curso: Curso) {
    this.formCurso = { ...curso };
    this.isEditing = true;
  }

  updateCurso() {
    if (this.formCurso.id) {
      this.cursoService.update(this.formCurso.id, this.formCurso).subscribe({
        next: (curso) => {
          this.successMessage = 'Curso atualizado com sucesso!';
          this.resetForm();
          this.loadCursos();
        },
        error: (err) => this.errorMessage = 'Erro ao atualizar curso: ' + (err.error || err.message)
      });
    }
  }

  deleteCurso(id: number) {
    this.successMessage = "";
    this.errorMessage = "";
    if (confirm("Tem certeza que deseja remover este curso?")) {
      this.cursoService.delete(id).subscribe({
        next: () => {
          this.successMessage = 'Curso removido com sucesso!';
          this.loadCursos();
        },
        error: (err) => this.errorMessage = 'Erro ao remover curso: ' + (err.error || err.message)
      });
    }
  }

  resetForm() {
    this.formCurso = { nome: '', descricao: '', dataInicio: '' };
    this.isEditing = false;
  }

  cancelEdit() {
    this.resetForm();
  }
}