package fuentes;

import java.util.List;
import modelo.Documento;

/**
 * Interfaz que define una fuente de datos que puede proporcionar documentos.
 */
public interface FuenteDatos {
    List<Documento> obtenerDocumentos();
}