/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package log_jueves.pasosenjave2;

import java.util.Scanner;

/**
 *
 * @author davee
 */
public class Actividad3 {
    
    public static void main(String[] args) {
    
        String nombre1, nombre2, nombre3;
        byte edad1, edad2, edad3;
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Ingrese el primer nombre");
        nombre1 = entrada.nextLine();
        System.out.println("Ingrese la edad de " + nombre1);
        edad1 = entrada.nextByte();
        entrada.nextLine();
        
        System.out.println("Ingrese el segundo nombre");
        nombre2 = entrada.nextLine();
        System.out.println("Ingrese la edad de " + nombre2);
        edad2 = entrada.nextByte();
        entrada.nextLine();
        
        System.out.println("Ingrese el tercer nombre");
        nombre3 = entrada.nextLine();
        System.out.println("Ingrese la edad de " + nombre3);
        edad3 = entrada.nextByte();
        
        //promedio de edades
        int suma = edad1 + edad2 + edad3;
        int promedio = suma / 3;
        
        System.out.println("El promedio de edades es " + promedio);
        
    }
    
}
