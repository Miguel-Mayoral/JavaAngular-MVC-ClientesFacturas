//==============================================================================================
// La clase ClienteService implementa la lógica de negocio de la aplicación.
// Se encarga de procesar la información de los clientes, preparar los datos
// requeridos para cada operación y coordinar la comunicación con ClienteRepository.
//
// Proceso de la clase:
// 1.- Recibe solicitudes desde ClienteController.
// 2.- Procesa y prepara la información de negocio.
// 3.- Construye objetos Cliente a partir de los datos recibidos.
// 4.- Genera identificadores únicos para nuevos registros.
// 5.- Invoca las operaciones correspondientes de ClienteRepository.
// 6.- Retorna los resultados obtenidos al ClienteController.
//==============================================================================================


package service;
import Util.UUidUtil;
import dto.ClienteRequestDto;
import model.Cliente;
import repository.ClienteRepository;


import java.util.List;

public class ClienteService {

    private ClienteRepository repo = new ClienteRepository();

    public List<Cliente> listar(){return repo.listar();}

    public Cliente buscar (String id){return repo.buscar(id);}

    public void crear(ClienteRequestDto dto){

        Cliente c = new Cliente();

        c.setIdCliente(UUidUtil.generarUUID());
        c.setNombre(dto.nombre());
        c.setaPaterno(dto.aPaterno());
        c.setaMaterno(dto.aMaterno());

        repo.crear(c);
    }

    public void actualizar (ClienteRequestDto dto){

        Cliente c = new Cliente();

        c.setNombre(dto.nombre());
        c.setaPaterno(dto.aPaterno());
        c.setaMaterno(dto.aMaterno());

        repo.actualizar(dto.idCliente(),c);
    }

    public void eliminar (String id){ repo.eliminarLogico(id);}
}
