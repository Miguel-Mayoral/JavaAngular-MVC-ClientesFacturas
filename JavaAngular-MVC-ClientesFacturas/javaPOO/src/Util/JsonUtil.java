//==============================================================================================
// La clase JsonUtil es una clase utilitaria para la conversión de datos JSON.
// Se encarga de transformar objetos de la aplicación a formato JSON y de
// convertir datos JSON recibidos en objetos utilizables por el sistema.
//
// Su objetivo es facilitar el intercambio de información entre la aplicación
// y los clientes que consumen la API.
//==============================================================================================

package Util;
import dto.ClienteRequestDto;
import dto.FacturaRequestDto;
import model.Cliente;
import model.Factura;

import java.util.List;

public class JsonUtil {
    public static String clienteToJson(Cliente c){

        return "{"
                + "\"idCliente\":\""+c.getIdCliente()+"\","
                + "\"nombre\":\""+c.getNombre()+"\","
                +"\"aPaterno\":\""+c.getaPaterno()+"\","
                +"\"aMaterno\":\""+c.getaMaterno()+"\""
                +"}";
    }

    public static String clientesToJson (List<Cliente> clientes){

        StringBuilder json = new StringBuilder("[");

        for(int i=0;i<clientes.size();i++){

            json.append(clienteToJson(clientes.get(i)));

            if(i<clientes.size()-1)
                json.append(",");
        }

        json.append("]");

        return json.toString();
    }

    public static ClienteRequestDto jsonToClienteRequest(String body){

        body = body.replace("{","")
                .replace("}","")
                .replace("\"","");
        String[] parts = body.split(",");

        String id = null;
        String nombre = null;
        String aPaterno = null;
        String aMaterno = null;

        for (String p : parts){

            String[] kv = p.split(":");

            String key = kv[0].trim();
            String values = kv[1].trim();

            switch (key){

                case "idCliente":
                    id = values;
                    break;

                case "nombre":
                    nombre = values;
                    break;

                case "aPaterno":
                    aPaterno = values;
                    break;
                case "aMaterno":
                    aMaterno = values;
                    break;
            }
        }


        return new ClienteRequestDto(
                id,
                nombre,
                aPaterno,
                aMaterno
        );
    }







    public static String facturaToJson(Factura f){

        return "{"
                + "\"idFactura\":\""+f.getIdFactura()+"\","
                + "\"idCliente\":\""+f.getIdCliente()+"\","
                +"\"montoTotal\":\""+f.getMontoTotal()+"\","
                +"\"folio\":\""+f.getFolio()+"\","
                +"\"anio\":\""+f.getAnio()+"\","
                +"\"fechaFactura\":\""+f.getFechaFactura()+"\""
                +"}";
    }

    public static String facturasToJson (List<Factura> facturas){

        StringBuilder json = new StringBuilder("[");

        for(int i=0;i<facturas.size();i++){

            json.append(facturaToJson(facturas.get(i)));

            if(i<facturas.size()-1)
                json.append(",");
        }

        json.append("]");

        return json.toString();
    }

    public static FacturaRequestDto jsonToFacturaRequest(String body){

        body = body.replace("{","")
                .replace("}","")
                .replace("\"","");
        String[] parts = body.split(",");

        String idFactura = null;
        String idCliente = null;
        Double montoTotal= 0.0;
        String folio = null;

        for (String p : parts){

            String[] kv = p.split(":");

            String key = kv[0].trim();
            String values = kv[1].trim();

            switch (key){

                case "idFactura":
                    idFactura = values;
                    break;

                case "idCliente":
                    idCliente = values;
                    break;

                case "montoTotal":
                    montoTotal = Double.valueOf(values);
                    break;

                case "folio":
                    folio = values;
                    break;
            }
        }


        return new FacturaRequestDto(
                idFactura,
                idCliente,
                montoTotal,
                folio
        );
    }
}
