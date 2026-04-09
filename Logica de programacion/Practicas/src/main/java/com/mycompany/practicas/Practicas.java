/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.practicas;

import java.util.Scanner;

public class Practicas {

    public static void main(String[] args) {
        
        int x;
        int y;
        int resultado;
        Scanner sc = new Scanner(System.in);

            System.out.println("Ingrese el valor entero de X:");
            x = sc.nextInt();

            System.out.println("Ingrese el valor entero de Y:");
            y = sc.nextInt();

            boolean esXPar = (x % 2 == 0);
            boolean esYPar = (y % 2 == 0);

            if (esXPar && esYPar) {
                resultado = x + y;
            } else if (!esXPar && !esYPar) {
                resultado = x - y;
            } else {
                resultado = x * y;
            }

            System.out.println("Resultado: " + resultado);

        
    }
}
