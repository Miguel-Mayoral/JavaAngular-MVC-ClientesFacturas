    //==============================================================================================
    //  La clase Server es el punto de entrada de la aplicación.
    //  Se encarga de iniciar el servidor HTTP, definir los endpoints de la API,
    //  validar las peticiones recibidas, enviar las solicitudes al ClienteController y
    //  devolver respuestas JSON al cliente.
    //
    //  Proceso de la clase:
    //  1.- Inicia el servidor en el puerto 8080.
    //  2.- Registra los endpoints de la API.
    //  3.- Recibe peticiones HTTP.
    //  4.- Valida el metodo y configura los permisos de acceso
    //  5.- Obtiene parámetros o datos enviados por el cliente.
    //  6.- Invoca el metodo ClienteController.
    //  7.- Envía la respuesta JSON al cliente.
    //==============================================================================================
    
    
    import com.sun.net.httpserver.HttpExchange;
    import com.sun.net.httpserver.HttpServer;
    import controller.ClienteController;
    import controller.FacturaController;

    import java.io.IOException;
    import java.io.InputStream;
    import java.io.OutputStream;
    import java.net.InetSocketAddress;
    
    public class Server {
    
        public static void main(String[] args) throws Exception {
    
            HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
            ClienteController controllerCliente = new ClienteController();
            FacturaController controllerFactura = new FacturaController();
    
            //LISTAR CLIENTES
            server.createContext("/api/clientes/list",exchange ->  {
    
                 if (!isMethod(exchange,"GET")) return;
    
                 String response = controllerCliente.listar();
                 sendResponse(exchange,response);
            });
    
            //BUSCAR CLIENTE
            server.createContext("/api/clientes/",exchange -> {
    
                if (!isMethod(exchange,"GET")) return;
    
                String id = getQueryParam(exchange,"id");
    
                if(id == null){
                    sendResponse(exchange, jsonError("ID requerido"));
                    return;
                }
    
                String response = controllerCliente.buscar(id);
                sendResponse(exchange,response);
            });
    
            //CREAR CLIENTE
            server.createContext("/api/clientes/create",exchange -> {
    
                if (!isMethod(exchange,"POST")) return;
    
                String body = getBody(exchange);
    
                String response = controllerCliente.crear(body);
                sendResponse(exchange,response);
            });
    
            //ACTUALIZAR CLIENTE
            server.createContext("/api/clientes/update",exchange -> {
    
                if (!isMethod(exchange,"PUT")) return;
    
                String body = getBody(exchange);
    
                String response = controllerCliente.actualizar(body);
                sendResponse(exchange,response);
            });
    
            //ELIMINAR CLIENTE
            server.createContext("/api/clientes/delete",exchange -> {
    
                if (!isMethod(exchange,"DELETE")) return;
    
                String id = getQueryParam(exchange,"id");
    
                if(id == null){
                    sendResponse(exchange,jsonError("ID requerido"));
                    return;
                }
    
                String response = controllerCliente.eliminar(id);
                sendResponse(exchange,response);
            });


            //LISTAR Facturas
            server.createContext("/api/facturas/list",exchange ->  {

                if (!isMethod(exchange,"GET")) return;

                String response = controllerFactura.listar();
                sendResponse(exchange,response);
            });

            //LISTAR por cliente
            server.createContext("/api/facturas/listCliente",exchange ->  {

                if (!isMethod(exchange,"GET")) return;

                String id = getQueryParam(exchange,"id");

                if(id == null){
                    sendResponse(exchange, jsonError("ID cliente requerido"));
                    return;
                }

                String response = controllerFactura.listarCliente(id);
                sendResponse(exchange,response);
            });


            //BUSCAR Facturas
            server.createContext("/api/facturas/",exchange -> {

                if (!isMethod(exchange,"GET")) return;

                String id = getQueryParam(exchange,"id");

                if(id == null){
                    sendResponse(exchange, jsonError("ID requerido"));
                    return;
                }

                String response = controllerFactura.buscar(id);
                sendResponse(exchange,response);
            });

            //CREAR Facturas
            server.createContext("/api/facturas/create",exchange -> {

                if (!isMethod(exchange,"POST")) return;

                String body = getBody(exchange);

                String response = controllerFactura.crear(body);
                sendResponse(exchange,response);
            });

            //ACTUALIZAR Facturas
            server.createContext("/api/facturas/update",exchange -> {

                if (!isMethod(exchange,"PUT")) return;

                String body = getBody(exchange);

                String response = controllerFactura.actualizar(body);
                sendResponse(exchange,response);
            });

            //ELIMINAR Facturas
            server.createContext("/api/facturas/delete",exchange -> {

                if (!isMethod(exchange,"DELETE")) return;

                String id = getQueryParam(exchange,"id");

                if(id == null){
                    sendResponse(exchange,jsonError("ID requerido"));
                    return;
                }

                String response = controllerFactura.eliminar(id);
                sendResponse(exchange,response);
            });

    
            server.start();
            System.out.println("Servidor iniciado en puerto 8080");
        }


        //======================
        // HELPERS
        //======================
    
        private static void sendResponse(HttpExchange exchange,String response ) throws IOException{
    
            int statusCode = response.contains("\"success\":false")? 400 : 200;
    
            exchange.getResponseHeaders().add("Content-Type","application/json");
            exchange.sendResponseHeaders(statusCode, response.getBytes().length);
    
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
    
        private static boolean isMethod(HttpExchange exchange, String method) throws IOException{
    
            //1- Configurar cabeceras cors para todas las peticiones (incluyendo option)
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin","http://localhost:4200");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods","GET,POST,PUT,DELETE,OPTION");
            exchange.getResponseHeaders().add("Access-Control-Allow-Headers","Content-Type, Authorization");
    
            //2- si es una petiticion preflight (options), respondemos 200 ok de inmediato
            if (exchange.getRequestMethod().equalsIgnoreCase("OPTIONS")){
                exchange.sendResponseHeaders(200,-1);//-1 significa que no hay cuerpo en la respuesta
                exchange.close();
                return false; //Detiene el flujo aqui, el navegador ya tiene "permiso"
            }
    
            //3-validacion del metodo esperando (get,post, etc.)
            if (!exchange.getRequestMethod().equalsIgnoreCase(method)){
                sendResponse(exchange,jsonError("Metodo no permitido"));//-1 significa que no hay cuerpo en la respuesta
                return false; //Detiene el flujo aqui, el navegador ya tiene "permiso"
            }
            return  true;
        }
    
        private static String getBody (HttpExchange exchange) throws IOException{
            InputStream is = exchange.getRequestBody();
            return new String(is.readAllBytes());
        }
    
        private static String getQueryParam(HttpExchange exchange,String param){
    
            String query = exchange.getRequestURI().getQuery();
    
            if (query == null) return null;
    
            String [] params = query.split("&");
    
            for (String p : params){
                String[] keyValues = p.split("=");
                if(keyValues.length == 2 && keyValues[0].equals(param)){
                    return keyValues[1];
                }
            }
    
            return null;
        }
    
        private static String jsonError (String mensaje){
            return "{"
                    + "\"success\":false,"
                    + "\"mensaje\":\"" + mensaje + "\""
                    + "}";
        }
    }