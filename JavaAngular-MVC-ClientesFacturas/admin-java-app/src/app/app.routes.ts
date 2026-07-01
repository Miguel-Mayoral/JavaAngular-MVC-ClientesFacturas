// Configuración de rutas de la aplicación Angular. Define la navegación entre vistas,
// redirigiendo la ruta base al módulo de clientes y cargando el componente principal
// de gestión de clientes.

import { Routes } from '@angular/router';
import { ClientesApp } from './components/clientes-app/clientes-app';
import { FacturasApp } from './components/facturas-app/facturas-app';

export const routes: Routes = [
  { path: 'clientes', component: ClientesApp }, // Módulo de clientes
  { path: 'facturas', component: FacturasApp }, // Módulo de facturas

  // Redirección inicial
  { path: '', redirectTo: '/clientes', pathMatch: 'full' },
  { path: '**', redirectTo: '/clientes' }, // Ruta no encontrada
];
