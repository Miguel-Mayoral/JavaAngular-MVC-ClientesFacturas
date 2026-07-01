// Componente raíz de la aplicación Angular. Define el punto principal de la interfaz,
// carga el RouterOutlet para manejar la navegación entre vistas y declara el estado inicial de la app.

import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('admin-java-app');
}
