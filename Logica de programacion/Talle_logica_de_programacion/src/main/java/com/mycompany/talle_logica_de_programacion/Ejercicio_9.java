/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.talle_logica_de_programacion;

import java.util.Scanner;

public class Ejercicio_9 {
    
    public static void main(String[] args){
        
        double radio;
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Ingrese el radio del circulo");
        radio = entrada.nextDouble();
        
        double radio_2 = radio * radio;
        double area = Math.PI * radio_2;

        System.out.println("El area del circulo es: "+ area);
        
    }
    
}
