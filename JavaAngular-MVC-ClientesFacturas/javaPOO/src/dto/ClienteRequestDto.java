//==============================================================================================
// La clase ClienteRequestDto representa una estructura de datos utilizada
// para transferir la información de un cliente dentro de la aplicación.
//
// Proceso de la clase:
// 1.- Recibe los datos de entrada de un cliente.
// 2.- Agrupa la información en una única estructura.
// 3.- Facilita el intercambio de datos entre capas.
// 4.- Proporciona acceso a sus atributos.
//==============================================================================================

package dto;

public record ClienteRequestDto(
        String idCliente,
        String nombre,
        String aPaterno,
        String aMaterno
){


}