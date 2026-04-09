/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.talle_logica_de_programacion;

import java.util.Scanner;

public class Ejercicio_1 {

    public static void main(String[] args) {
        String nombre1,nombre2,nombre3;
        String apellido1,apellido2,apellido3;
        byte edad1,edad2,edad3;
        String tipo_sangre1,tipo_sangre2,tipo_sangre3;
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Ingrese el nombre de la primera persona");
        nombre1 = entrada.nextLine();
        System.out.println("Ingrese el apellido de la primera persona");
        apellido1 = entrada.nextLine();
        System.out.println("Ingrese la edad de la primera persona");
        edad1 = entrada.nextByte();
        entrada.nextLine();
        System.out.println("Ingre el tipo de sangre de la primera persona");
        tipo_sangre1 = entrada.nextLine();
        
        System.out.println("Ingrese el nombre de la segunda persona");
        nombre2 = entrada.nextLine();
        System.out.println("Ingrese el apellido de la segunda persona");
        apellido2 = entrada.nextLine();
        System.out.println("Ingrese la edad de la segunda persona");
        edad2 = entrada.nextByte();
        entrada.nextLine();
        System.out.println("Ingre el tipo de sangre de la segunda persona");
        tipo_sangre2 = entrada.nextLine();
        
        System.out.println("Ingrese el nombre de la tercera persona");
        nombre3 = entrada.nextLine();
        System.out.println("Ingrese el apellido de la tercera persona");
        apellido3 = entrada.nextLine();
        System.out.println("Ingrese la edad de la tercera persona");
        edad3 = entrada.nextByte();
        entrada.nextLine();
        System.out.println("Ingre el tipo de sangre de la tercera persona");
        tipo_sangre3 = entrada.nextLine();
       
        System.out.println("La persona con nombre: "+ nombre1 +" Y apellido: "+ apellido1 + " tiene "+ edad1 +" edad y su tipo de sangre es: "+ tipo_sangre1);
        System.out.println("La persona con nombre: "+ nombre2 +" Y apellido: "+ apellido2 + " tiene "+ edad2 +" edad y su tipo de sangre es: "+ tipo_sangre2);
        System.out.println("La persona con nombre: "+ nombre3 +" Y apellido: "+ apellido3 + " tiene "+ edad3 +" edad y su tipo de sangre es: "+ tipo_sangre3);
        
    }
}
