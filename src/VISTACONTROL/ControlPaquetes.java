/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package VISTACONTROL;

import Model.PaqueteTuristico;
import Model.RepositorioPaquetes;
import UTIL.Consola;
import UTIL.Lectura;
import UTIL.Validador;
import java.math.BigDecimal;

/** Pantalla y control del módulo Paquetes turísticos. */

/**
 *
 * @author James Rios
 */
public class ControlPaquetes {

    private final RepositorioPaquetes paquetes;

    public ControlPaquetes(RepositorioPaquetes paquetes) {
        this.paquetes = paquetes;
    }

    public void menu() {
        int op;
        do {
            Consola.titulo("PAQUETES TURÍSTICOS");
            System.out.println("1. Registrar paquete");
            System.out.println("2. Listar paquetes");
            System.out.println("3. Cambiar precio");
            System.out.println("4. Ajustar cupos");
            System.out.println("5. Eliminar paquete");
            System.out.println("0. Volver");
            op = Lectura.enteroEnRango("Opción: ", 0, 5);
            switch (op) {
                case 1 -> Consola.ejecutar(this::registrar);
                case 2 -> Consola.ejecutar(this::listar);
                case 3 -> Consola.ejecutar(this::cambiarPrecio);
                case 4 -> Consola.ejecutar(this::ajustarCupos);
                case 5 -> Consola.ejecutar(this::eliminar);
                default -> { }
            }
        } while (op != 0);
    }

    private void registrar() {
        String codigo = Lectura.validado("Código (2-12 letras/números, ej. AMZ01): ",
                Validador::esCodigo, "Código no válido.").toUpperCase();
        if (paquetes.buscarPorCodigo(codigo).isPresent()) {
            throw new IllegalArgumentException("Ya existe el paquete " + codigo + ".");
        }
        String nombre = Lectura.texto("Nombre del paquete: ");
        String destino = Lectura.texto("Destino: ");
        int dias = Lectura.enteroEnRango("Duración en días (1-60): ", 1, 60);
        BigDecimal precio = Lectura.monto("Precio por persona (S/): ");
        int cupos = Lectura.enteroEnRango("Cupos disponibles (0-10000): ", 0, 10000);
        PaqueteTuristico nuevo = new PaqueteTuristico(codigo, nombre, destino, dias, precio, cupos);
        paquetes.agregar(nuevo);
        System.out.println("  Paquete registrado: " + nuevo);
    }

    private void listar() {
        if (paquetes.listar().isEmpty()) {
            System.out.println("  (no hay paquetes registrados)");
            return;
        }
        System.out.printf("%-8s %-24s %-16s %5s %12s %6s%n", "CÓDIGO", "PAQUETE", "DESTINO", "DÍAS", "PRECIO/PERS.", "CUPOS");
        for (PaqueteTuristico p : paquetes.listar()) {
            System.out.printf("%-8s %-24.24s %-16.16s %5d %12s %6d%n", p.codigo(), p.nombre(), p.destino(),
                    p.dias(), Consola.soles(p.precioPorPersona()), p.cupos());
        }
    }

    private PaqueteTuristico pedirPaquete() {
        return paquetes.buscarPorCodigo(Lectura.texto("Código del paquete: "))
                .orElseThrow(() -> new IllegalArgumentException("No existe ese paquete."));
    }

    private void cambiarPrecio() {
        PaqueteTuristico p = pedirPaquete();
        System.out.println("  Precio actual: " + Consola.soles(p.precioPorPersona()));
        paquetes.reemplazar(p.conPrecio(Lectura.monto("Nuevo precio por persona (S/): ")));
        System.out.println("  Precio actualizado.");
    }

    private void ajustarCupos() {
        PaqueteTuristico p = pedirPaquete();
        System.out.println("  Cupos actuales: " + p.cupos());
        paquetes.reemplazar(p.conCupos(Lectura.enteroEnRango("Nuevo total de cupos (0-10000): ", 0, 10000)));
        System.out.println("  Cupos actualizados.");
    }

    private void eliminar() {
        PaqueteTuristico p = pedirPaquete();
        if (Lectura.confirmar("¿Eliminar el paquete " + p.codigo() + " - " + p.nombre() + "?")) {
            paquetes.eliminar(p.codigo());
            System.out.println("  Paquete eliminado (las ventas ya hechas conservan su detalle).");
        }
    }
}