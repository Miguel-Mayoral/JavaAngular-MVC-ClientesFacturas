export interface Factura {
  idFactura?: string;
  idCliente: string;
  montoTotal: number;
  folio: string;
}

export interface ApiResponse {
  success: boolean;
  mensaje?: string;
}
