/*
  Interfaces de modelo de datos que define la estructura de los objetos utilizados en la aplicación.
  "Cliente" representa la entidad principal que se maneja en el sistema,
  mientras que "ApiResponse" estandariza el formato de respuesta del backend.

  Su objetivo es asegurar consistencia en el intercambio de datos entre
  el frontend (Angular) y la API, evitando errores de tipado y estructuras
  incorrectas.
*/
export interface Cliente{
  idCliente?: string;
  nombre: string;
  aPaterno: string;
  aMaterno: string;
}

export interface ApiResponse{
  success: boolean;
  mensaje?: string;
}
