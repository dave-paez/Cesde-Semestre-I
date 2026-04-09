package log_jueves.pasosenjave2;

import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author davee
 */
public class Activdad2 {
        
        public static void main(String[] args) {
        
        int taxis = 1, buses = 2, particulares = 3, motos = 4;
        double precio_taxis = 3000, precio_buses = 10000, precio_particulares = 5000, precio_motos = 2000;
        double total_taxis, total_buses, total_particulares, total_motos;
        Scanner entrada = new Scanner(System.in);
        
            System.out.println("Registro \n");
            System.out.println("Ingrese la cantidad de taxis");
            taxis = entrada.nextInt();
            total_taxis = taxis * precio_taxis;
            System.out.println("El valor recolectado es " + total_taxis);
            entrada.nextLine();
            
            System.out.println("Ingrese la cantidad de buses");
            buses = entrada.nextInt();
            total_buses = buses * precio_buses;
            System.out.println("El valor recolectado es " + total_buses);
            entrada.nextLine();
            
            System.out.println("Ingrese la cantidad de particulares");
            particulares = entrada.nextInt();
            total_particulares = particulares * precio_particulares;
            System.out.println("El valor recolectado es " + total_particulares);
            entrada.nextLine();
            
            System.out.println("Ingrese la cantidad de motos");
            motos = entrada.nextInt();
            total_motos = motos * precio_motos;
            System.out.println("El valor recolectado es " + total_motos);
            entrada.nextLine();
            
            int total_general = (int) (total_taxis + total_buses + total_particulares + total_motos);
            
            System.out.println("Total realizado " + total_general);
            
        
    }
    
}
