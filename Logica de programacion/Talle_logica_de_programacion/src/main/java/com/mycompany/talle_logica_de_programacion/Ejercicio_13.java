/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.talle_logica_de_programacion;

import java.util.Scanner;

public class Ejercicio_13 {
    
    public static void main(String[] args){
        
        double monto;
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Ingrese el montro de venta para los repuestos");
        monto = entrada.nextDouble();
        
        if (monto < 500) {
            
            System.out.println("El monto es menor a 500, por lo tanto no hay descuento");
            
        }else if(monto >= 500 && monto <= 1000){
            
            double porcentaje = monto - ((monto * 5) / 100);
            System.out.println("El monto esta entre 500 y 1000, se le aplicara el 5% de descuento, el valor a pagar sera de: "+ porcentaje);
        
        }else if (monto >=1000 && monto <=7000) {
            
            double porcentaje = monto - ((monto * 11) / 100);
            System.out.println("El monto esta entre 1000 y 7000, se le aplicara el 11% de descuento, el valor a pagar sera de: "+ porcentaje);
            
        }else if (monto >=7000 && monto <=15000) {
            
            double porcentaje = monto - ((monto * 18) / 100);
            System.out.println("El monto esta entre 7000 y 15000, se le aplicara el 18% de descuento, el valor a pagar sera de: "+ porcentaje);
            
        }else{
        
            double porcentaje = monto - ((monto * 25) / 100);
            System.out.println("El monto es superior a 15000, se le aplicara el 25% de descuento, el valor a pagar sera de: "+ porcentaje);
            
    }
        
        
        
        
        
    }
    
}
