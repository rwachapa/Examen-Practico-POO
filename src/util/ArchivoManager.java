package util;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ArchivoManager {
    private static final String RUTA_ARCHIVO = "estado_juego.txt";

    public void guardarEstado(String contenido) {
        try (BufferedWriter escritor = Files.newBufferedWriter(Paths.get(RUTA_ARCHIVO))) {
            escritor.write(contenido);
            System.out.println("✅ Estado del juego guardado en: " + RUTA_ARCHIVO);
        } catch (IOException e) {
            System.out.println("❌ Error al guardar: " + e.getMessage());
        }
    }

    public String cargarEstado() {
        StringBuilder contenido = new StringBuilder();
        if (!Files.exists(Paths.get(RUTA_ARCHIVO))) {
            return null;
        }
        try (BufferedReader lector = Files.newBufferedReader(Paths.get(RUTA_ARCHIVO))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                contenido.append(linea).append("\n");
            }
        } catch (IOException e) {
            System.out.println("❌ Error al cargar: " + e.getMessage());
        }
        return contenido.length() > 0 ? contenido.toString() : null;
    }
}