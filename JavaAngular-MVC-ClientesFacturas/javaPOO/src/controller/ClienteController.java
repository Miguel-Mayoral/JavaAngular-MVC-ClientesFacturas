//==============================================================================================
// La clase ClienteController actúa como intermediario entre las solicitudes
// recibidas y la lógica de negocio. Se encarga de procesar las operaciones,
// controlar excepciones y construir las respuestas JSON enviadas al cliente.
//
// Proceso de la clase:
// 1.- Recibe la solicitud desde Server.
// 2.- Obtiene y valida los datos de entrada.
// 3.- Convierte los datos recibidos al formato requerido.
// 4.- Invoca el metodo correspondiente de ClienteService.
// 5.- Procesa el resultado de la operación.
// 6.- Gestiona errores y excepciones.
// 7.- Construye la respuesta en formato JSON.
// 8.- Retorna la respuesta al Server.
//==============================================================================================


package controller;
import Util.ApiConstants;
import Util.JsonUtil;
import dto.ClienteRequestDto;
import model.Cliente;
import service.ClienteService;

public class ClienteController {

    private ClienteService service = new ClienteService();

    public String listar(){

        try{
            String data = JsonUtil.clientesToJson(service.listar());

            return "{"
                    + "\"success\":" + ApiConstants.OKSUCCESS + ","
                    + "\"mensaje\":\""+ ApiConstants.OKQUERY + "\","
                    + "\"error\":null,"
                    + "\"data\":" + data
                    + "}" ;
        }catch (Exception e){
            return "{"
                    + "\"success\":" + ApiConstants.ERRORSUCCESS + ","
                    + "\"mensaje\":\"" + ApiConstants.ERRORQUERY + "\","
                    + "\"error\":\"" + e.getMessage() + "\""
                    + "}";
        }
    }

    public String buscar (String id){

        try {
            Cliente cliente = service.buscar(id);

            if (cliente == null){
                return "{"
                        + "\"success\":" + ApiConstants.ERRORSUCCESS + ","
                        + "\"mensaje\":\"" + ApiConstants.ERRORNOTFOUND + "\","
                        + "}";
            }

            String data = JsonUtil.clienteToJson(cliente);

            return "{"
                    +"\"success\":" + ApiConstants.OKSUCCESS + ","
                    + "\"mensaje\":\"" + ApiConstants.OKFOUND + "\","
                    + "\"error\":null,"
                    + "\"data\":" +data
                    +"}";

        }catch (Exception e){
            return "{"
                    + "\"success\":" + ApiConstants.ERRORSUCCESS + ","
                    + "\"mensaje\":\"" + ApiConstants.ERRORGENERAL + "\","
                    + "}";
        }
    }

    public String crear(String body ){

        try{
            ClienteRequestDto dto = JsonUtil.jsonToClienteRequest(body);

            service.crear(dto);

            return "{"
                    + "\"success\":" + ApiConstants.OKSUCCESS + ","
                    + "\"mensaje\":\"" + ApiConstants.OKCREATE + "\""
                    + "}";
        }catch (Exception e){
            return "{"
                    + "\"success\":" + ApiConstants.ERRORSUCCESS + ","
                    + "\"mensaje\":\"" + ApiConstants.ERRORGENERAL + "\","
                    + "\"error\":\""+ e.getMessage() + "\""
                    + "}";
        }
    }

    public  String actualizar (String body ){

        try{
            ClienteRequestDto dto = JsonUtil.jsonToClienteRequest(body);

            service.actualizar(dto);

            return "{"
                    + "\"success\":" + ApiConstants.OKSUCCESS + ","
                    + "\"mensaje \":\"" + ApiConstants.OKUPDATE + "\""
                    + "}";
        }catch (Exception e){
            return "{"
                    + "\"success\":" + ApiConstants.ERRORSUCCESS + ","
                    + "\"mensaje\":\"" + ApiConstants.ERRORGENERAL + "\","
                    + "\"error\":\""+ e.getMessage() + "\""
                    + "}";
        }
    }

    public String eliminar (String id){

        try{
            service.eliminar(id);

            return "{"
                    + "\"success\":" + ApiConstants.OKSUCCESS + ","
                    + "\"mensaje \":\"" + ApiConstants.OKDELETE + "\""
                    + "}";
        }catch (Exception e){
            return "{"
                    + "\"success\":" + ApiConstants.ERRORSUCCESS + ","
                    + "\"mensaje\":\"" + ApiConstants.ERRORGENERAL + "\","
                    + "\"error\":\""+ e.getMessage() + "\""
                    + "}";
        }
    }
}
