import { Routes } from '@angular/router';
import { CursoListComponent } from './components/curso-list/curso-list.component';
import { CursoFormComponent } from './components/curso-form/curso-form.component';
import { AlunoListComponent } from './components/aluno-list/aluno-list';
import { AlunoFormComponent } from './components/aluno-form/aluno-form';

export const routes: Routes = [
  // Rota padrão → redireciona para cursos
  { path: '', redirectTo: 'cursos', pathMatch: 'full' },

  // Rotas de Curso — não removemos nenhuma
  { path: 'cursos',             component: CursoListComponent },
  { path: 'cursos/novo',        component: CursoFormComponent },
  { path: 'cursos/editar/:id',  component: CursoFormComponent },

  // Rotas de Aluno — adicionadas sem quebrar as de Curso
  { path: 'alunos',             component: AlunoListComponent },
  { path: 'alunos/novo',        component: AlunoFormComponent },
  { path: 'alunos/editar/:id',  component: AlunoFormComponent },
];