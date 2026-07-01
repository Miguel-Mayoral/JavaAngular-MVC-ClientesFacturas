

package model;

import java.util.Date;

public class Factura {
    private String idFactura;
    private String idCliente;
    private Double montoTotal;
    private String folio;
    private Integer anio;
    private Date fechaFactura;
    private  Integer estado;

    public String getIdFactura() {return idFactura;}
    public void setIdFactura(String idFactura) {this.idFactura = idFactura;}

    public String getIdCliente() {return idCliente;}
    public void setIdCliente(String idCliente) {this.idCliente = idCliente;}

    public Double getMontoTotal() {return montoTotal;}
    public void setMontoTotal(Double montoTotal) {this.montoTotal = montoTotal;}

    public String getFolio() {return folio;}
    public void setFolio(String folio) {this.folio = folio;}

    public Integer getAnio() {return anio;}
    public void setAnio(Integer anio) {this.anio = anio;}

    public Date getFechaFactura() {return fechaFactura;}
    public void setFechaFactura(Date fechaFactura) {this.fechaFactura = fechaFactura;}

    public Integer getEstado() {return estado;}
    public void setEstado(Integer estado) {this.estado = estado;}

}