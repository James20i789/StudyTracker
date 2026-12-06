/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import UTIL.Persistencia;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author James Rios
 */

public final class RepositorioPaquetes extends RepositorioBase<PaqueteTuristico> {

    public RepositorioPaquetes() {
        super("paquetes.dat");
        cargar();
    }

    @Override
    protected String aLinea(PaqueteTuristico p) {
        return Persistencia.unir(p.codigo(), p.nombre(), p.destino(), String.valueOf(p.dias()),
                p.precioPorPersona().toPlainString(), String.valueOf(p.cupos()));
    }

    @Override
    protected PaqueteTuristico deLinea(List<String> f) {
        return new PaqueteTuristico(f.get(0), f.get(1), f.get(2), Integer.parseInt(f.get(3)),
                new BigDecimal(f.get(4)), Integer.parseInt(f.get(5)));
    }

    public Optional<PaqueteTuristico> buscarPorCodigo(String codigo) {
        return items.stream().filter(p -> p.codigo().equalsIgnoreCase(codigo)).findFirst();
    }

    public void agregar(PaqueteTuristico paquete) {
        aplicar(() -> {
            if (buscarPorCodigo(paquete.codigo()).isPresent()) {
                throw new IllegalArgumentException("Ya existe el paquete " + paquete.codigo() + ".");
            }
            items.add(paquete);
        });
    }

    public void reemplazar(PaqueteTuristico nuevo) {
        aplicar(() -> {
            int i = items.indexOf(buscarPorCodigo(nuevo.codigo()).orElseThrow(
                    () -> new IllegalArgumentException("El paquete no existe.")));
            items.set(i, nuevo);
        });
    }

    public void eliminar(String codigo) {
        aplicar(() -> {
            if (!items.removeIf(p -> p.codigo().equalsIgnoreCase(codigo))) {
                throw new IllegalArgumentException("El paquete no existe.");
            }
        });
    }

    /** Resta los cupos vendidos. Todo o nada: si un paquete no alcanza, no se descuenta ninguno. */
    public void descontarCupos(List<DetalleVenta> detalles) {
        ajustarCupos(detalles, -1);
    }

    /** Devuelve los cupos (se usa para deshacer si la venta no pudo guardarse). */
    public void devolverCupos(List<DetalleVenta> detalles) {
        ajustarCupos(detalles, 1);
    }

    private void ajustarCupos(List<DetalleVenta> detalles, int signo) {
        aplicar(() -> {
            for (DetalleVenta d : detalles) {
                Optional<PaqueteTuristico> encontrado = buscarPorCodigo(d.codigoPaquete());
                if (encontrado.isEmpty()) {
                    if (signo > 0) {
                        continue;
                    }
                    throw new IllegalStateException("El paquete " + d.codigoPaquete() + " ya no existe.");
                }
                PaqueteTuristico p = encontrado.get();
                int nuevos = p.cupos() + signo * d.personas();
                if (nuevos < 0) {
                    throw new IllegalStateException("Cupos insuficientes en " + p.codigo() + ".");
                }
                items.set(items.indexOf(p), p.conCupos(nuevos));
            }
        });
    }
}
