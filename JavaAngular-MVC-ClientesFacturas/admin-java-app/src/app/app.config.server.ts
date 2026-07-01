// Configuración de Angular SSR (Server Side Rendering) que habilita el renderizado
// de la aplicación en el servidor y combina la configuración principal con las rutas
// del servidor para mejorar la carga inicial y el rendimiento.

import { mergeApplicationConfig, ApplicationConfig } from '@angular/core';
import { provideServerRendering, withRoutes } from '@angular/ssr';
import { appConfig } from './app.config';
import { serverRoutes } from './app.routes.server';

const serverConfig: ApplicationConfig = {
  providers: [
    provideServerRendering(withRoutes(serverRoutes))
  ]
};

export const config = mergeApplicationConfig(appConfig, serverConfig);
