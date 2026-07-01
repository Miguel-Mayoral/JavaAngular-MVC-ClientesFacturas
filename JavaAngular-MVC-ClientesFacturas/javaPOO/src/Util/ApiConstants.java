//==============================================================================================
// La clase ApiConstants es una clase de constantes.
// Se utiliza para almacenar valores y mensajes globales que pueden ser
// reutilizados en distintas partes de la aplicación.
//
// Su objetivo es centralizar información fija, evitar la duplicación de código
// y facilitar el mantenimiento del sistema.
//==============================================================================================

package Util;
public class ApiConstants {
    public static final Boolean OKSUCCESS = true;
    public static final Boolean ERRORSUCCESS = false;

    public static final String OKQUERY = "Consulta correcta";
    public static final String OKCREATE = "Registro creado";
    public static final String OKUPDATE = "Registro actualizado";
    public static final String OKDELETE = "Registro eliminado";

    public static final String OKFOUND = "Registro encontrado";

    public static final String ERRORQUERY = "Error en la consulta";
    public static final String ERRORNOTFOUND = "Registro no encontrado";
    public static final String ERRORGENERAL = "Ocurrio un error";
}
