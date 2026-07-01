//==============================================================================================
// La clase OracleConnection administra la conexión con la base de datos Oracle.
// Implementa el patrón Singleton para garantizar que exista una única instancia
// de conexión compartida por toda la aplicación.
//
// Proceso de la clase:
// 1.- Obtiene los parámetros de configuración desde EnvLoader.
// 2.- Construye la URL de conexión a Oracle.
// 3.- Establece la conexión con la base de datos.
// 4.- Crea una única instancia de conexión (Singleton).
// 5.- Proporciona la conexión a las clases que la requieran.
//==============================================================================================


package connection;
import config.EnvLoader;
import java.sql.Connection;
import java.sql.DriverManager;

public class OracleConnection {

    private static OracleConnection instance;
    private Connection connection;

    private OracleConnection(){

        try{

            String url =
                    "jdbc:oracle:thin:@"
                    + EnvLoader.get("DB_HOST")
                    + ":"
                    + EnvLoader.get("DB_PORT")
                    + "/"
                    +EnvLoader.get("DB_SERVICE");

            connection = DriverManager.getConnection(
                    url,EnvLoader.get("DB_USER"),
                    EnvLoader.get("DB_PASSWORD")
            );
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    //Algoritmo de coneccion SINGLETON
    public static OracleConnection getInstance(){

        if(instance == null){
            instance = new OracleConnection();
        }
        return instance;
    }

    public Connection getConnection(){
        return  connection;
    }
}
