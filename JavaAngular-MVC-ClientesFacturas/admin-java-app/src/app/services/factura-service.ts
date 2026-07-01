// Servicio Angular encargado de la comunicación con el backend (API REST en Java)
// para la gestión de facturas.

import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Factura, ApiResponse } from '../models/facturaModel';

@Injectable({
  providedIn: 'root',
})
export class FacturaService {

  // URL del servidor Java
  private apiUrl = 'http://localhost:8080/api/facturas';

  constructor(private http: HttpClient) {}

  // 1. Listar todas las facturas
  listarFacturas(): Observable<Factura[]> {
    return this.http.get<Factura[]>(`${this.apiUrl}/list`);
  }

  // 2. Listar facturas de un cliente
  listarFacturasCliente(idCliente: string): Observable<Factura[]> {
    return this.http.get<Factura[]>(
      `${this.apiUrl}/listCliente/?id=${idCliente}`
    );
  }

  // 3. Buscar factura por ID
  buscarFactura(id: string): Observable<Factura> {
    return this.http.get<Factura>(
      `${this.apiUrl}/?id=${id}`
    );
  }

  // 4. Crear factura
  crearFactura(factura: Factura): Observable<ApiResponse> {
    return this.http.post<ApiResponse>(
      `${this.apiUrl}/create`,
      factura
    );
  }

  // 5. Actualizar factura
  actualizarFactura(factura: Factura): Observable<ApiResponse> {
    return this.http.put<ApiResponse>(
      `${this.apiUrl}/update`,
      factura
    );
  }

  // 6. Eliminar factura
  eliminarFactura(id: string): Observable<ApiResponse> {
    return this.http.delete<ApiResponse>(
      `${this.apiUrl}/delete?id=${id}`
    );
  }
}
