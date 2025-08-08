package fuentes;

import java.util.*;
import modelo.Documento;

/**
 * Fuente de datos simulada que representa un archivo local.
 */
public class FuenteArchivo implements FuenteDatos {
    public List<Documento> obtenerDocumentos() {
        System.out.println("Leyendo documentos desde un archivo...");
        return Arrays.asList(
            new Documento("Manual.txt", "Contenido del manual", "Archivo"),
            new Documento("Licencia.txt", "Términos y condiciones", "Archivo")
        );
    }
}