/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arreglos;

import java.util.Scanner;

public class Arreglos2 {
    
    public static void main(String[] args) {
        
        //variables y arreglos
        String nombre;
        String[] nombres;
        double[] pesos;
        double[] alturas;
        double[] imc;
        int cantidad;
        Scanner sc = new Scanner(System.in);
        
        //ingresar los datos
        System.out.println("""
                           Bienvenido al sistema de informacion del GYM cuerpo y mente
                           """);
        System.out.println("Señor administrador, favor indicar la cantidad de clientes a "
                + "registrar");
        cantidad = sc.nextInt();
        
        nombres = new String[cantidad];
        alturas = new double[cantidad];
        pesos = new double[cantidad];
        imc = new double[cantidad];
        
        for (int i = 0; i < cantidad; i++) {
            sc.nextLine();
            System.out.println("\nSeñor administrador, favor indicar el "
                    + "nombre del cleinte "+ (i+1));
            nombres[i] = sc.nextLine();
            System.out.println("\nSeñor administrador, favor indicar la "
                    + "altura del cleinte "+ nombres[i]);
            alturas[i] = sc.nextDouble();
            System.out.println("Señor administrador, favor indicar el "
                    + "peso del cleinte "+ nombres[i]);
            pesos[i] = sc.nextDouble();
            imc[i] = pesos[i]/Math.pow(alturas[i],2);
        }
        //mostrar los datos
        System.out.println("Lista de clientes");
        System.out.println("nombre    |    altura    |    peso    |    imc");
        for (int k = 0; k < nombres.length; k++) {
            System.out.println(nombres[k]+" |   "+ alturas[k]+" |   "+pesos[k]+" |   "+
                    imc[k]+"\n");    
        }
        sc.nextLine();
        //mostrar los datos de un cliente en particular por su usario
        System.out.println("Señor admin favor ingresar el nombre del cliente a consultar\n");
        nombre = sc.nextLine();
        
        for (int n = 0; n < alturas.length; n++) {
            if (nombres[n].equals(nombre)) {
                System.out.println(nombres[n]+" |   "+ alturas[n]+" |   "+pesos[n]+" |   "+
                    imc[n]);
                break;
            }else{
                if (n == (cantidad -1)){
                    System.out.println("El cliente "+ nombre +
                            " no se encuentra registrado");
                }
                continue;
            }
        }
        //actualizar los datos de un cliente mediante su nombre
        System.out.println("Señor admin favor ingresar el nombre del cliente "
                + "a actualizar\n");
        nombre = sc.nextLine();
        
        for (int n = 0; n < alturas.length; n++) {
            if (nombres[n].equals(nombre)) {
                System.out.println("\nSeñor admin, favor indicar el nuevo peso del cliente"
                +nombres[n]);
                pesos[n] = sc.nextDouble();
                imc[n] = pesos[n]/Math.pow(alturas[n],2);
                System.out.println("cliente "+nombres[n]+" actualizado con exito\n");
                System.out.println(nombres[n]+" |   "+ alturas[n]+" |   "+pesos[n]+" |   "+
                    imc[n]);
                break;
            }else{
                if (n == (cantidad -1)){
                    System.out.println("El cliente "+ nombre +
                            " no se encuentra registrado");
                }
                continue;
            }
        }
        sc.nextLine();
        //eliminar informacion de un cliente mediante su nombre
        
        System.out.println("Señor admin favor ingresar el nombre del cliente "
                + "a eliminar\n");
        nombre = sc.nextLine();
        
        for (int n = 0; n < alturas.length; n++) {
            if (nombres[n].equals(nombre)) {
                nombres[n] = null;
                alturas[n] = 0;
                pesos[n] = 0;
                imc[n] = 0;
                System.out.println("El cliente "+nombres[n]+" ha sido eliminado");
                break;
            }else{
                if (n == (cantidad -1)){
                    System.out.println("El cliente "+ nombre +
                            " no se encuentra registrado");
                }
                continue;
            }
        }
        System.out.println("Señor admin favor ingresar el nombre del cliente a consultar\n");
        nombre = sc.nextLine();
        
        for (int n = 0; n < alturas.length; n++) {
            if (nombres[n].equals(nombre)) {
                System.out.println(nombres[n]+" |   "+ alturas[n]+" |   "+pesos[n]+" |   "+
                    imc[n]);
                break;
            }else{
                if (n == (cantidad -1)){
                    System.out.println("El cliente "+ nombre +
                            " no se encuentra registrado");
                }
                continue;
            }
        } 
            
    }
}
