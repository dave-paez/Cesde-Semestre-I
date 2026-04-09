/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.talle_logica_de_programacion;

import java.util.Scanner;

public class Ejercicio_2 {
    
    public static void main(String[] args){
        
        String nombre1,nombre2,nombre3;
        String apellido1,apellido2,apellido3;
        int identificacion1,identificacion2,identificacion3;
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Ingrese el nombre del primer alumno");
        nombre1 = entrada.nextLine();
        System.out.println("Ingrese el apellido del primer alumno");
        apellido1 = entrada.nextLine();
        System.out.println("Ingrese el documento del primer alumno");
        identificacion1 = entrada.nextInt();
        entrada.nextLine();
        
        System.out.println("Ingrese el nombre del segundo alumno");
        nombre2 = entrada.nextLine();
        System.out.println("Ingrese el apellido del segundo alumno");
        apellido2 = entrada.nextLine();
        System.out.println("Ingrese el documento del segundo alumno");
        identificacion2 = entrada.nextInt();
        entrada.nextLine();
        
        System.out.println("Ingrese el nombre del tercer alumno");
        nombre3 = entrada.nextLine();
        System.out.println("Ingrese el apellido del tercer alumno");
        apellido3 = entrada.nextLine();
        System.out.println("Ingrese el documento del tercer alumno");
        identificacion3 = entrada.nextInt();
        
        System.out.println(apellido1 +" "+ nombre1 +" "+ identificacion1);
        System.out.println(apellido2 +" "+ nombre2 +" "+ identificacion2);
        System.out.println(apellido3 +" "+ nombre3 +" "+ identificacion3);

        
        
        
        
    }
    
}
