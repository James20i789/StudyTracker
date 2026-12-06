/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTIL;

import java.util.Scanner;

import java.io.Console;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;
import java.util.function.Predicate;    
/**
 *
 * @author James Rios
 */
public final class Lectura  {

    private static final Scanner SC = new Scanner(System.in);

    private Lectura() {
    }

    public static String cadena() {
        return SC.nextLine();
    }

    public static String cadenaMayuscula() {
        return cadena().toUpperCase();
    }

    public static String cadenaMinuscula() {
        return cadena().toLowerCase();
    }

    /** Texto obligatorio (no acepta vacío). */
    public static String texto(String mensaje) {
        return validado(mensaje, s -> !s.isEmpty(), "Este dato es obligatorio.");
    }

    /** Texto que puede quedar vacío. */
    public static String textoOpcional(String mensaje) {
        System.out.print(mensaje);
        return cadena().trim();
    }

    /** Repite la pregunta hasta que el texto cumpla la condición. */
    public static String validado(String mensaje, Predicate<String> valido, String error) {
        while (true) {
            System.out.print(mensaje);
            String s = cadena().trim();
            if (valido.test(s)) {
                return s;
            }
            System.out.println("  [!] " + error);
        }
    }

    public static String dni(String mensaje) {
        return validado(mensaje, Validador::esDni, "El DNI debe tener exactamente 8 dígitos.");
    }

    /** Teléfono opcional: Enter lo deja vacío. */
    public static String telefono(String mensaje) {
        return validado(mensaje, s -> s.isEmpty() || Validador.esTelefono(s),
                "Teléfono no válido (7 a 15 dígitos, puede iniciar con +).");
    }

    public static int entero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(cadena().trim());
            } catch (NumberFormatException e) {
                System.out.println("  [!] Ingresa un número entero válido.");
            }
        }
    }

    public static int enteroEnRango(String mensaje, int min, int max) {
        while (true) {
            int valor = entero(mensaje);
            if (valor >= min && valor <= max) {
                return valor;
            }
            System.out.printf("  [!] El valor debe estar entre %d y %d.%n", min, max);
        }
    }

    public static double decimal(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                double valor = Double.parseDouble(cadena().trim().replace(',', '.'));
                if (Double.isFinite(valor)) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // se vuelve a preguntar
            }
            System.out.println("  [!] Ingresa un número decimal válido.");
        }
    }

    /** Monto de dinero positivo, con 2 decimales (BigDecimal evita errores de redondeo). */
    public static BigDecimal monto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                BigDecimal valor = new BigDecimal(cadena().trim().replace(',', '.'));
                if (valor.signum() > 0) {
                    return valor.setScale(2, RoundingMode.HALF_UP);
                }
                System.out.println("  [!] El monto debe ser mayor que cero.");
            } catch (NumberFormatException e) {
                System.out.println("  [!] Ingresa un monto válido (ej. 250.50).");
            }
        }
    }

    public static char letra(String mensaje) {
        return texto(mensaje).charAt(0);
    }

    public static boolean confirmar(String mensaje) {
        while (true) {
            System.out.print(mensaje + " (S/N): ");
            String r = cadena().trim().toUpperCase();
            if (r.equals("S") || r.equals("SI") || r.equals("S\u00CD")) {
                return true;
            }
            if (r.equals("N") || r.equals("NO")) {
                return false;
            }
            System.out.println("  [!] Responde S o N.");
        }
    }

    /** Lee una clave; si hay consola real la oculta, si no (IDE) la muestra. */
    public static String clave(String mensaje) {
        Console consola = System.console();
        if (consola != null) {
            char[] c = consola.readPassword("%s", mensaje);
            return c == null ? "" : new String(c);
        }
        System.out.print(mensaje);
        return cadena();
    }
}
