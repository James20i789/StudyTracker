/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTIL;

import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 *
 * @author James Rios
 */
public final class Consola {

    private static final DateTimeFormatter FECHA_HORA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private Consola() {
    }

    public static void titulo(String texto) {
        String linea = "=".repeat(Math.max(44, texto.length() + 6));
        System.out.println("\n" + linea);
        System.out.println("   " + texto);
        System.out.println(linea);
    }

    public static String soles(BigDecimal monto) {
        return String.format(Locale.US, "S/ %,.2f", monto);
    }

    public static String fechaHora(LocalDateTime fecha) {
        return FECHA_HORA.format(fecha);
    }

    /**
     * Ejecuta una acción de menú: los errores esperados (datos inválidos, fallos de disco)
     * se muestran al usuario y el programa continúa en lugar de cerrarse.
     */
    public static void ejecutar(Runnable accion) {
        try {
            accion.run();
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("  [!] " + e.getMessage());
        } catch (UncheckedIOException e) {
            System.out.println("  [!] Error de almacenamiento: " + e.getMessage());
        }
    }
}