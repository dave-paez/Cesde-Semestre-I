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
public class Actividad4 {
    
    public static void main(String[] args) {
    
        double altura;
        double base;
        double radio;
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Ingrese la altura del triangulo");
        altura = entrada.nextDouble();
        System.out.println("Ingrese la base del triangulo");
        base = entrada.nextDouble();
        
        //area del triangulo
        int area_triangulo = (int) (altura * base) / 2;
        System.out.println("El area del triangulo es " + area_triangulo);
        entrada.nextLine();
        
        System.out.println("Ingrese el radio del circulo");
        radio = entrada.nextDouble();
        System.out.println("El area del circulo es " + radio * Math.PI);

    
    
    }
    
}
