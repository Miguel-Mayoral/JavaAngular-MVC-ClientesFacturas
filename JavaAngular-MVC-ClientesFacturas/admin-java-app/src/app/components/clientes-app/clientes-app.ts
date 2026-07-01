
// Componente principal de gestión de clientes.
// Maneja operaciones CRUD (crear, leer, actualizar y eliminar)
// conectándose al backend mediante ClienteService.
// Controla también el estado del formulario (modo edición o creación)
// y actualiza la interfaz dinámicamente.

import { CommonModule, isPlatformBrowser} from '@angular/common';
import { FormsModule } from '@angular/forms';
import  {Cliente } from '../../models/clienteModel';
import { ClienteService } from '../../services/cliente-service';
import { ChangeDetectorRef, Component, OnInit, PLATFORM_ID, inject } from '@angular/core';
import Swal from 'sweetalert2';
import { Router } from '@angular/router';


@Component({
  selector: 'app-clientes-app',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './clientes-app.html',
  styleUrl: './clientes-app.css',
})
export class ClientesApp implements OnInit {
  //Inyecciones mediante la funcion nativa de Angular
  private platformId = inject(PLATFORM_ID);
  private cdr = inject(ChangeDetectorRef);

  listaCliente: Cliente[] = [];
  nuevoCliente: Cliente = { nombre: '', aPaterno: '', aMaterno: '' };
  //Nueva variable para controlar el estado del formulario
  editando: boolean = false;

  constructor(
    private clienteService: ClienteService,
    private router: Router,
  ) {}

  ngOnInit(): void {
    //1.evitamos colisiones asincronas en el procesador de renderizado de Angular
    if (isPlatformBrowser(this.platformId)) {
      this.obtenerClientes();
    }
  }

  obtenerClientes() {
    this.clienteService.listarClientes().subscribe({
      next: (res: any) => {
        if (res && Array.isArray(res.data)) {
          this.listaCliente = res.data;
        } else if (Array.isArray(res)) {
          this.listaCliente = res;
        } else {
          console.error('la API no devlolvio el formato esperado en .data');
        }
        this.cdr.detectChanges();
      },
      error: (err) => console.error('Error al traer clientes', err),
    });
  }

  guardarCliente() {
    if (!this.nuevoCliente.nombre || !this.nuevoCliente.aPaterno) {
      Swal.fire({
        icon: 'warning',
        title: 'Campos incompletos',
        text: 'Por favor, llena al menos el nombre y apellidos.',
        confirmButtonColor: '#0d6efd',
      });
      return;
    }

    this.clienteService.crearCliente(this.nuevoCliente).subscribe({
      next: (res) => {
        Swal.fire({
          icon: 'success',
          title: '¡buen trabajo',
          text: 'Cliente creado con exito',
          timer: 2000,
          showConfirmButton: false,
        });
        this.obtenerClientes();
        this.nuevoCliente = { nombre: '', aPaterno: '', aMaterno: '' };
      },
      error: (err) => console.error(err),
    });
  }

  // 1. metodo para cargar los datos del cliente en el fondo del formulario
  seleccionarCliente(cliente: Cliente) {
    this.editando = true;
    //clonamos el objeto para evitar modificar la tabla directamente mientras escriben
    this.nuevoCliente = { ...cliente };
    this.cdr.detectChanges();
  }

  //2.Metodo para enviar la actualizacion al endpoint put de java
  actualizarCliente() {
    this.clienteService.actualizarCliente(this.nuevoCliente).subscribe({
      next: (res) => {
        Swal.fire({
          icon: 'success',
          title: '¡Actualizado!',
          text: 'El cliente se modifico correctamente',
          timer: 2000,
          showConfirmButton: false,
        });

        this.obtenerClientes();
        this.cancelarEdicion();
      },
      error: (err) => {
        Swal.fire({
          icon: 'error',
          title: 'Error',
          text: 'No se pudo actualizar el cliente.',
        });
      },
    });
  }

  cancelarEdicion() {
    this.editando = false;
    this.nuevoCliente = { nombre: '', aPaterno: '', aMaterno: '' };

    //4. limpia los campos visualmente al instante
    this.cdr.detectChanges();
  }

  irAFacturas() {
    this.router.navigate(['/facturas']);
  }

  borrarCliente(idCliente: string | undefined) {
    if (!idCliente) return;

    Swal.fire({
      title: '¿Estás seguro?',
      text: 'Esta acción no se puede deshacer en la base de datos.',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#dc3545',
      cancelButtonColor: '#6c757d',
      confirmButtonText: 'Sí, eliminar',
      cancelButtonText: 'Cancelar',
    }).then((result) => {
      if (result.isConfirmed) {
        this.clienteService.eliminarCliente(idCliente).subscribe({
          next: () => {
            Swal.fire({
              icon: 'success',
              title: 'Eliminado',
              text: 'El cliente ha sido borrado del sistema',
              timer: 1500,
              showConfirmButton: false,
            });

            this.obtenerClientes();

            if (this.nuevoCliente.idCliente == idCliente) {
              this.cancelarEdicion();
            }
          },
          error: (err) => console.error(err),
        });
      }
    });
  }
}
