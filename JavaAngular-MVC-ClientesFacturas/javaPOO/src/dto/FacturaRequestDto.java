
package dto;

public record FacturaRequestDto(
        String idFactura,
        String idCliente,
        Double montoTotal,
        String folio
){


}

