/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTIL;

import java.util.regex.Pattern;

/**
 *
 * @author James Rios
 */
public final class Validador {

    private static final Pattern DNI = Pattern.compile("\\d{8}");
    private static final Pattern TELEFONO = Pattern.compile("\\+?\\d{7,15}");
    private static final Pattern CODIGO = Pattern.compile("[A-Za-z0-9-]{2,12}");

    private Validador() {
    }

    public static boolean esDni(String valor) {
        return valor != null && DNI.matcher(valor).matches();
    }

    public static boolean esTelefono(String valor) {
        return valor != null && TELEFONO.matcher(valor).matches();
    }

    public static boolean esCodigo(String valor) {
        return valor != null && CODIGO.matcher(valor).matches();
    }

    /** Devuelve el texto sin espacios sobrantes o lanza error si está vacío. */
    public static String requerido(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("El campo '" + campo + "' es obligatorio.");
        }
        return valor.trim();
    }
}