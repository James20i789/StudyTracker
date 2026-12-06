/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import UTIL.Persistencia;
import java.util.List;
import java.util.Optional;
/**
 *
 * @author James Rios
 */
public final class RepositorioClientes extends RepositorioBase<Cliente> {

    public RepositorioClientes() {
        super("clientes.dat");
        cargar();
    }

    @Override
    protected String aLinea(Cliente c) {
        return Persistencia.unir(c.dni(), c.nombres(), c.apellidos(), c.telefono(), c.direccion());
    }

    @Override
    protected Cliente deLinea(List<String> f) {
        return new Cliente(f.get(0), f.get(1), f.get(2), f.get(3), f.get(4));
    }

    public Optional<Cliente> buscarPorDni(String dni) {
        return items.stream().filter(c -> c.dni().equals(dni)).findFirst();
    }

    public List<Cliente> buscar(String texto) {
        String t = texto.trim().toLowerCase();
        return items.stream()
                .filter(c -> c.dni().equals(t)
                        || c.nombres().toLowerCase().contains(t)
                        || c.apellidos().toLowerCase().contains(t))
                .toList();
    }

    public void agregar(Cliente cliente) {
        aplicar(() -> {
            if (buscarPorDni(cliente.dni()).isPresent()) {
                throw new IllegalArgumentException("Ya existe un cliente con el DNI " + cliente.dni() + ".");
            }
            items.add(cliente);
        });
    }

    public void reemplazar(Cliente nuevo) {
        aplicar(() -> {
            int i = items.indexOf(buscarPorDni(nuevo.dni()).orElseThrow(
                    () -> new IllegalArgumentException("El cliente no existe.")));
            items.set(i, nuevo);
        });
    }

    public void eliminar(String dni) {
        aplicar(() -> {
            if (!items.removeIf(c -> c.dni().equals(dni))) {
                throw new IllegalArgumentException("El cliente no existe.");
            }
        });
    }
}