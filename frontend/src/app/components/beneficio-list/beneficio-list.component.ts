import { Component, Input, OnChanges, OnInit, SimpleChanges } from '@angular/core';
import { CommonModule, CurrencyPipe } from '@angular/common';
import { BeneficioApiService } from '../../api/beneficio-api.service';
import { getHttpErrorMessage } from '../../api/http-error';
import { Beneficio } from '../../models/beneficio.model';

@Component({
  selector: 'app-beneficio-list',
  standalone: true,
  imports: [CommonModule, CurrencyPipe],
  templateUrl: './beneficio-list.component.html',
  styleUrl: './beneficio-list.component.css'
})
export class BeneficioListComponent implements OnInit, OnChanges {
  @Input() refreshKey = 0;

  beneficios: Beneficio[] = [];
  errorMessage: string | null = null;
  isLoading = false;

  constructor(private readonly api: BeneficioApiService) {}

  ngOnInit(): void {
    this.load();
  }

  ngOnChanges(changes: SimpleChanges): void {
    if (changes['refreshKey'] && !changes['refreshKey'].firstChange) {
      this.load();
    }
  }

  load(): void {
    this.errorMessage = null;
    this.isLoading = true;

    this.api.list().subscribe({
      next: (items) => {
        this.beneficios = items;
      },
      error: (err) => {
        this.errorMessage = getHttpErrorMessage(err, 'Falha ao carregar benefícios');
        this.isLoading = false;
      },
      complete: () => {
        this.isLoading = false;
      }
    });
  }

  delete(id: number): void {
    this.errorMessage = null;
    this.api.delete(id).subscribe({
      next: () => this.load(),
      error: (err) => {
        this.errorMessage = getHttpErrorMessage(err, 'Falha ao remover benefício');
      }
    });
  }
}
