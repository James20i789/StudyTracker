/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTIL;

/**
 *
 * @author Usuario
 */
public class Proceso {
    private static lectura leer = new lectura();
    public static void factorial(){
        System.out.println("****FACTORIAL****");
        int fact = 0, num;
        System.out.println("Ingresa un número: ");
        num = leer.entero();
        for (int i = 1; i < fact; i++) {
            
        }
        System.out.println("Resultado: ");
        String fac = null;
        System.out.println(">" + num + "!=" + fac);
    }
    public static void mayordeEdad(){
        System.out.println("****MAYOR DE EDAD****");
        int edad; 
        System.out.println("EDAD: ");
        edad = leer.entero();
        System.out.println("RESULTADO: ");
        if (edad>=18) {
            System.out.println("Mayor de edad: ");
        } else if (edad>=0){
            System.out.println("Menor de edad: ");
        }else{
            System.out.println("Edad no válida: ");
           }
    }
    public static void parImpar(){
        System.out.println("****PAR - IMPAR****");
        int num;
        System.out.println("Número: ");
        num = leer.entero();
        System.out.println("RESULTADO: ");
        if (num%2==0) {
            System.out.println("PAR: ");
        } else {
            System.out.println("IMPAR: ");
        }
    }
    public static void Salir(){
        System.out.println("SALIENDO DEL SISTEMA ..........");
    }
   
    
    
}
