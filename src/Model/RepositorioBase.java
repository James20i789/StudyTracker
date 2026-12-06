/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import UTIL.Persistencia;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Base de los repositorios: mantiene la lista en memoria y la sincroniza con un archivo.
 * Cada cambio se guarda de inmediato; si el guardado falla, la lista vuelve a como estaba.
 */

/**
 *
 * @author James Rios
 */
public abstract class RepositorioBase<T> {

    protected final List<T> items = new ArrayList<>();
    private final Path archivo;

    protected RepositorioBase(String nombreArchivo) {
        this.archivo = Persistencia.rutaDatos(nombreArchivo);
    }

    protected abstract String aLinea(T elemento);

    protected abstract T deLinea(List<String> campos);

    /** Los hijos la llaman al final de su constructor. */
    protected final void cargar() {
        List<String> rechazadas = new ArrayList<>();
        for (String linea : Persistencia.leer(archivo)) {
            if (linea.isBlank() || linea.startsWith("#")) {
                continue;
            }
            try {
                items.add(deLinea(Persistencia.dividir(linea)));
            } catch (RuntimeException e) {
                rechazadas.add(linea);
            }
        }
        if (!rechazadas.isEmpty()) {
            Path aparte = archivo.resolveSibling(archivo.getFileName() + ".rechazadas");
            Persistencia.guardar(aparte, rechazadas);
            System.err.println("Aviso: " + rechazadas.size() + " línea(s) inválida(s) en " + archivo
                    + " se apartaron en " + aparte);
        }
    }

    private void guardar() {
        List<String> lineas = new ArrayList<>();
        lineas.add("# UnionSelva v1");
        for (T elemento : items) {
            lineas.add(aLinea(elemento));
        }
        Persistencia.guardar(archivo, lineas);
    }

    /** Aplica un cambio en memoria y lo guarda; si algo falla, deshace el cambio. */
    protected final void aplicar(Runnable cambio) {
        List<T> copia = new ArrayList<>(items);
        try {
            cambio.run();
            guardar();
        } catch (RuntimeException e) {
            items.clear();
            items.addAll(copia);
            throw e;
        }
    }

    public List<T> listar() {
        return List.copyOf(items);
    }
}
    

