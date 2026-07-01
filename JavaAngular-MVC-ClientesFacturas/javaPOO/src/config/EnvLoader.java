//==============================================================================================
// La clase EnvLoader se encarga de leer el archivo .env y proporcionar
// a la aplicación los valores de configuración almacenados en él.
//
// Proceso de la clase:
// 1.- Lee el archivo .env al iniciar la aplicación.
// 2.- Extrae las variables de configuración.
// 3.- Almacena los valores en memoria.
// 4.- Proporciona acceso a las variables mediante su clave.
// 5.- Retorna los valores solicitados.
//==============================================================================================


package config;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

public class EnvLoader{
    private static Map<String, String> env = new HashMap<>();

    static{
        try{

            BufferedReader br = new BufferedReader(new FileReader(".env"));
            String line;

            while((line = br.readLine()) != null){

                if(line.trim().isEmpty()) continue;

                String[] parts = line.split("=",2);

                env.put(parts[0],parts[1] );
            }

            br.close();

        }catch (Exception e){
            System.out.println("No se pudo cargar .env");
        }
    }

    public static String get (String key){

        return env.get(key);
    }
}