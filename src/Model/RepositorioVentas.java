/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import UTIL.Persistencia;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Cada venta ocupa UNA línea del archivo:
 * numero|fecha|dni|codigo1|nombre1|personas1|precio1|codigo2|nombre2|personas2|precio2 ...
 */

/**
 *
 * @author James Rios
 */
public final class RepositorioVentas extends RepositorioBase<Venta> {

    public RepositorioVentas() {
        super("ventas.dat");
        cargar();
    }

    @Override
    protected String aLinea(Venta v) {
        List<String> campos = new ArrayList<>(List.of(v.numero(), v.fecha().toString(), v.dniCliente()));
        for (DetalleVenta d : v.detalles()) {
            campos.add(d.codigoPaquete());
            campos.add(d.nombrePaquete());
            campos.add(String.valueOf(d.personas()));
            campos.add(d.precioUnitario().toPlainString());
        }
        return Persistencia.unir(campos.toArray(new String[0]));
    }

    @Override
    protected Venta deLinea(List<String> f) {
        if (f.size() < 7 || (f.size() - 3) % 4 != 0) {
            throw new IllegalArgumentException("Línea de venta incompleta.");
        }
        List<DetalleVenta> detalles = new ArrayList<>();
        for (int i = 3; i < f.size(); i += 4) {
            detalles.add(new DetalleVenta(f.get(i), f.get(i + 1), Integer.parseInt(f.get(i + 2)),
                    new BigDecimal(f.get(i + 3))));
        }
        return new Venta(f.get(0), LocalDateTime.parse(f.get(1)), f.get(2), detalles);
    }

    /** El siguiente número se calcula con lo ya guardado, así no se repite al reiniciar el programa. */
    public String siguienteNumero() {
        int max = items.stream()
                .map(Venta::numero)
                .filter(n -> n.matches("V-\\d+"))
                .mapToInt(n -> Integer.parseInt(n.substring(2)))
                .max().orElse(0);
        return String.format("V-%04d", max + 1);
    }

    public void registrar(Venta venta) {
        aplicar(() -> {
            if (buscarPorNumero(venta.numero()).isPresent()) {
                throw new IllegalStateException("Ya existe la venta " + venta.numero() + ".");
            }
            items.add(venta);
        });
    }

    public Optional<Venta> buscarPorNumero(String numero) {
        return items.stream().filter(v -> v.numero().equalsIgnoreCase(numero)).findFirst();
    }

    public List<Venta> ventasDe(String dni) {
        return items.stream().filter(v -> v.dniCliente().equals(dni)).toList();
    }

    public boolean existeVentaDe(String dni) {
        return items.stream().anyMatch(v -> v.dniCliente().equals(dni));
    }
}
