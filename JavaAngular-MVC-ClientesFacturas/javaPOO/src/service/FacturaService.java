
package service;

import Util.UUidUtil;
import dto.FacturaRequestDto;
import repository.FacturaRepository;
import model.Factura;

import java.util.List;

public class FacturaService {

    private FacturaRepository repo = new FacturaRepository();

    public List<Factura> listar(){return repo.listar();}

    public List<Factura> listarCliente(String id){return repo.listarCliente(id);}

    public Factura buscar (String id){return repo.buscar(id);}

    public void crear(FacturaRequestDto dto){

        Factura f = new Factura();

        f.setIdFactura(UUidUtil.generarUUID());
        f.setIdCliente(dto.idCliente());
        f.setMontoTotal(dto.montoTotal());
        f.setFolio(dto.folio());

        repo.crear(f);
    }

    public void actualizar (FacturaRequestDto dto){

        Factura f = new Factura();

        f.setMontoTotal(dto.montoTotal());
        f.setFolio(dto.folio());

        repo.actualizar(dto.idFactura(),f);
    }

    public void eliminar (String id){ repo.eliminarLogico(id);}
}



