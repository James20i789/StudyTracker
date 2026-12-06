/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import UTIL.Validador;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

/** Venta con una o varias líneas. El total se calcula siempre a partir de las líneas (nunca se guarda aparte). */
/**
 *
 * @author James Rios
 */
public record Venta(String numero, LocalDateTime fecha, String dniCliente, List<DetalleVenta> detalles) {

    public Venta {
        numero = Validador.requerido(numero, "número de venta");
        Objects.requireNonNull(fecha, "fecha");
        if (!Validador.esDni(dniCliente)) {
            throw new IllegalArgumentException("DNI de cliente no válido.");
        }
        detalles = List.copyOf(detalles);
        if (detalles.isEmpty()) {
            throw new IllegalArgumentException("La venta debe tener al menos un paquete.");
        }
    }

    public BigDecimal total() {
        return detalles.stream().map(DetalleVenta::subtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}   
