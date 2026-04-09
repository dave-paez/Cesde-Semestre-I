/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.talle_logica_de_programacion;

import java.util.Scanner;

public class Ejercicio_4 {
    
    public static void main(String[] args){
            
        String lote1,lote2,lote3;
        String llantas1,llantas2,llantas3;
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Ingrese el numero del primer lote");
        lote1 = entrada.nextLine();
        System.out.println("Ingre la cantidad de llantas");
        llantas1 = entrada.nextLine();
        
        System.out.println("Ingrese el numero del segundo lote");
        lote2 = entrada.nextLine();
        System.out.println("Ingre la cantidad de llantas");
        llantas2 = entrada.nextLine();
        
        System.out.println("Ingrese el numero del tercer lote");
        lote3 = entrada.nextLine();
        System.out.println("Ingre la cantidad de llantas");
        llantas3 = entrada.nextLine();
        
        char ultimo_caracter1 = llantas1.charAt(llantas1.length()-1);
        char ultimo_caracter2 = llantas2.charAt(llantas2.length()-1);
        char ultimo_caracter3 = llantas3.charAt(llantas3.length()-1);
        
        int resultado1 = (ultimo_caracter1 % 2 == 0)? 0:1;
        int resultado2 = (ultimo_caracter2 % 2 == 0)? 0:1;
        int resultado3 = (ultimo_caracter3 % 2 == 0)? 0:1;
        
        System.out.println("\nRegistro");
        System.out.println("   Numero de lote " + "   Cantidad de llantas " + "   Par o Impar");
        System.out.println("1) " + lote1 + "                 " + llantas1 + "                  " + resultado1);
        System.out.println("2) " + lote2 + "                 " + llantas2 + "                  " + resultado2);
        System.out.println("3) " + lote3 + "                 " + llantas3 + "                  " + resultado3);
        
        
        
        
        
    }
    
}
