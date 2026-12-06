/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package VISTACONTROL;

import Model.Cliente;
import Model.DetalleVenta;
import Model.PaqueteTuristico;
import Model.RepositorioClientes;
import Model.RepositorioPaquetes;
import Model.RepositorioVentas;
import Model.Venta;
import UTIL.Consola;
import UTIL.Lectura;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/** Pantalla y control del módulo Ventas y reportes. */
/**
 *
 * @author James Rios
 */
public class ControlVentas {

    private final RepositorioVentas ventas;
    private final RepositorioClientes clientes;
    private final RepositorioPaquetes paquetes;
    private final ControlClientes controlClientes;

    public ControlVentas(RepositorioVentas ventas, RepositorioClientes clientes,
                         RepositorioPaquetes paquetes, ControlClientes controlClientes) {
        this.ventas = ventas;
        this.clientes = clientes;
        this.paquetes = paquetes;
        this.controlClientes = controlClientes;
    }

    public void menu() {
        int op;
        do {
            Consola.titulo("VENTAS Y REPORTES");
            System.out.println("1. Nueva venta");
            System.out.println("2. Listar ventas");
            System.out.println("3. Ver comprobante por número");
            System.out.println("4. Ventas de un cliente");
            System.out.println("5. Reporte de ingresos");
            System.out.println("0. Volver");
            op = Lectura.enteroEnRango("Opción: ", 0, 5);
            switch (op) {
                case 1 -> Consola.ejecutar(this::nuevaVenta);
                case 2 -> Consola.ejecutar(() -> listar(ventas.listar()));
                case 3 -> Consola.ejecutar(this::verComprobante);
                case 4 -> Consola.ejecutar(this::ventasDeCliente);
                case 5 -> Consola.ejecutar(this::reporte);
                default -> { }
            }
        } while (op != 0);
    }

    private void nuevaVenta() {
        System.out.println("\n--- NUEVA VENTA ---");
        if (paquetes.listar().isEmpty()) {
            System.out.println("  Primero registra al menos un paquete turístico.");
            return;
        }
        String dni = Lectura.dni("DNI del cliente: ");
        Cliente cliente = clientes.buscarPorDni(dni).orElse(null);
        if (cliente == null) {
            System.out.println("  El cliente no está registrado.");
            if (!Lectura.confirmar("  ¿Registrarlo ahora?")) {
                return;
            }
            cliente = controlClientes.registrarConDni(dni).orElse(null);
            if (cliente == null) {
                return;
            }
        }
        System.out.println("  Cliente: " + cliente);

        List<DetalleVenta> carrito = new ArrayList<>();
        while (true) {
            String codigo = Lectura.textoOpcional("Código del paquete (Enter para terminar): ");
            if (codigo.isEmpty()) {
                break;
            }
            Optional<PaqueteTuristico> encontrado = paquetes.buscarPorCodigo(codigo);
            if (encontrado.isEmpty()) {
                System.out.println("  [!] No existe el paquete " + codigo.toUpperCase() + ".");
                continue;
            }
            PaqueteTuristico p = encontrado.get();
            int yaEnCarrito = carrito.stream().filter(d -> d.codigoPaquete().equals(p.codigo()))
                    .mapToInt(DetalleVenta::personas).sum();
            int disponibles = p.cupos() - yaEnCarrito;
            if (disponibles <= 0) {
                System.out.println("  [!] No quedan cupos en " + p.codigo() + ".");
                continue;
            }
            System.out.println("  " + p.nombre() + " | " + Consola.soles(p.precioPorPersona())
                    + " por persona | cupos disponibles: " + disponibles);
            int personas = Lectura.enteroEnRango("Número de personas (1-" + disponibles + "): ", 1, disponibles);
            // Si el mismo paquete se agrega dos veces, se junta en una sola línea.
            carrito.removeIf(d -> d.codigoPaquete().equals(p.codigo()));
            carrito.add(new DetalleVenta(p.codigo(), p.nombre(), yaEnCarrito + personas, p.precioPorPersona()));
        }
        if (carrito.isEmpty()) {
            System.out.println("  Venta cancelada: no se agregó ningún paquete.");
            return;
        }

        Venta venta = new Venta(ventas.siguienteNumero(), LocalDateTime.now().withNano(0), cliente.dni(), carrito);
        mostrarComprobante(venta, cliente);
        if (!Lectura.confirmar("¿Confirmar la venta?")) {
            System.out.println("  Venta cancelada.");
            return;
        }
        // Primero se descuentan los cupos y luego se guarda la venta; si esto falla, se devuelven los cupos.
        paquetes.descontarCupos(venta.detalles());
        try {
            ventas.registrar(venta);
        } catch (RuntimeException e) {
            paquetes.devolverCupos(venta.detalles());
            throw e;
        }
        System.out.println("  Venta registrada con éxito: " + venta.numero());
    }

    private void mostrarComprobante(Venta v, Cliente c) {
        String linea = "-".repeat(56);
        System.out.println("\n" + "=".repeat(56));
        System.out.println("                 UNIONSELVA TRAVEL");
        System.out.println("            Comprobante de venta " + v.numero());
        System.out.println("=".repeat(56));
        System.out.println("Fecha  : " + Consola.fechaHora(v.fecha()));
        System.out.println("Cliente: " + (c != null ? c.nombreCompleto() + " (DNI " + c.dni() + ")" : "DNI " + v.dniCliente()));
        System.out.println(linea);
        for (DetalleVenta d : v.detalles()) {
            System.out.printf("%-7s %-22.22s %3d x %10s = %11s%n", d.codigoPaquete(), d.nombrePaquete(),
                    d.personas(), Consola.soles(d.precioUnitario()), Consola.soles(d.subtotal()));
        }
        System.out.println(linea);
        System.out.printf("%-43s %12s%n", "TOTAL", Consola.soles(v.total()));
        System.out.println("=".repeat(56));
    }

    private void listar(List<Venta> lista) {
        if (lista.isEmpty()) {
            System.out.println("  (sin ventas)");
            return;
        }
        System.out.printf("%-8s %-17s %-10s %-28s %12s%n", "N°", "FECHA", "DNI", "CLIENTE", "TOTAL");
        for (Venta v : lista) {
            String nombre = clientes.buscarPorDni(v.dniCliente()).map(Cliente::nombreCompleto).orElse("(no registrado)");
            System.out.printf("%-8s %-17s %-10s %-28.28s %12s%n", v.numero(), Consola.fechaHora(v.fecha()),
                    v.dniCliente(), nombre, Consola.soles(v.total()));
        }
        System.out.println("  Total de ventas: " + lista.size());
    }

    private void verComprobante() {
        String numero = Lectura.texto("Número de venta (ej. V-0001 o solo 1): ").toUpperCase();
        if (numero.matches("\\d{1,9}")) {
            numero = String.format("V-%04d", Integer.parseInt(numero));
        }
        Venta v = ventas.buscarPorNumero(numero)
                .orElseThrow(() -> new IllegalArgumentException("No existe esa venta."));
        mostrarComprobante(v, clientes.buscarPorDni(v.dniCliente()).orElse(null));
    }

    private void ventasDeCliente() {
        String dni = Lectura.dni("DNI del cliente: ");
        List<Venta> lista = ventas.ventasDe(dni);
        listar(lista);
        BigDecimal suma = lista.stream().map(Venta::total).reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("  Total comprado por el cliente: " + Consola.soles(suma));
    }

    private void reporte() {
        List<Venta> todas = ventas.listar();
        LocalDate hoy = LocalDate.now();
        BigDecimal ingresos = todas.stream().map(Venta::total).reduce(BigDecimal.ZERO, BigDecimal::add);
        List<Venta> deHoy = todas.stream().filter(v -> v.fecha().toLocalDate().equals(hoy)).toList();
        BigDecimal ingresosHoy = deHoy.stream().map(Venta::total).reduce(BigDecimal.ZERO, BigDecimal::add);

        Consola.titulo("REPORTE DE INGRESOS");
        System.out.println("Ventas de hoy         : " + deHoy.size() + " (" + Consola.soles(ingresosHoy) + ")");
        System.out.println("Ventas acumuladas     : " + todas.size() + " (" + Consola.soles(ingresos) + ")");
        System.out.println("Clientes registrados  : " + clientes.listar().size());
        System.out.println("Paquetes registrados  : " + paquetes.listar().size());

        Map<String, Integer> personasPorPaquete = todas.stream()
                .flatMap(v -> v.detalles().stream())
                .collect(Collectors.groupingBy(DetalleVenta::nombrePaquete, Collectors.summingInt(DetalleVenta::personas)));
        personasPorPaquete.entrySet().stream().max(Map.Entry.comparingByValue())
                .ifPresent(e -> System.out.println("Paquete más vendido  : " + e.getKey() + " (" + e.getValue() + " personas)"));
    }
}
