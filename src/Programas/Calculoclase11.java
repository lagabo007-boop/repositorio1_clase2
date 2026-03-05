/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Programas;

/**
 *
 * @author lagab
 */


import java.util.Scanner;

public class Calculoclase11 {
    public static void main(String[] args) {
        String vendedor;
        double venta1, venta2, venta3, venta4, venta5, tv, pv;
        Scanner lectura = new Scanner(System.in);
        System.out.println("Registro de ventas");
        System.out.print("Ingrese nombre del vendedor: ");
        vendedor = lectura.nextLine();
        System.out.print("Ingresar venta 1: ");
        venta1 = lectura.nextDouble();
        System.out.print("Ingresar venta 2: ");
        venta2 = lectura.nextDouble();
        System.out.print("Ingresar venta 3: ");
        venta3 = lectura.nextDouble();
        System.out.print("Ingresar venta 4: ");
        venta4 = lectura.nextDouble();
        System.out.print("Ingresar venta 5: ");
        //NUEVO -->
        venta5 = lectura.nextDouble();
        tv = venta1 + venta2 + venta3 + venta4 + venta5;
        pv = tv / 5;
        System.out.println("El vendedor es: " + vendedor);
        System.out.println("El total de ventas es: " + tv);
        System.out.println("El promedio de ventas es: " + pv);
     // NUEVO: evaluar desempeño
        if (tv >= 1000) {
            System.out.println("Buen desempeño en ventas.");
        } else {
            System.out.println("Debe mejorar sus ventas.");
        }
    }

}
    

