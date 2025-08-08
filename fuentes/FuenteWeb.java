package fuentes;

import java.util.*;
import modelo.Documento;

/**
 * Fuente de datos simulada que representa una fuente web.
 */
public class FuenteWeb implements FuenteDatos {
    public List<Documento> obtenerDocumentos() {
        System.out.println("Crawleando documentos desde la web...");
        return Arrays.asList(
            new Documento("Blog Post", "Contenido del blog", "Web"),
            new Documento("Artículo", "Contenido del artículo", "Web")
        );
    }
}