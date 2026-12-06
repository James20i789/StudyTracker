/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTIL;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
/**
 *
 * @author James Rios
 */
public final class Proceso {

    private Proceso() {
    }

    /** Factorial con BigInteger: 25! ya no cabe en un long. */
    public static BigInteger factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("El factorial no está definido para números negativos.");
        }
        BigInteger resultado = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            resultado = resultado.multiply(BigInteger.valueOf(i));
        }
        return resultado;
    }

    public static boolean esMayorDeEdad(int edad) {
        if (edad < 0 || edad > 120) {
            throw new IllegalArgumentException("Edad no válida: debe estar entre 0 y 120.");
        }
        return edad >= 18;
    }

    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }

    public static List<Integer> primerosPares(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("N no puede ser negativo.");
        }
        return IntStream.rangeClosed(1, n).map(i -> 2 * i).boxed().toList();
    }

    public static List<Integer> cuentaRegresiva(int desde) {
        if (desde < 0) {
            throw new IllegalArgumentException("N no puede ser negativo.");
        }
        return IntStream.iterate(desde, i -> i >= 0, i -> i - 1).boxed().toList();
    }

    public static double promedio(double[] valores) {
        if (valores == null || valores.length == 0) {
            throw new IllegalArgumentException("Se necesita al menos un número.");
        }
        return Arrays.stream(valores).average().orElseThrow();
    }
}
