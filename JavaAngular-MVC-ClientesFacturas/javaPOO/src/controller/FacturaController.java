package controller;


import Util.ApiConstants;
import Util.JsonUtil;
import dto.FacturaRequestDto;
import service.FacturaService;
import model.Factura;

public class FacturaController {

    private FacturaService service = new FacturaService();

    public String listar(){

        try{
            String data = JsonUtil.facturasToJson(
                    service.listar()
            );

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

    public String listarCliente(String id){

        try{
            String data = JsonUtil.facturasToJson(
                    service.listarCliente( id)
            );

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
            Factura facturas = service.buscar(id);

            if (facturas == null){
                return "{"
                        + "\"success\":" + ApiConstants.ERRORSUCCESS + ","
                        + "\"mensaje\":\"" + ApiConstants.ERRORNOTFOUND + "\","
                        + "}";
            }

            String data = JsonUtil.facturaToJson(facturas);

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
            FacturaRequestDto dto =
                    JsonUtil.jsonToFacturaRequest(body);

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
            FacturaRequestDto dto =
                    JsonUtil.jsonToFacturaRequest(body);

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


