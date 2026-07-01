import { CommonModule, isPlatformBrowser } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ChangeDetectorRef, Component, OnInit, PLATFORM_ID, inject } from '@angular/core';
import Swal from 'sweetalert2';
import { Router } from '@angular/router';

import { Factura } from '../../models/facturaModel';
import { FacturaService } from '../../services/factura-service';

@Component({
  selector: 'app-facturas-app',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './facturas-app.html',
  styleUrl: './facturas-app.css',
})
export class FacturasApp implements OnInit {
  private platformId = inject(PLATFORM_ID);
  private cdr = inject(ChangeDetectorRef);

  listaFacturas: Factura[] = [];

  nuevaFactura: Factura = {
    idCliente: '',
    montoTotal: 0,
    folio: '',
  };

  editando = false;

  // filtro para buscar facturas por cliente
  idClienteFiltro = '';

  constructor(
    private facturaService: FacturaService,
    private router: Router,
  ) {}

  ngOnInit(): void {
    if (isPlatformBrowser(this.platformId)) {
      this.obtenerFacturas();
    }
  }

  obtenerFacturas() {
    this.facturaService.listarFacturas().subscribe({
      next: (res: any) => {
        if (res && Array.isArray(res.data)) {
          this.listaFacturas = res.data;
        } else if (Array.isArray(res)) {
          this.listaFacturas = res;
        }

        this.cdr.detectChanges();
      },
      error: (err) => console.error(err),
    });
  }

  obtenerFacturasCliente() {
    if (!this.idClienteFiltro.trim()) {
      this.obtenerFacturas();
      return;
    }

    this.facturaService.listarFacturasCliente(this.idClienteFiltro).subscribe({
      next: (res: any) => {
        if (res && Array.isArray(res.data)) {
          this.listaFacturas = res.data;
        } else if (Array.isArray(res)) {
          this.listaFacturas = res;
        }

        this.cdr.detectChanges();
      },
      error: (err) => console.error(err),
    });
  }

  guardarFactura() {
    if (!this.nuevaFactura.idCliente || !this.nuevaFactura.folio) {
      Swal.fire({
        icon: 'warning',
        title: 'Campos incompletos',
        text: 'Completa todos los datos requeridos.',
      });
      return;
    }

    this.facturaService.crearFactura(this.nuevaFactura).subscribe({
      next: () => {
        Swal.fire({
          icon: 'success',
          title: 'Factura creada',
          timer: 1500,
          showConfirmButton: false,
        });

        this.obtenerFacturas();

        this.nuevaFactura = {
          idCliente: '',
          montoTotal: 0,
          folio: '',
        };
      },
      error: (err) => console.error(err),
    });
  }

  irAClientes() {
    this.router.navigate(['/clientes']);
  }

  seleccionarFactura(factura: Factura) {
    this.editando = true;

    this.nuevaFactura = { ...factura };

    this.cdr.detectChanges();
  }

  actualizarFactura() {
    this.facturaService.actualizarFactura(this.nuevaFactura).subscribe({
      next: () => {
        Swal.fire({
          icon: 'success',
          title: 'Factura actualizada',
          timer: 1500,
          showConfirmButton: false,
        });

        this.obtenerFacturas();
        this.cancelarEdicion();
      },
      error: () => {
        Swal.fire({
          icon: 'error',
          title: 'Error',
          text: 'No fue posible actualizar la factura',
        });
      },
    });
  }

  cancelarEdicion() {
    this.editando = false;

    this.nuevaFactura = {
      idCliente: '',
      montoTotal: 0,
      folio: '',
    };

    this.cdr.detectChanges();
  }

  borrarFactura(idFactura: string | undefined) {
    if (!idFactura) return;

    Swal.fire({
      title: '¿Eliminar factura?',
      text: 'Esta acción no se puede deshacer.',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonText: 'Eliminar',
    }).then((result) => {
      if (result.isConfirmed) {
        this.facturaService.eliminarFactura(idFactura).subscribe({
          next: () => {
            Swal.fire({
              icon: 'success',
              title: 'Factura eliminada',
              timer: 1500,
              showConfirmButton: false,
            });

            this.obtenerFacturas();

            if (this.nuevaFactura.idFactura === idFactura) {
              this.cancelarEdicion();
            }
          },
          error: (err) => console.error(err),
        });
      }
    });
  }
}
