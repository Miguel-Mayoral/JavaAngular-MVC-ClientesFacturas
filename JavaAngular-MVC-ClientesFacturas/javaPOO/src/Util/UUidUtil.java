//==============================================================================================
// La clase UUidUtil es  utilitaria para la generación de identificadores únicos.
// Se encarga de crear valores UUID que permiten identificar de forma única.
//
// Su objetivo es garantizar que los nuevos registros dispongan de un
// identificador único y no repetible.
//==============================================================================================

package Util;
import java.util.UUID;

public class UUidUtil {

    public static String generarUUID(){
        return UUID.randomUUID().toString().replace("-","");
    }
}
