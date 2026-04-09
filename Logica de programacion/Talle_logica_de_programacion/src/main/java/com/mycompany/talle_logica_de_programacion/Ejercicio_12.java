/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.talle_logica_de_programacion;

import java.util.Scanner;

public class Ejercicio_12 {
    
    public static void main(String[] args){
        
        String nombre;
        int nivel;
        double puntuacion;
        double dinero;
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Ingrese su nombre");
        nombre = entrada.nextLine();
        System.out.println("""
                           Ingrese su nivel laborar
                           1) Inaceptable
                           2) Aceptable
                           3) Meritorio
                           """);
        nivel = entrada.nextInt();
        
        if (nivel == 1) {
            
            dinero = (0.0 * 2400) + 2400;
            System.out.println("Su desempeño es Inaceptable, por lo tanto su dinero es: "+ dinero);
            
        }else if(nivel == 2){
            
            dinero = (0.4 * 2400) + 2400;
            System.out.println("Su desempeño es Aceptable, por lo tanto su dinero es: "+ dinero);
            
        }else{
            
            dinero = (0.6 * 2400) + 2400;
            System.out.println("Su desempeño es Meritorio, por lo tanto su dinero es: "+ dinero);
            
        }
        
        
        
        
        
        
        
    }
    
}
