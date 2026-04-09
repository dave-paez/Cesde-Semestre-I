/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyecto_x;

import java.util.Scanner;

public class Programacion_Modular {
    
    //creacion de variables globales
    static double num1, num2, resultado;
    
    public static void main(String[] args) {
        
        /*
        crear un programa que permita ejecutar las funciones basicas 
        de una calculadora, suma, resta, multiplicacion y division
        */
        
        //variables y/o arreglos
        
        
        int opcion = 0;
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Bienvenido a la calculadora\n");
        
        do {
            
            System.out.println("Favor ingresar el numero 1");
            num1 = sc.nextDouble();
            System.out.println("Favor ingresar el numero 2");
            num2 = sc.nextDouble();
            System.out.println("Favor seleccionar una de las siguentes operaciones");
            System.out.println("""
                               1) Suma
                               2) Resta
                               3) Multiplicacion
                               4) Division
                               5) Salir
                               """);
            opcion = sc.nextInt();
            
            switch(opcion){
                case 1:
                    //Ir al metodo de sumar numeros;
                    System.out.println(sumarNumeros(num1, num2));
                    break;
                
                case 2:
                    //Ir al metodo de restar numeros;
                    System.out.println(restarNumeros(num1, num2));
                    break;
                    
                case 3:
                    //Ir al metodo de multiplicar numeros;
                    multiplicarNumeros(num1,num2);
                    break;
                    
                case 4:
                    //Ir al metodo de dividir numeros;
                    dividirNumeros(num1,num2);
                    break;
                   
                case 5:
                    System.out.println("Gracias por utilizar la calculadora");
                    break;
                    
                default:
                    System.out.println("La operacion elejida no es correcta");
            }
            
        } while (opcion != 5);
        
        
        
        
    }

        //creacion de metodos
        
        public static double sumarNumeros(double num1,double num2){
            resultado = num1 + num2;
            return resultado;
    }
        
        public static double restarNumeros(double num1,double num2){
            resultado = num1 - num2;
            return resultado;
    }
      
        public static void multiplicarNumeros(double num1,double num2){
            resultado = num1 * num2;
            System.out.println(resultado);
    }
        
        public static void dividirNumeros(double num1,double num2){
            resultado = num1 / num2;
            System.out.println(resultado);
    }
        
        
}
