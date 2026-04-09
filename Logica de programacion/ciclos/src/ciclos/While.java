/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ciclos;

import java.util.Scanner;

/**
 *
 * @author desarrollo
 */
public class While {
    
    public static void main(String[] args){
        
        /*
        while -> mientras
        while(condicion mientras){
            ejecucion
        }
        */
        /*
        realizar cuenta del uno al diez
        */
        //codigo con ciclo for
        /*
        el ciclo for es muy util para cuando yo de entreada se determinar
        cuantas veces se va a ejecutar un codigo
        
        for(int i=1; i<=10; i++){
            System.out.println("x: "+i);
        }
        
        //codigo con ciclo while
        /*
        el ciclo while es muy util par acuando yo de entrada no se determinar
        cuantas veces se va a ejecutar un codigo
        
        int i=1;
        while(i<=10){
            System.out.println("X: "+ i);
            i++;
        }
        
        /*
        generar un programa que muestre un menu que diga si quiero continuar o
        salir del programa
        */
        
       /* char eleccion = 's';        
        
        while(eleccion != 'n'){
            System.out.println("""
                           Favor elejir una de las siguientes opcciones
                           s) Para continuar
                           n) Para salir
                           """);
        Scanner ingreso = new Scanner(System.in);
        eleccion = ingreso.next().charAt(0);
            switch(eleccion){
                case 's':
                    System.out.println("Gracias por continuar con nosotros");
                 break;
                 case 'S':
                    System.out.println("Gracias por continuar con nosotros");
                 break;
                case 'n':
                    System.out.println("Gracias por utilizar nuestro sistema\n"
                                       + "Chao");
                 break;
                 case 'N':
                    System.out.println("Gracias por utilizar nuestro sistema\n"
                                       + "Chao");
                 break;
                default:
                    System.out.println("La opcion ingresada es incorreta\n"
                                       + "Favor intentar nuevamente");
            }
            
        }
        */
                
        char eleccion = ' ';
        double x = 0;
        double y = 0;
        Scanner sc = new Scanner(System.in);
         
        while(eleccion != '5'){
        System.out.println("Ingrese el valor de X:");
        x = sc.nextDouble();
        System.out.println("Ingrese el valor de Y:");
        y = sc.nextDouble();
        
        double suma = x + y;
        double resta = x - y;
        double division = x / y;
        double multiplicacion = x * y;
        
        System.out.println("""
                           Que operacion desea realizar
                           1)Suma
                           2)Resta
                           3)Multiplicacion
                           4)Divison
                           5)Salir
                           """);
        Scanner seleccion = new Scanner(System.in);
        eleccion = seleccion.next().charAt(0);
        
        
        switch(eleccion){
            case '1':
                System.out.println("La suma es: "+ suma);
                break;
            case '2':
                System.out.println("La resta es: "+ resta);
                break;
            case '3':
                System.out.println("La division es: "+ division);
                break;
            case '4':
                System.out.println("La multiplicacion es: "+ multiplicacion);
                break;
            case '5':
                System.out.println("Gracias por interactuar con nosotros");
                break;
            default:
                System.out.println("La opccion a elejir, no es correcta\n"
                +"Intenta de nuevo");
        }
        } 
        
        
        
    }
    
}
