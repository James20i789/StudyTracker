/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package VISTACONTROL;

import Model.Cliente;
import Model.RepositorioClientes;
import Model.RepositorioVentas;
import UTIL.Consola;
import UTIL.Lectura;
import java.util.List;
import java.util.Optional;

/** Pantalla y control del módulo Clientes. */
/**
 *
 * @author James Rios
 */
public class ControlClientes {

    private final RepositorioClientes clientes;
    private final RepositorioVentas ventas;

    public ControlClientes(RepositorioClientes clientes, RepositorioVentas ventas) {
        this.clientes = clientes;
        this.ventas = ventas;
    }

    public void menu() {
        int op;
        do {
            Consola.titulo("CLIENTES");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Listar clientes");
            System.out.println("3. Buscar (DNI, nombre o apellido)");
            System.out.println("4. Actualizar teléfono y dirección");
            System.out.println("5. Eliminar cliente");
            System.out.println("0. Volver");
            op = Lectura.enteroEnRango("Opción: ", 0, 5);
            switch (op) {
                case 1 -> Consola.ejecutar(() -> registrarConDni(Lectura.dni("DNI (8 dígitos): ")));
                case 2 -> Consola.ejecutar(() -> mostrar(clientes.listar()));
                case 3 -> Consola.ejecutar(this::buscar);
                case 4 -> Consola.ejecutar(this::actualizarContacto);
                case 5 -> Consola.ejecutar(this::eliminar);
                default -> { }
            }
        } while (op != 0);
    }

    /** También lo usa Ventas cuando el cliente aún no existe. */
    public Optional<Cliente> registrarConDni(String dni) {
        Optional<Cliente> existente = clientes.buscarPorDni(dni);
        if (existente.isPresent()) {
            System.out.println("  [!] Ya existe un cliente con ese DNI: " + existente.get());
            return existente;
        }
        String nombres = Lectura.texto("Nombres: ");
        String apellidos = Lectura.texto("Apellidos: ");
        String telefono = Lectura.telefono("Teléfono (opcional): ");
        String direccion = Lectura.textoOpcional("Dirección (opcional): ");
        Cliente nuevo = new Cliente(dni, nombres, apellidos, telefono, direccion);
        clientes.agregar(nuevo);
        System.out.println("  Cliente registrado: " + nuevo);
        return Optional.of(nuevo);
    }

    private void mostrar(List<Cliente> lista) {
        if (lista.isEmpty()) {
            System.out.println("  (sin resultados)");
            return;
        }
        System.out.printf("%-10s %-30s %-14s %s%n", "DNI", "CLIENTE", "TELÉFONO", "DIRECCIÓN");
        for (Cliente c : lista) {
            System.out.printf("%-10s %-30.30s %-14s %s%n", c.dni(), c.nombreCompleto(), c.telefono(), c.direccion());
        }
        System.out.println("  Total: " + lista.size());
    }

    private void buscar() {
        mostrar(clientes.buscar(Lectura.texto("Texto a buscar: ")));
    }

    private Cliente pedirCliente() {
        return clientes.buscarPorDni(Lectura.dni("DNI del cliente: "))
                .orElseThrow(() -> new IllegalArgumentException("No existe un cliente con ese DNI."));
    }

    private void actualizarContacto() {
        Cliente c = pedirCliente();
        System.out.println("  Actual -> teléfono: " + c.telefono() + " | dirección: " + c.direccion());
        String tel = Lectura.telefono("Nuevo teléfono (Enter para mantener): ");
        String dir = Lectura.textoOpcional("Nueva dirección (Enter para mantener): ");
        clientes.reemplazar(new Cliente(c.dni(), c.nombres(), c.apellidos(),
                tel.isEmpty() ? c.telefono() : tel, dir.isEmpty() ? c.direccion() : dir));
        System.out.println("  Datos actualizados.");
    }

    private void eliminar() {
        Cliente c = pedirCliente();
        if (ventas.existeVentaDe(c.dni())) {
            throw new IllegalStateException("No se puede eliminar: el cliente tiene ventas registradas.");
        }
        if (Lectura.confirmar("¿Eliminar a " + c.nombreCompleto() + "?")) {
            clientes.eliminar(c.dni());
            System.out.println("  Cliente eliminado.");
        }
    }
}