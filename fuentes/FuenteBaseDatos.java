package fuentes;

import java.util.*;
import modelo.Documento;

/**
 * Fuente de datos simulada que representa una base de datos.
 */
public class FuenteBaseDatos implements FuenteDatos {
    public List<Documento> obtenerDocumentos() {
        System.out.println("Consultando documentos en base de datos...");
        return Arrays.asList(
            new Documento("Registro 1", "Datos almacenados", "BaseDatos"),
            new Documento("Registro 2", "Más datos", "BaseDatos")
        );
    }
}