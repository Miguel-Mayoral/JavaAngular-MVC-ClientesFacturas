
package repository;

import connection.OracleConnection;
import model.Factura;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


public class FacturaRepository {

    public List<Factura> listar() {
        List<Factura> lista = new ArrayList<>();

        try {

            Connection conn = OracleConnection.getInstance().getConnection();

            String sql = """
                    SELECT ID_FACTURA,
                    ID_CLIENTE,MONTO_TOTAL,FOLIO,ANIO,FECHA_FACTURA,ESTADO
                    FROM FACTURAS
                    WHERE ESTADO = 1 
                    """;

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Factura f = new Factura();

                f.setIdFactura(rs.getString("ID_FACTURA"));
                f.setIdCliente(rs.getString("ID_CLIENTE"));
                f.setMontoTotal(rs.getDouble("MONTO_TOTAL"));
                f.setFolio(rs.getString("FOLIO"));
                f.setAnio(rs.getInt("ANIO"));
                f.setFechaFactura(rs.getDate("FECHA_FACTURA"));
                f.setEstado(rs.getInt("ESTADO"));

                lista.add(f);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }


    public List<Factura> listarCliente(String id) {
        List<Factura> lista = new ArrayList<>();

        try {

            Connection conn = OracleConnection.getInstance().getConnection();

            String sql = """
                    SELECT ID_FACTURA,
                    ID_CLIENTE,MONTO_TOTAL,FOLIO,ANIO,FECHA_FACTURA,ESTADO
                    FROM FACTURAS
                    WHERE ID_CLIENTE = ? 
                    """;

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1,id);
            //Statement st = conn.createStatement();
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Factura f = new Factura();

                f.setIdFactura(rs.getString("ID_FACTURA"));
                f.setIdCliente(rs.getString("ID_CLIENTE"));
                f.setMontoTotal(rs.getDouble("MONTO_TOTAL"));
                f.setFolio(rs.getString("FOLIO"));
                f.setAnio(rs.getInt("ANIO"));
                f.setFechaFactura(rs.getDate("FECHA_FACTURA"));
                f.setEstado(rs.getInt("ESTADO"));

                lista.add(f);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public void crear(Factura f) {
        try {
            Connection conn = OracleConnection.getInstance().getConnection();

            String sql = """
                    INSERT INTO FACTURAS
                    (ID_FACTURA,ID_CLIENTE,MONTO_TOTAL,FOLIO,ESTADO)
                    VALUES (?,?,?,?,1)
                    """;

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, f.getIdFactura());
            ps.setString(2, f.getIdCliente());
            ps.setDouble(3, f.getMontoTotal());
            ps.setString(4, f.getFolio());

            System.out.println("SQL: " + sql);
            System.out.println("param 1 ID_FACTURA: " + f.getIdFactura());
            System.out.println("param 2 ID_CLIENTE: " + f.getIdCliente());
            System.out.println("param 3 MONTO_TOTAL: " + f.getMontoTotal());
            System.out.println("param 4 FOLIO: " + f.getFolio());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public Factura buscar (String id){
        try{

            Connection conn = OracleConnection.getInstance().getConnection();

            String sql = """
                    SELECT ID_FACTURA,
                    ID_CLIENTE,MONTO_TOTAL,FOLIO,ANIO,FECHA_FACTURA,ESTADO
                    FROM FACTURAS
                    WHERE ID_FACTURA = ?
                    AND ESTADO = 1
                    """;

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1,id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                Factura f = new Factura();

                f.setIdFactura(rs.getString("ID_FACTURA"));
                f.setIdCliente(rs.getString("ID_CLIENTE"));
                f.setMontoTotal(rs.getDouble("MONTO_TOTAL"));
                f.setFolio(rs.getString("FOLIO"));
                f.setAnio(rs.getInt("ANIO"));
                f.setFechaFactura(rs.getDate("FECHA_FACTURA"));
                f.setEstado(rs.getInt("ESTADO"));

                return f;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    public void actualizar (String id, Factura f){

        try{

            Connection conn = OracleConnection.getInstance().getConnection();

            String sql = """
                    UPDATE FACTURAS
                    SET MONTO_TOTAL=?,
                        FOLIO=?
                    WHERE ID_FACTURA=?
                    """;

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setDouble(1,f.getMontoTotal());
            ps.setString(2,f.getFolio());
            ps.setString(3,id);

            ps.executeUpdate();

        }catch (Exception e){
            e.printStackTrace();
        }
    }


    public void eliminarLogico (String id){

        try{

            Connection conn = OracleConnection.getInstance().getConnection();

            String sql = """
                    UPDATE FACTURAS
                    SET ESTADO = 0
                    WHERE ID_FACTURA = ?
                    """;

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1,id);

            ps.executeUpdate();

        }catch (Exception e){
            e.printStackTrace();
        }
    }
}

    