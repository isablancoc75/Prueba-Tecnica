package main;

import fuentes.*;
import salidas.*;
import modelo.Documento;
import java.util.*;

/**
 * Clase principal que orquesta el sistema de crawling, búsqueda y salida.
 */
public class App {
    public static void main(String[] args) {
        // Instanciamos las fuentes de datos
        List<FuenteDatos> fuentes = Arrays.asList(
            new FuenteArchivo(),
            new FuenteWeb(),
            new FuenteBaseDatos()
        );

        // Recolectamos todos los documentos
        List<Documento> todosLosDocs = new ArrayList<>();
        for (FuenteDatos fuente : fuentes) {
            todosLosDocs.addAll(fuente.obtenerDocumentos());
        }

        // Ejecutamos la búsqueda simulada
        Buscador buscador = new Buscador();
        List<Documento> resultados = buscador.buscar(todosLosDocs, "demo");

        // Mostramos los resultados en diferentes salidas
        List<SalidaSistema> salidas = Arrays.asList(
            new SalidaSearchUI(),
            new SalidaDashboard()
        );

        for (SalidaSistema salida : salidas) {
            salida.mostrarDocumentos(resultados);
        }
    }
}