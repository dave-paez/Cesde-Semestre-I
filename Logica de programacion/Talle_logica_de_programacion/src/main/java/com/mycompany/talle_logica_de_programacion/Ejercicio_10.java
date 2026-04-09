/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.talle_logica_de_programacion;

import java.util.Scanner;

public class Ejercicio_10 {
    
    public static void main(String[] args){
        
        String nombre;
        byte edad;
        double ingresos;
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Ingre su nombre");
        nombre = entrada.nextLine();
        System.out.println("Ingre su edad");
        edad = entrada.nextByte();
        System.out.println("Ingrese sus ingresos");
        ingresos = entrada.nextDouble();
        
        if (edad >= 16) {
            
            System.out.println("Usuari@: "+ nombre +" Puede tributar su impuesto");
            
            if (ingresos >= 1000) {
                
                System.out.println("Tus ingresos son suficientes para tributar tu impuesto");
                
            }else {
                System.out.println("Tus ingresos no son suficientes para tributar tus impuestos");
            }
            
        }else{
            
            System.out.println("No tienes la edad suficiente para tributar tus impuestos");
            
        }
        
        
    }
       
    
    
}
