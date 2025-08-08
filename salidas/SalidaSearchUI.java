package salidas;

import java.util.List;
import modelo.Documento;

/**
 * Simula una interfaz de búsqueda que muestra los documentos.
 */
public class SalidaSearchUI implements SalidaSistema {
    public void mostrarDocumentos(List<Documento> documentos) {
        System.out.println("Mostrando resultados en Search UI:");
        for (Documento doc : documentos) {
            System.out.println(doc);
        }
    }
}