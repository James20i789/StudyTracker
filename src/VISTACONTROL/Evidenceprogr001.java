/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package VISTACONTROL;

import UTIL.lectura;
import static VISTACONTROL.INDEX.inicio;
import java.util.Scanner;

/**
 *
 * @author JAMES RIOS
 */
public class Evidenceprogr001 {
    
     

    private static int lectura() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    public class pro1 {
        private static final lectura leer = new lectura();
 
            int opcion;
            do {
                mostrarMenu();
                opcion = leer.entero();
                
                 switch (opcion) {
                case 1:
                    NumerosPares();
                    break;
                case 2:
                    contadorRegresivo();
                    break;
                case 3:
                    validaciondeClave(sc);
                    break;
                case 4:
                    calcularPromedio(scanner);
                    break;
                case 5:
                    System.out.println("Saliendo del Sistema");
                    break;
                default:
                    System.out.println("ERROR - Opción inválida: Intenta otra vez.");
            }
        } 

    }

    
    public static void mostrarMenu() {
        System.out.println("\n===================================");
        System.out.println("             MENU DE OPCIONES         ");
        System.out.println("=======================================");
        System.out.println("1. Imprimir los primeros N numeros pares ");
        System.out.println("2. Contador regresivo desde N hasta 0");
        System.out.println("3. Validar clave con 3 intentos ");
        System.out.println("4. Calcular promedio de N numeros");
        System.out.println("5. Salir");
        System.out.println("Seleccionar una opcion |1-5|: ");
        System.out.print("Elige una opcion: ");
    }

    
    public static void NumerosPares(){
        System.out.print("Ingresa N: ");
        int N = lectura();
        System.out.println("Los primeros " + N + " números pares:");
        for (int i = 1; i <= N; i++) {
            System.out.println((2 * i)+"");
        }
    }

  
    public static void contadorRegresivo() {
        System.out.print("Ingresa N: ");
        int N = sc.nextInt();
        System.out.println("Contando hacia atrás:");
        while (N >= 0) {
            System.out.print(N + " ");
            N--;
        }
        System.out.println();
    }

    
    public static void validaciondeClave(Scanner sc) {
        String ContrasenaCorrecta = "61126141";
        int intentos = 3;
        do {
            System.out.print("Ingresa la clave (" + intentos + " intentos): ");
            String clave = sc.next();
            if (clave.equals(ContrasenaCorrecta)) {
                System.out.println("Contrasena correcta");
                return;
            } else {
                intentos--;
                System.out.println("Usuario o Contrasena incorrecta. Intentos restantes: " + intentos);
            }
        } while (intentos > 0);
        System.out.println("Vuelve a intentarlo: Acceso denegado.");
    }

    
    public static void calcularPromedio(Scanner scanner) {
        System.out.print("Cuántos numeros deseas promediar? ");
        int cantidad = scanner.nextInt();
        if (cantidad <= 0) {
            System.out.println("El número debe ser mayor que cero.");
            return;
        }
        double suma = 0;
        for (int i = 1; i <= cantidad; i++) {
            System.out.print("Ingresa el número " + i + ": ");
            double num = scanner.nextDouble();
            suma += num;
        }
        double promedio = suma / cantidad;
        System.out.println("El promedio es: " + promedio);
    }
}


