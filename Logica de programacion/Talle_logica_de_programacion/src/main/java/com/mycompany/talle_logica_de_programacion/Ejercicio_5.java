/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.talle_logica_de_programacion;

import java.util.Scanner;

public class Ejercicio_5 {
    
    public static void main(String[] args){
       
        double x = ' ';
        double y = ' ';
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Ingrese el valor de X");
        x = entrada.nextDouble();
      
        System.out.println("Ingrese el valor de Y");
        y = entrada.nextDouble();
        
        double suma = x + y;
        double resta = x - y;
        double multiplicacion = x * y;
        double division = x / y;
        double modulo = x % y;
            
        System.out.println("\nOperaciones Matematicas");
        System.out.println("______________________________");
        System.out.println("Suma:  " + suma);
        System.out.println("Resta:  " + resta);
        System.out.println("Multiplicacion:  " + multiplicacion);
        System.out.println("Division:  " + division);
        System.out.println("Modulo:  " + modulo);
    
        
        
        
    }
    
}
