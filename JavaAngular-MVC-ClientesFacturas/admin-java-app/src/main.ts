// Punto de entrada de la aplicación Angular. Inicia (bootstrap) la app principal,
// aplicando la configuración global y montando el componente raíz en el navegador.
import { bootstrapApplication } from '@angular/platform-browser';
import { appConfig } from './app/app.config';
import { App } from './app/app';
import 'zone.js';

bootstrapApplication(App, appConfig)
  .catch((err) => console.error(err));
