/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import UTIL.Validador;
import java.math.BigDecimal;
import java.util.Objects;

/** Una línea de la venta. Guarda nombre y precio "congelados" al momento de vender. */

/** @author James Rios */

public record DetalleVenta(String codigoPaquete, String nombrePaquete, int personas, BigDecimal precioUnitario) {

    public DetalleVenta {
        codigoPaquete = Validador.requerido(codigoPaquete, "código del paquete");
        nombrePaquete = Validador.requerido(nombrePaquete, "nombre del paquete");
        if (personas < 1) {
            throw new IllegalArgumentException("Debe haber al menos 1 persona.");
        }
        Objects.requireNonNull(precioUnitario, "precio");
    }

    public BigDecimal subtotal() {
        return precioUnitario.multiply(BigDecimal.valueOf(personas));
    }
}
