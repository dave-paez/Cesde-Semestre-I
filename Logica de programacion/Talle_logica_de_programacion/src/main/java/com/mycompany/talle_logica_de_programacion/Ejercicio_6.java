/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.talle_logica_de_programacion;

import java.util.Scanner;

public class Ejercicio_6 {
    
    public static void main(String[] args){
        
        double x = ' ';
        double y = ' ';
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Ingrese el valor de X");
        x = entrada.nextDouble();
        System.out.println("Ingrese el valor de Y");
        y = entrada.nextDouble();
        
        if (x > y) {
            System.out.println("X es mayor que Y ");
            
        }else if(x == y){
            System.out.println("X es igual que Y");
            
        }else{
            System.out.println("X es menor que Y");
        
        }
        
        
        
    }
    
}
