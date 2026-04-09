/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package log_jueves.pasosenjave2;

import java.util.Scanner;

/**
 *
 * @author davee
 */
public class Actividad1 {
    
    public static void main(String[] args) {
        
        int bus = 1, buseta1 = 2, buseta2 = 3, colectivo1 = 4, colectivo2 = 5, colectivo3 = 6;
        double precio_bus = 2200, precio_buseta = 2500, precio_colectivo = 3500;
        double pasajeros;
        double totalRecolectado;
        Scanner entrada = new Scanner(System.in);
       
        System.out.println("Registro \n");
        System.out.println("Ingrese los Pasajeros del bus ");
        bus = entrada.nextInt();
        System.out.println("Pasajeros del bus son " + bus);
        totalRecolectado = bus * precio_bus;
        System.out.println("Total Recolectado " + totalRecolectado);
        pasajeros = precio_bus * bus * 0.2;
        System.out.println("Pago del conductor " + pasajeros);
        entrada.nextLine();
       
       
        System.out.println("Ingrese los Pasajeros de la buseta ");
        buseta1 = entrada.nextInt();
        System.out.println("Pasajeros de la buseta son " + buseta1);
        totalRecolectado = buseta1 * precio_buseta;
        System.out.println("Total Recolectado " + totalRecolectado);
        pasajeros = precio_buseta * buseta1 * 0.2;
        System.out.println("Pago del conductor " + pasajeros);
       
        System.out.println("Ingrese los Pasajeros de la buseta2 ");
        buseta2 = entrada.nextInt();
        System.out.println("Pasajeros de la buseta son " + buseta2);
        totalRecolectado = buseta2 * precio_buseta;
        System.out.println("Total Recolectado " + totalRecolectado);
        pasajeros = precio_buseta * buseta2 * 0.2;
        System.out.println("Pago del conductor " + pasajeros);
       
        System.out.println("Ingrese los Pasajeros del colectivo ");
        colectivo1 = entrada.nextInt();
        System.out.println("Pasajeros del colectivo son " +  colectivo1);
        totalRecolectado = colectivo1 * precio_colectivo;
        System.out.println("Total Recolectado " + totalRecolectado);
        pasajeros = precio_colectivo * colectivo1 * 0.2;
        System.out.println("Pago del conductor " + pasajeros);
       
        System.out.println("Ingrese los Pasajeros del colectivo 2 ");
        colectivo2 = entrada.nextInt();
        System.out.println("Pasajeros del colectivo son " +  colectivo2);
        totalRecolectado = colectivo2 * precio_colectivo;
        System.out.println("Total Recolectado " + totalRecolectado);
        pasajeros = precio_colectivo * colectivo2 * 0.2;
        System.out.println("Pago del conductor " + pasajeros);
       
        System.out.println("Ingrese los Pasajeros del colectivo3 ");
        colectivo3 = entrada.nextInt();
        System.out.println("Pasajeros del colectivo son " +  colectivo3);
        totalRecolectado = colectivo3 * precio_colectivo;
        System.out.println("Total Recolectado " + totalRecolectado);
        pasajeros = precio_colectivo * colectivo3 * 0.2;
        System.out.println("Pago del conductor " + pasajeros);
    
    }
    
}
