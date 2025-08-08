package salidas;

import java.util.List;
import modelo.Documento;

/**
 * Interfaz que define una salida del sistema para mostrar documentos.
 */
public interface SalidaSistema {
    void mostrarDocumentos(List<Documento> documentos);
}