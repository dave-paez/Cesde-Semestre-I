/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_x;

import java.util.Scanner;

public class Programacion_Modular2 {
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        
        /*
        se requiere creear u nprograma que permita calcular el area y el preimetro
        del cuadrado y el triangulo
        */
        
        int opcion = 0;
        
        System.out.println("Bienvenido al sistema de calculadora de figuras geometricas");
        
        do {
            System.out.println("""
                               Favor seleccionar el tipo de figura a calcular
                               1) Cuadrado
                               2) Triangulo
                               3) Salir
                               """);
            opcion = sc.nextInt();
            switch(opcion){
                case 1:
                    //Ir al metodo de calcular el cuadrado
                    calcularCuadrado();
                    break;
                    
                case 2:
                    //Ir al metodo de calcular el triangulo
                    calcularTriangulo();
                    break;
                    
                case 3:
                    System.out.println("Gracias por usar nuestra calculadora");
                    break;
                    
                default:
                    System.out.println("Opcion invalida");
            }
            
        } while (opcion !=3);
        
    }
    
    public static void calcularCuadrado(){
        double lado, area, perimetro;
        System.out.println("Bienvenido al sistema del calculo del cuadrado");
        System.out.println("Favor el lado del cuadrado");
        lado = sc.nextDouble();
        area = Math.pow(lado, 2);
        perimetro = lado*4;
        System.out.println("El cuadrado de lado "+lado);
        System.out.println("Tiene de area "+area);
        System.out.println("Tiene de perimetro "+perimetro);
    }
    
    public static void calcularTriangulo(){
        double base, altura, area, perimetro;
        System.out.println("Bienvenido al sistema del calculo del triangulo");
        System.out.println("Favor ingresar la base del triangulo");
        base = sc.nextDouble();
        System.out.println("Favor ingresar la altura del triangulo");
        altura = sc.nextDouble();
        area = (base * altura)/2;
        perimetro = base*3;
        System.out.println("El triangulo con base "+base+" y altura "+altura);
        System.out.println("Tiene de area "+area);
        System.out.println("Tiene de perimetro "+perimetro);
    }
}
