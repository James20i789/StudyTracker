/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package VISTACONTROL;

import UTIL.Consola;
import UTIL.Lectura;
import UTIL.Proceso;
import UTIL.Seguridad;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/**
 * Ejercicios del curso (antes repartidos entre INDEX, Evidenceprogr001 y Proceso).
 * Aquí solo se piden datos y se muestran resultados; el cálculo está en UTIL.Proceso.
 */
/**
 *
 * @author James Rios
 */
public class MenuUtilidades {

    public void menu() {
        int op;
        do {
            Consola.titulo("HERRAMIENTAS Y EJERCICIOS");
            System.out.println("1. Factorial de un número");
            System.out.println("2. ¿Mayor de edad?");
            System.out.println("3. Par o impar");
            System.out.println("4. Primeros N números pares");
            System.out.println("5. Cuenta regresiva desde N hasta 0");
            System.out.println("6. Validar clave de administrador (3 intentos)");
            System.out.println("7. Promedio de N números");
            System.out.println("0. Volver");
            op = Lectura.enteroEnRango("Opción: ", 0, 7);
            switch (op) {
                case 1 -> Consola.ejecutar(this::factorial);
                case 2 -> Consola.ejecutar(this::mayorDeEdad);
                case 3 -> Consola.ejecutar(this::parImpar);
                case 4 -> Consola.ejecutar(this::pares);
                case 5 -> Consola.ejecutar(this::cuentaRegresiva);
                case 6 -> Consola.ejecutar(() -> Seguridad.autenticar(3));
                case 7 -> Consola.ejecutar(this::promedio);
                default -> { }
            }
        } while (op != 0);
    }

    private void factorial() {
        int n = Lectura.enteroEnRango("Ingresa un número (0-1000): ", 0, 1000);
        System.out.println("Resultado: " + n + "! = " + Proceso.factorial(n));
    }

    private void mayorDeEdad() {
        int edad = Lectura.entero("Edad: ");
        System.out.println("Resultado: " + (Proceso.esMayorDeEdad(edad) ? "Mayor de edad" : "Menor de edad"));
    }

    private void parImpar() {
        int n = Lectura.entero("Número: ");
        System.out.println("Resultado: " + (Proceso.esPar(n) ? "PAR" : "IMPAR"));
    }

    private void pares() {
        int n = Lectura.enteroEnRango("¿Cuántos números pares? (1-1000): ", 1, 1000);
        System.out.println("Los primeros " + n + " números pares: " + unir(Proceso.primerosPares(n)));
    }

    private void cuentaRegresiva() {
        int n = Lectura.enteroEnRango("Ingresa N (0-10000): ", 0, 10000);
        System.out.println("Contando hacia atrás: " + unir(Proceso.cuentaRegresiva(n)));
    }

    private void promedio() {
        int n = Lectura.enteroEnRango("¿Cuántos números deseas promediar? (1-1000): ", 1, 1000);
        double[] datos = new double[n];
        for (int i = 0; i < n; i++) {
            datos[i] = Lectura.decimal("Ingresa el número " + (i + 1) + ": ");
        }
        System.out.println("El promedio es: " + String.format(Locale.US, "%.2f", Proceso.promedio(datos)));
    }

    private static String unir(List<Integer> numeros) {
        return numeros.stream().map(String::valueOf).collect(Collectors.joining(" "));
    }
}