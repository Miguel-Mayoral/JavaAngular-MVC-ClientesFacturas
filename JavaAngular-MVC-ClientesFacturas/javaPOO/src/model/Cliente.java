//==============================================================================================
// La clase Cliente representa el modelo de datos de la aplicación.
// Se encarga de definir y almacenar la información asociada a un cliente.
//
// Proceso de la clase:
// 1.- Define los atributos que conforman un cliente.
// 2.- Almacena la información de cada registro.
// 3.- Proporciona métodos de acceso y modificación de datos.
// 4.- Permite representar registros como objetos Cliente
//==============================================================================================


package model;
import java.util.Date;

public class Cliente {
    private String idCliente;
    private String nombre;
    private String aPaterno;
    private String aMaterno;
    private  Date fechaAlta;
    private  Integer estado;

    public String getIdCliente(){return idCliente;}
    public void setIdCliente(String idCliente){ this.idCliente = idCliente;}

    public String getNombre(){return nombre;}
    public void setNombre(String nombre){ this.nombre = nombre;}

    public String getaPaterno(){return aPaterno;}
    public void setaPaterno(String aPaterno){ this.aPaterno = aPaterno;}

    public String getaMaterno(){return aMaterno;}
    public void setaMaterno(String aMaterno){ this.aMaterno = aMaterno;}

    public Date getFechaAlta(){return fechaAlta;}
    public void setFechaAlta(Date fechaAlta){ this.fechaAlta = fechaAlta;}

    public Integer getEstado(){return estado;}
    public void setEstado(Integer estado){ this.estado = estado;}
}
