/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import UTIL.Consola;
import UTIL.Validador;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/** Paquete turístico a la venta. 'cupos' son las plazas que aún se pueden vender. */

/** @author James Rios */

public record PaqueteTuristico(String codigo, String nombre, String destino, int dias,
                               BigDecimal precioPorPersona, int cupos) {

    public PaqueteTuristico {
        codigo = Validador.requerido(codigo, "código").toUpperCase();
        if (!Validador.esCodigo(codigo)) {
            throw new IllegalArgumentException("Código no válido (2 a 12 letras, números o guion).");
        }
        nombre = Validador.requerido(nombre, "nombre");
        destino = Validador.requerido(destino, "destino");
        if (dias < 1) {
            throw new IllegalArgumentException("La duración debe ser de al menos 1 día.");
        }
        Objects.requireNonNull(precioPorPersona, "precio");
        if (precioPorPersona.signum() <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero.");
        }
        precioPorPersona = precioPorPersona.setScale(2, RoundingMode.HALF_UP);
        if (cupos < 0) {
            throw new IllegalArgumentException("Los cupos no pueden ser negativos.");
        }
    }

    public PaqueteTuristico conCupos(int nuevosCupos) {
        return new PaqueteTuristico(codigo, nombre, destino, dias, precioPorPersona, nuevosCupos);
    }

    public PaqueteTuristico conPrecio(BigDecimal nuevoPrecio) {
        return new PaqueteTuristico(codigo, nombre, destino, dias, nuevoPrecio, cupos);
    }

    @Override
    public String toString() {
        return String.format("%s - %s (%s, %d días) %s por persona, %d cupos",
                codigo, nombre, destino, dias, Consola.soles(precioPorPersona), cupos);
    }
}
