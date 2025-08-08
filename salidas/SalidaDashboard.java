package salidas;

import java.util.List;
import modelo.Documento;

/**
 * Simula un dashboard donde se muestran los documentos.
 */
public class SalidaDashboard implements SalidaSistema {
    public void mostrarDocumentos(List<Documento> documentos) {
        System.out.println("Mostrando resultados en Dashboard:");
        for (Documento doc : documentos) {
            System.out.println(doc);
        }
    }
}