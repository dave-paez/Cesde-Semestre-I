/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arreglos;

import java.util.Scanner;

public class Arreglos {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        /*
        Se requiere desarrollar un programa que permita calcular
        el promedio de notas obtenidas por los estudiantes del curso
        de logica de programación en momento 2, el curso cuenta con un total de
        5 estudiantes.
        */
        
        // variables arreglos
        
        double[] notas = new double[5];
        String[] nombres = new String[5];
        double suma =0, promedio;
        
        //ingresar datos
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Favor usuario ingresar el nombre del estudiante "+(i+1));
            nombres[i] = sc.nextLine();
            
            System.out.println("Señor usuario favor ingresar la nota del estudiante "+ nombres[i]);
            notas[i] = sc.nextDouble();
            suma += notas[i];
            sc.nextLine();
        }
        for (int i = 0; i < notas.length; i++) {
            System.out.println("La nota obtenida por el estudiante "+ nombres[i] +" es: "+ notas[i]);
        }
        
        promedio = suma / notas.length;
        System.out.println("El promedio general de las notas del curso de logica de programacion"
                + " es: "+ promedio);
        
        /*System.out.println("Señor usuario favor ingresar el nombre del primer estudiante");
        nombres[0] = sc.nextLine();
        System.out.println("Señor usuario favor ingresar el nombre del segundo estudiante");
        nombres[1] = sc.nextLine();
        System.out.println("Señor usuario favor ingresar el nombre del tercer estudiante");
        nombres[2] = sc.nextLine();
        System.out.println("Señor usuario favor ingresar el nombre del cuarto estudiante");
        nombres[3] = sc.nextLine();
        System.out.println("Señor usuario favor ingresar el nombre del quinto estudiante");
        nombres[4] = sc.nextLine();
        
        System.out.println("La nota obtenida por el estudiantes "+ nombres[0] +" es: "+ notas[0]);
        System.out.println("La nota obtenida por el estudiantes "+ nombres[1] +" es: "+ notas[1]);
        System.out.println("La nota obtenida por el estudiantes "+ nombres[2] +" es: "+ notas[2]);
        System.out.println("La nota obtenida por el estudiantes "+ nombres[3] +" es: "+ notas[3]);
        System.out.println("La nota obtenida por el estudiantes "+ nombres[4] +" es: "+ notas[4]);
        
        suma = notas[0]+notas[1]+notas[2]+notas[3]+notas[4];
        promedio = suma/ notas.length;
        System.out.println("El promedio general de las notas del curso de logica de programacion"
                + " es: "+ promedio);
        */
        
        /*
        como traer un dato en particular, es decir, consultar la nota del estudiante especifico
        como actualizar la nota de un estudiante en particular
        como eliminar un dato en particular del arreglo
        */
    }
}
