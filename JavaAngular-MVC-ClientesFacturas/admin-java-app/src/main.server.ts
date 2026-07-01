// Punto de entrada para el renderizado del lado del servidor (SSR) en Angular.
// Inicia la aplicación con el componente raíz y la configuración del servidor,
// permitiendo generar HTML en el servidor antes de enviarlo al navegador.


import { BootstrapContext, bootstrapApplication } from '@angular/platform-browser';
import { App } from './app/app';
import { config } from './app/app.config.server';

const bootstrap = (context: BootstrapContext) =>
    bootstrapApplication(App, config, context);

export default bootstrap;
