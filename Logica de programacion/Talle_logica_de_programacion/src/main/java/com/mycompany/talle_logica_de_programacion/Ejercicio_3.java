/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.talle_logica_de_programacion;

import java.util.Scanner;

public class Ejercicio_3 {
    
    public static void main(String[] args){
        
        String fecha1,fecha2,fecha3,fecha4,fecha5;
        int Cantidad_galletas1,Cantidad_galletas2,Cantidad_galletas3,Cantidad_galletas4,Cantidad_galletas5;
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Ingrese la fecha de la llegada de la primera caja de galletas");
        fecha1 = entrada.nextLine();
        System.out.println("Ingrese la cantidad de galletas en la primera caja");
        Cantidad_galletas1 = entrada.nextInt();
        entrada.nextLine();
        
        System.out.println("Ingrese la fecha de la llegada de la segunda caja de galletas");
        fecha2 = entrada.nextLine();
        System.out.println("Ingrese la cantidad de galletas en la segunda caja");
        Cantidad_galletas2 = entrada.nextInt();
        entrada.nextLine();
        
        System.out.println("Ingrese la fecha de la llegada de la tercera caja de galletas");
        fecha3 = entrada.nextLine();
        System.out.println("Ingrese la cantidad de galletas en la tercera caja");
        Cantidad_galletas3 = entrada.nextInt();
        entrada.nextLine();
        
        System.out.println("Ingrese la fecha de la llegada de la cuarta caja de galletas");
        fecha4 = entrada.nextLine();
        System.out.println("Ingrese la cantidad de galletas en la cuarta caja");
        Cantidad_galletas4 = entrada.nextInt();
        entrada.nextLine();
        
        System.out.println("Ingrese la fecha de la llegada de la quinta caja de galletas");
        fecha5 = entrada.nextLine();
        System.out.println("Ingrese la cantidad de galletas en la quinta caja");
        Cantidad_galletas5 = entrada.nextInt();
        entrada.nextLine();
        
        int suma = Cantidad_galletas1 + Cantidad_galletas2 + Cantidad_galletas3 +Cantidad_galletas4 + Cantidad_galletas5;
        
        System.out.println("\nRegistro");
        System.out.println("   Fecha "   +  "        " +    "  Galletas");
        System.out.println("1) "+ fecha1 + "        " +  Cantidad_galletas1);
        System.out.println("2) "+ fecha2 + "        " +  Cantidad_galletas2);
        System.out.println("3) "+ fecha3 + "        " +  Cantidad_galletas3);
        System.out.println("4) "+ fecha4 + "        " +  Cantidad_galletas4);
        System.out.println("5) "+ fecha5 + "        " +  Cantidad_galletas5);
        System.out.println("__________________________________");
        System.out.println("Total: "+ suma);
        
        
        
        
    }
    
}
