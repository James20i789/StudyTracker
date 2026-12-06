/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package VISTACONTROL;

import UTIL.Proceso;
import UTIL.lectura;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class INDEX {

    private static lectura leer = new lectura();
    private static Proceso pro = new Proceso();
    private static Cliente cliente = null;
    private static Ventas ventas = null;

    //Menú de opciones
    public static void menu() {
        System.out.println("\n=====================================");
        System.out.println("             MENÚ PRINCIPAL               ");
        System.out.println("=========================================");
        System.out.println("1. FACTORIAL");
        System.out.println("2. MAYOR DE EDAD");
        System.out.println("3. PAR - IMPAR");
        System.out.println("4. Registrar Cliente");
        System.out.println("5. Registrar Venta");
        System.out.println("6.SALIR");
        System.out.println("Selccionar una opción |1-6|: ");

    }

    public static void inicio() {
        int op;
        do {
            menu();
            op = leer.entero();

            switch (op) {
                case 1:
                    pro.factorial();
                    break;
                case 2:
                    pro.mayordeEdad();
                    break;
                case 3:
                    pro.parImpar();
                    break;
                case 4:
                    reg_cliente();
                    break;
                case 5:
                    reg_venta();
                    break;
                case 6:
                    pro.Salir();
                    break;
                default:
                    System.out.println("ERROR: XXX");
            }
        } while (op != 6);
        leer.cerrar();
    }

    public static void reg_cliente() {
        String name, surname, dni, address;
        System.out.println("**********REGISTRAR CLIENTE**********");
        System.out.println("\nname:");
        name = leer.cadena();
        System.out.println("surname: ");
        surname = leer.cadena();
        System.out.println("dni: ");
        dni = leer.cadena();
        System.out.println("address: ");
        address = leer.cadena();

        cliente = new Cliente(name, surname, dni, address);
        System.out.println("Registro Satisfactorio" + cliente);
    }

    public static void reg_venta() {
        String num, producto;
        double total = 0, cantidad, costo;

        System.out.println("*****REGISTRAR VENTA****");
        if (cliente == null) {
            System.out.println("REGISTRAR CLIENTE: ");
        } else {
            System.out.println("\nnumVenta");
            num = leer.cadena();
            System.out.println("PRODUCTO");
            producto = leer.cadena();
            System.out.println("CANTIDAD");
            cantidad = leer.decimal();
            System.out.println("COSTO");
            costo = leer.decimal();

            String fecha = new SimpleDateFormat("dd//MM/yyyy").format(new Date());
            total = cantidad * costo;
            System.out.println("Cliente existente: " + cliente);
            System.out.println("Venta satisfactoria: " + ventas);
        }
    }

    public static void main(String[] args) {
        inicio();
    }
}

class Cliente {

    private String name;
    private String surname;
    private String dni;
    private String address;
    private String fullname;

    //constructor
    public Cliente(String name, String surname, String dni, String address) {
        this.name = name;
        this.surname = surname;
        this.dni = dni;
        this.address = address;
        this.fullname = name + "" + surname;
    }

    @Override
    public String toString() {
        return String.format("Cliente: %s(DNI: %s) ", fullname, dni);
    }
}

class Ventas {

    private String num;
    private String fechaVenta;
    private Cliente cliente;
    private String producto;
    private double cantidad;
    private double costo;
    private double total;

    public Ventas(String num, String fechaVenta, String producto, double cantidad, double costo, double total) {
        this.num = num;
        this.fechaVenta = fechaVenta;
        this.cliente = cliente;
        this.producto = producto;
        this.cantidad = cantidad;
        this.costo = costo;
        this.total = total;
    }

    @Override
    public String toString() {
        return "Ventas{" + "num=" + num + ", fechaVenta=" + fechaVenta + ", cliente=" + cliente + ", producto=" + producto + ", cantidad=" + cantidad + ", costo=" + costo + ", total=" + total + '}';
    }

}

