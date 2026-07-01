// Configuración de rutas para renderizado en servidor (SSR) en Angular.
// Define que todas las rutas se pre-rendericen, generando HTML estático en
// el servidor para mejorar rendimiento y carga inicial.
import { RenderMode, ServerRoute } from '@angular/ssr';

export const serverRoutes: ServerRoute[] = [
  {
    path: '**',
    renderMode: RenderMode.Prerender
  }
];
