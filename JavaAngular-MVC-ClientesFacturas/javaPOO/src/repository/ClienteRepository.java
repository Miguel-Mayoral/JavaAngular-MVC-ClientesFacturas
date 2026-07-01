//==============================================================================================
// La clase ClienteRepository gestiona el acceso y la persistencia de datos
// de los clientes en la base de datos. Se encarga de ejecutar consultas SQL
// y transformar los resultados obtenidos en objetos Cliente.
//
// Proceso de la clase:
// 1.- Obtiene la conexión a la base de datos.
// 2.- Construye y ejecuta sentencias SQL.
// 3.- Consulta, inserta, actualiza y elimina registros.
// 4.- Recupera los resultados de las consultas.
// 5.- Convierte los registros en objetos Cliente.
// 6.- Retorna los datos solicitados a ClienteService.
//==============================================================================================


package repository;
import connection.OracleConnection;
import model.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ClienteRepository {

    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();

        try {

            Connection conn = OracleConnection.getInstance().getConnection();

            String sql = """
                    SELECT ID_CLIENTE,
                    NOMBRE,APATERNO,AMATERNO,FECHA_ALTA,ESTADO
                    FROM CLIENTES
                    WHERE ESTADO = 1 
                    """;

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Cliente c = new Cliente();

                c.setIdCliente(rs.getString("ID_CLIENTE"));
                c.setNombre(rs.getString("NOMBRE"));
                c.setaPaterno(rs.getString("APATERNO"));
                c.setaMaterno(rs.getString("AMATERNO"));
                c.setFechaAlta(rs.getDate("Fecha_ALTA"));
                c.setEstado(rs.getInt("estado"));

                lista.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public void crear(Cliente c) {
        try {
            Connection conn = OracleConnection.getInstance().getConnection();

            String sql = """
                    INSERT INTO CLIENTES
                    (ID_CLIENTE,NOMBRE,APATERNO,AMATERNO,ESTADO)
                    VALUES (?,?,?,?,1)
                    """;

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, c.getIdCliente());
            ps.setString(2, c.getNombre());
            ps.setString(3, c.getaPaterno());
            ps.setString(4, c.getaMaterno());

            System.out.println("SQL: " + sql);
            System.out.println("param 1 ID_CLIENTE: " + c.getIdCliente());
            System.out.println("param 2 NOMBRE: " + c.getNombre());
            System.out.println("param 3 APATERNO: " + c.getaPaterno());
            System.out.println("param 4 AMATERNO: " + c.getaMaterno());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public Cliente buscar (String id){
        try{

            Connection conn = OracleConnection.getInstance().getConnection();

            String sql = """
                    SELECT ID_CLIENTE,
                    NOMBRE,APATERNO,AMATERNO,FECHA_ALTA,ESTADO
                    FROM CLIENTES
                    WHERE ID_CLIENTE = ?
                    AND ESTADO = 1
                    """;

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1,id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                Cliente c = new Cliente();

                c.setIdCliente(rs.getString("ID_CLIENTE"));
                c.setNombre(rs.getString("NOMBRE"));
                c.setaPaterno(rs.getString("APATERNO"));
                c.setaMaterno(rs.getString("AMATERNO"));

                c.setFechaAlta(rs.getDate("FECHA_ALTA"));
                c.setEstado(rs.getInt("ESTADO"));

                return c;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    public void actualizar (String id,Cliente c){

        try{

            Connection conn = OracleConnection.getInstance().getConnection();

            String sql = """
                    UPDATE CLIENTES
                    SET NOMBRE=?,
                        APATERNO=?,
                        AMATERNO=?
                    WHERE ID_CLIENTE=?
                    """;

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1,c.getNombre());
            ps.setString(2,c.getaPaterno());
            ps.setString(3,c.getaMaterno());

            ps.setString(4,id);

            ps.executeUpdate();

        }catch (Exception e){
            e.printStackTrace();
        }
    }


    public void eliminarLogico (String id){

        try{

            Connection conn = OracleConnection.getInstance().getConnection();

            String sql = """
                    UPDATE CLIENTES
                    SET ESTADO = 0
                    WHERE ID_CLIENTE = ?
                    """;

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1,id);

            ps.executeUpdate();

        }catch (Exception e){
            e.printStackTrace();
        }
    }
}

