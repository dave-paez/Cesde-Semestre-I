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
public class Activdad5 {
    
    public static void main(String[] args) {
    
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Numero de horas trabajadas en el mes");
        double horas_trabajadas = entrada.nextDouble();
        
        System.out.println("Ingre el salario basico por hora");
        double salario_hora = entrada.nextDouble();
        
        System.out.println("Ingre la cantidad de anios a laborar");
        int años_laborados = entrada.nextInt();
        
        System.out.println("Ingrese el valor de las deducciones mensuales");
        double deducciones = entrada.nextDouble();
        
        //salario bruto
        double salario_bruto = horas_trabajadas * salario_hora;
        
        //Bonificacion
        double bonificacion = años_laborados * 30000;
        
        //salario neto
        double salario_neto = salario_bruto + bonificacion - deducciones;
        
        System.out.println("\nResultado");
        System.out.println("Salario bruto " + salario_bruto);
        System.out.println("Bonificacion " + bonificacion);
        System.out.println("Deducciones " + deducciones);
        System.out.println("Salario neto " + salario_neto);
                 
    }
    
}
