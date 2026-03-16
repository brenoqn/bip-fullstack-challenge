import { Component, EventEmitter, Output } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { BeneficioApiService } from '../../api/beneficio-api.service';
import { getHttpErrorMessage } from '../../api/http-error';

@Component({
  selector: 'app-beneficio-transfer',
  standalone: true,
  imports: [ReactiveFormsModule],
  templateUrl: './beneficio-transfer.component.html',
  styleUrl: './beneficio-transfer.component.css'
})
export class BeneficioTransferComponent {
  @Output() transferred = new EventEmitter<void>();

  errorMessage: string | null = null;
  isSubmitting = false;

  form = new FormGroup({
    fromId: new FormControl<number | null>(null, { validators: [Validators.required, Validators.min(1)] }),
    toId: new FormControl<number | null>(null, { validators: [Validators.required, Validators.min(1)] }),
    amount: new FormControl<number | null>(null, { validators: [Validators.required, Validators.min(0.01)] })
  });

  constructor(private readonly api: BeneficioApiService) {}

  get fromId(): FormControl<number | null> {
    return this.form.controls.fromId;
  }

  get toId(): FormControl<number | null> {
    return this.form.controls.toId;
  }

  get amount(): FormControl<number | null> {
    return this.form.controls.amount;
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

    const fromId = this.form.value.fromId;
    const toId = this.form.value.toId;
    const amount = this.form.value.amount;

    if (fromId == null || toId == null || amount == null) {
      this.errorMessage = 'Campos obrigatórios ausentes';
      return;
    }

    this.isSubmitting = true;
    this.api.transfer({ fromId, toId, amount }).subscribe({
      next: () => {
        this.transferred.emit();
      },
      error: (err) => {
        this.errorMessage = getHttpErrorMessage(err, 'Falha ao transferir');
        this.isSubmitting = false;
      },
      complete: () => {
        this.isSubmitting = false;
      }
    });
  }
}
