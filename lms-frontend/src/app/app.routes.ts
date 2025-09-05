import { Routes } from '@angular/router';
import { LoginComponent } from './components/login/login.component';
import { DashboardComponent } from './components/dashboard/dashboard.component';
import { RegistroEstudanteComponent } from './components/registro-estudante/registro-estudante.component';
import { AdminCursosComponent } from './components/admin-cursos/admin-cursos.component';
import { MatriculaComponent } from './components/matricula/matricula.component';
import { TarefasComponent } from './components/tarefas/tarefas.component';

export const routes: Routes = [
  { path: '', redirectTo: '/login', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },
  { path: 'dashboard', component: DashboardComponent },
  { path: 'registro', component: RegistroEstudanteComponent },
  { path: 'admin/cursos', component: AdminCursosComponent },
  { path: 'matricula', component: MatriculaComponent },
  { path: 'tarefas', component: TarefasComponent }
];
