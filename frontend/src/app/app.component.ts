import { Component } from '@angular/core';
import { BeneficioCreateComponent } from './components/beneficio-create/beneficio-create.component';
import { BeneficioListComponent } from './components/beneficio-list/beneficio-list.component';
import { BeneficioTransferComponent } from './components/beneficio-transfer/beneficio-transfer.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [BeneficioCreateComponent, BeneficioTransferComponent, BeneficioListComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  refreshKey = 0;

  handleChanged(): void {
    this.refreshKey++;
  }
}
