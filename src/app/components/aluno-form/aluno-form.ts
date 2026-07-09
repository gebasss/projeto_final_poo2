import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatSelectModule } from '@angular/material/select';
import { AlunoService } from '../../services/aluno.service';

@Component({
  selector: 'app-aluno-form',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatFormFieldModule,
    MatInputModule,
    MatButtonModule,
    MatSelectModule   // necessário para o mat-select de sexo
  ],
  templateUrl: './aluno-form.html',
  styleUrl: './aluno-form.scss'
})
export class AlunoFormComponent implements OnInit {

  form!: FormGroup;
  idAluno?: number;
  modoEdicao = false;

  constructor(
    private fb: FormBuilder,
    private alunoService: AlunoService,
    private route: ActivatedRoute,
    private router: Router
  ) { }

  ngOnInit(): void {
    this.form = this.fb.group({
      nome:    ['', [Validators.required, Validators.minLength(3)]],
      sexo:    ['', Validators.required],
      dt_nasc: ['', Validators.required]
    });

    // Se a rota tiver um :id, estamos em modo edição
    const idParam = this.route.snapshot.paramMap.get('id');
    if (idParam) {
      this.modoEdicao = true;
      this.idAluno = Number(idParam);

      this.alunoService.getById(this.idAluno).subscribe({
        next: (aluno) => {
          // patchValue preenche o formulário com os dados do aluno
          // dt_nasc vem do backend como timestamp — convertemos para
          // formato yyyy-MM-dd que o input type="date" entende
          this.form.patchValue({
            nome:    aluno.nome,
            sexo:    aluno.sexo,
            dt_nasc: this.formatarData(aluno.dt_nasc)
          });
        },
        error: (err) => console.error('Erro ao carregar aluno', err)
      });
    }
  }

  // Converte "2000-06-15T00:00:00.000Z" → "2000-06-15"
  // para o input type="date" exibir corretamente
  formatarData(data: string): string {
    if (!data) return '';
    return new Date(data).toISOString().substring(0, 10);
  }

  salvar(): void {
    if (this.form.invalid) return;

    const aluno = this.form.value;

    const operacao = this.modoEdicao
      ? this.alunoService.update(this.idAluno!, aluno)
      : this.alunoService.create(aluno);

    operacao.subscribe({
      next: () => this.router.navigate(['/alunos']),
      error: (err) => console.error('Erro ao salvar aluno', err)
    });
  }

  cancelar(): void {
    this.router.navigate(['/alunos']);
  }
}