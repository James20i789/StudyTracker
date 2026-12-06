/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTIL;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
/**
 *
 * @author James Rios
 */
public final class Persistencia {

    public static final Path CARPETA_DATOS = Path.of("datos");
    public static final Path CARPETA_RESPALDOS = Path.of("respaldos");
    private static final char SEPARADOR = '|';

    private Persistencia() {
    }

    public static Path rutaDatos(String nombreArchivo) {
        return CARPETA_DATOS.resolve(nombreArchivo);
    }

    /** Lee todas las líneas. Si el archivo no existe devuelve lista vacía; si está dañado usa el .bak. */
    public static List<String> leer(Path archivo) {
        if (!Files.exists(archivo)) {
            return List.of();
        }
        try {
            return Files.readAllLines(archivo, StandardCharsets.UTF_8);
        } catch (IOException e) {
            Path copia = rutaBak(archivo);
            if (!Files.exists(copia)) {
                throw new UncheckedIOException("No se pudo leer " + archivo + " y no hay copia .bak", e);
            }
            System.err.println("Aviso: " + archivo + " está dañado; se recupera la copia .bak");
            try {
                List<String> lineas = Files.readAllLines(copia, StandardCharsets.UTF_8);
                // El archivo dañado se conserva aparte y se restaura la copia buena.
                Files.move(archivo, archivo.resolveSibling(archivo.getFileName() + ".corrupto"),
                        StandardCopyOption.REPLACE_EXISTING);
                Files.copy(copia, archivo, StandardCopyOption.REPLACE_EXISTING);
                return lineas;
            } catch (IOException e2) {
                throw new UncheckedIOException("No se pudo leer ni la copia .bak de " + archivo, e2);
            }
        }
    }

    /** Guarda las líneas de forma segura (temporal + reemplazo + copia .bak de la versión anterior). */
    public static void guardar(Path archivo, List<String> lineas) {
        try {
            Files.createDirectories(archivo.toAbsolutePath().getParent());
            Path temporal = archivo.resolveSibling(archivo.getFileName() + ".tmp");
            Files.write(temporal, lineas, StandardCharsets.UTF_8);
            if (Files.exists(archivo)) {
                Files.copy(archivo, rutaBak(archivo), StandardCopyOption.REPLACE_EXISTING);
            }
            try {
                Files.move(temporal, archivo, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException noAtomico) {
                Files.move(temporal, archivo, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("No se pudo guardar " + archivo, e);
        }
    }

    /** Copia todos los archivos .dat a respaldos/aaaaMMdd_HHmmss y borra los respaldos más antiguos. */
    public static Path respaldar() {
        try {
            if (!Files.isDirectory(CARPETA_DATOS)) {
                return null;
            }
            String marca = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            Path destino = CARPETA_RESPALDOS.resolve(marca);
            Files.createDirectories(destino);
            try (DirectoryStream<Path> origenes = Files.newDirectoryStream(CARPETA_DATOS, "*.dat")) {
                for (Path origen : origenes) {
                    Files.copy(origen, destino.resolve(origen.getFileName()), StandardCopyOption.REPLACE_EXISTING);
                }
            }
            limpiarRespaldosAntiguos(10);
            return destino;
        } catch (IOException e) {
            throw new UncheckedIOException("No se pudo crear el respaldo", e);
        }
    }

    private static void limpiarRespaldosAntiguos(int conservar) throws IOException {
        List<Path> carpetas;
        try (Stream<Path> flujo = Files.list(CARPETA_RESPALDOS)) {
            carpetas = flujo.filter(Files::isDirectory).sorted().toList();
        }
        for (int i = 0; i < carpetas.size() - conservar; i++) {
            try (Stream<Path> archivos = Files.list(carpetas.get(i))) {
                for (Path a : archivos.toList()) {
                    Files.delete(a);
                }
            }
            Files.delete(carpetas.get(i));
        }
    }

    private static Path rutaBak(Path archivo) {
        return archivo.resolveSibling(archivo.getFileName() + ".bak");
    }

    // ---------- Formato de líneas: campos separados por '|' con escape '\' ----------

    public static String unir(String... campos) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < campos.length; i++) {
            if (i > 0) {
                sb.append(SEPARADOR);
            }
            sb.append(escapar(campos[i]));
        }
        return sb.toString();
    }

    public static List<String> dividir(String linea) {
        List<String> campos = new ArrayList<>();
        StringBuilder actual = new StringBuilder();
        for (int i = 0; i < linea.length(); i++) {
            char c = linea.charAt(i);
            if (c == '\\' && i + 1 < linea.length()) {
                actual.append(linea.charAt(++i));
            } else if (c == SEPARADOR) {
                campos.add(actual.toString());
                actual.setLength(0);
            } else {
                actual.append(c);
            }
        }
        campos.add(actual.toString());
        return campos;
    }

    private static String escapar(String s) {
        return (s == null ? "" : s).replace("\\", "\\\\").replace("|", "\\|");
    }
}
