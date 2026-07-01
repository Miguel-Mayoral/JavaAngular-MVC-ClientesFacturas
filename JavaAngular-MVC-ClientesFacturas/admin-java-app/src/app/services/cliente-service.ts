// Servicio Angular encargado de la comunicación con el backend (API REST en Java)
// para la gestión de clientes.
// Permite realizar operaciones CRUD mediante peticiones HTTP.

import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Cliente } from '../models/clienteModel';

@Injectable({
  providedIn: 'root',
})
export class ClienteService {
  //URL del servidor java
  private apiUrl = 'http://localhost:8080/api/clientes';

  constructor(private http: HttpClient) {}

  //1.listar (GET)
  listarClientes(): Observable<Cliente[]> {
    return this.http.get<Cliente[]>(`${this.apiUrl}/list`);
  }

  //2.Buscar por id(get con query param)
  buscarCliente(id: string): Observable<Cliente> {
    return this.http.get<Cliente>(`${this.apiUrl}/?id=${id}`);
  }

  //3.crear (post con body)
  crearCliente(cliente: Cliente): Observable<any> {
    return this.http.post(`${this.apiUrl}/create`, cliente);
  }

  //4.actualizar (put con body)
  actualizarCliente(cliente: Cliente): Observable<any> {
    return this.http.put(`${this.apiUrl}/update`, cliente);
  }

  //5.ELIMINAR (DELETE con Query Param)
  eliminarCliente(id: string): Observable<any> {
    return this.http.delete(`${this.apiUrl}/delete?id=${id}`);
  }
}
