import { Component, EventEmitter, Output } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { BeneficioApiService } from '../../api/beneficio-api.service';
import { getHttpErrorMessage } from '../../api/http-error';

@Component({
  selector: 'app-beneficio-create',
  standalone: true,
  imports: [ReactiveFormsModule],
  templateUrl: './beneficio-create.component.html',
  styleUrl: './beneficio-create.component.css'
})
export class BeneficioCreateComponent {
  @Output() created = new EventEmitter<void>();

  errorMessage: string | null = null;
  isSubmitting = false;

  form = new FormGroup({
    nome: new FormControl('', { nonNullable: true, validators: [Validators.required] }),
    descricao: new FormControl<string | null>(null),
    valor: new FormControl<number | null>(null, { validators: [Validators.required, Validators.min(0.01)] }),
    ativo: new FormControl(true, { nonNullable: true })
  });

  constructor(private readonly api: BeneficioApiService) {}

  get nome(): FormControl<string> {
    return this.form.controls.nome;
  }

  get valor(): FormControl<number | null> {
    return this.form.controls.valor;
  }

  isFieldInvalid(control: FormControl<unknown>): boolean {
    return control.invalid && (control.dirty || control.touched);
  }

  submit(): void {
    this.errorMessage = null;

    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    const valor = this.form.value.valor;
    if (valor == null) {
      this.errorMessage = 'Valor é obrigatório';
      return;
    }

    this.isSubmitting = true;
    this.api
      .create({
        nome: this.form.value.nome ?? '',
        descricao: this.form.value.descricao ?? null,
        valor,
        ativo: this.form.value.ativo ?? true
      })
      .subscribe({
        next: () => {
          this.form.reset({ nome: '', descricao: null, valor: null, ativo: true });
          this.created.emit();
        },
        error: (err) => {
          this.errorMessage = getHttpErrorMessage(err, 'Falha ao criar benefício');
          this.isSubmitting = false;
        },
        complete: () => {
          this.isSubmitting = false;
        }
      });
  }
}
