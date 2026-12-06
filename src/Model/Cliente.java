/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import UTIL.Validador;

/** Cliente de la agencia. Es inmutable: para "modificarlo" se crea uno nuevo (ver RepositorioClientes.reemplazar). */
/** @author James Rios */

public record Cliente(String dni, String nombres, String apellidos, String telefono, String direccion) {

    public Cliente {
        if (!Validador.esDni(dni)) {
            throw new IllegalArgumentException("El DNI debe tener exactamente 8 dígitos.");
        }
        nombres = Validador.requerido(nombres, "nombres");
        apellidos = Validador.requerido(apellidos, "apellidos");
        telefono = telefono == null ? "" : telefono.trim();
        if (!telefono.isEmpty() && !Validador.esTelefono(telefono)) {
            throw new IllegalArgumentException("Teléfono no válido.");
        }
        direccion = direccion == null ? "" : direccion.trim();
    }

    /** Corrige el error original: antes el nombre y el apellido salían pegados (sin espacio). */
    public String nombreCompleto() {
        return nombres + " " + apellidos;
    }

    @Override
    public String toString() {
        return String.format("%s (DNI: %s)", nombreCompleto(), dni);
    }
}
