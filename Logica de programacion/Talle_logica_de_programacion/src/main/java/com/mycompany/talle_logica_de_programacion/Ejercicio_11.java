/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.talle_logica_de_programacion;

import java.util.Scanner;

public class Ejercicio_11 {
    
    public static void main(String[] args){
        
        double producto;
        String nombre_producto;
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Ingre el nombre del producto");
        nombre_producto = entrada.nextLine();
        System.out.println("Ingrese el valor del producto");
        producto = entrada.nextDouble();
        
        double IVA = producto * 1.21;
        
        System.out.println("El precio total del producto incluyendo el IVA es de: "+ IVA);
        
        
        
    }
    
}
