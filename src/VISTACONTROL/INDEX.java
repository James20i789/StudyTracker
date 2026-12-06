/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package VISTACONTROL;

import Model.RepositorioClientes;
import Model.RepositorioPaquetes;
import Model.RepositorioVentas;
import UTIL.Consola;
import UTIL.Lectura;
import UTIL.Persistencia;
import UTIL.Seguridad;
import java.nio.file.Path;
import java.util.NoSuchElementException;

/**
 * UnionSelva Travel - Sistema de gestión de ventas turísticas.
 * Punto de entrada: inicio de sesión + menú principal.
 */

/**
 *
 * @author James Rios
 */
public class INDEX {

    public static void main(String[] args) {
        try {
            if (iniciarSesion()) {
                inicio();
            }
        } catch (NoSuchElementException e) {
            System.out.println("\nLa entrada de datos se cerró. Hasta pronto.");
        } catch (RuntimeException e) {
            System.err.println("Error inesperado: " + e);
        }
    }

    /** Primera vez: se crea la clave. Siguientes veces: 3 intentos para entrar. */
    private static boolean iniciarSesion() {
        Consola.titulo("UNIONSELVA TRAVEL");
        if (Seguridad.hayClave()) {
            return Seguridad.autenticar(3);
        }
        System.out.println("Primera ejecución: define la clave del administrador (mínimo 6 caracteres).");
        while (true) {
            String clave = Lectura.clave("Nueva clave: ");
            if (!clave.equals(Lectura.clave("Repite la clave: "))) {
                System.out.println("  [!] Las claves no coinciden.");
                continue;
            }
            try {
                Seguridad.definirClave(clave);
                System.out.println("  Clave guardada (cifrada).");
                return true;
            } catch (IllegalArgumentException e) {
                System.out.println("  [!] " + e.getMessage());
            }
        }
    }

    public static void menu() {
        Consola.titulo("MENÚ PRINCIPAL - UNIONSELVA TRAVEL");
        System.out.println("1. Clientes");
        System.out.println("2. Paquetes turísticos");
        System.out.println("3. Ventas y reportes");
        System.out.println("4. Herramientas y ejercicios");
        System.out.println("5. Crear respaldo ahora");
        System.out.println("0. Salir");
    }

    public static void inicio() {
        RepositorioClientes clientes = new RepositorioClientes();
        RepositorioPaquetes paquetes = new RepositorioPaquetes();
        RepositorioVentas ventas = new RepositorioVentas();
        ControlClientes controlClientes = new ControlClientes(clientes, ventas);
        ControlPaquetes controlPaquetes = new ControlPaquetes(paquetes);
        ControlVentas controlVentas = new ControlVentas(ventas, clientes, paquetes, controlClientes);
        MenuUtilidades utilidades = new MenuUtilidades();

        int op;
        do {
            menu();
            op = Lectura.enteroEnRango("Selecciona una opción: ", 0, 5);
            switch (op) {
                case 1 -> controlClientes.menu();
                case 2 -> controlPaquetes.menu();
                case 3 -> controlVentas.menu();
                case 4 -> utilidades.menu();
                case 5 -> Consola.ejecutar(INDEX::respaldar);
                case 0 -> {
                    Consola.ejecutar(INDEX::respaldar);
                    System.out.println("Cerrando UnionSelva Travel... ¡Hasta pronto!");
                }
                default -> { }
            }
        } while (op != 0);
    }

    private static void respaldar() {
        Path destino = Persistencia.respaldar();
        System.out.println(destino == null ? "  Aún no hay datos para respaldar." : "  Respaldo creado en: " + destino);
    }
}