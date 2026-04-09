/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package log_jueves.pasosenjave2;

import java.util.Scanner;

public class PasosEnJave2 {

    public static void main(String[] args) {
        /*
        System.out.println("Hola mundo, soy el desarrollador de backend Dave Angel Paez");
        System.out.println("Y los saludo y los saludo desde Java");
        
        // manejo de variables
        // crear variables que me permitan almacer la info personal de un estudiante
        
        String  nombre;
        byte edad;
        char sexo;
        final int documento;
        String direccion;
        long telefono;
        short anioDeNacimiento;
        
        // ingresar datos en las variables
        
        nombre = "Dave Paez";
        edad = 17;
        sexo = 'M';
        documento = 1141516363;
        telefono = 321595563;
        anioDeNacimiento = 2007;
        direccion = "cl 45 # 30";
        
        // mostrar los datos personales del estudiante
        
        System.out.println("El estudiante " 
                + nombre +" \n tiene " 
                + edad + " \n anios, es de sexo" 
                + sexo + " \n su documento de identidad es " 
                + documento + " \n nacio en el" 
                + anioDeNacimiento + " \n en la direccion "
                + direccion + " \n y lo puedes contactar al tel " 
                + telefono);
        */
    // se requiere crear un siste que permita capturar la info de 3 estudiantes
    // sus notas obtenidas, en logica de programacion y al final debera mostrar el
    // promedio general de cada uno de ellos

       // crear variables

      /* String nombre1, nombre2, nombre3;
       double nota1, nota2, nota3, suma, promedio;
       byte cantidad = 3;
       Scanner entrada = new Scanner(System.in);
       
       // solicitar los datos de los estudiantes
        System.out.println("Señor usiario favor ingresar " + "el nombre del primer estudiante");
        nombre1 = entrada.nextLine();
        System.out.println("Favor ingresar la nota del estudiante " + nombre1);
        nota1 = entrada.nextDouble();
        
        System.out.println("Señor usiario favor ingresar " + "el nombre del segundo estudiante");
                entrada.nextLine();
        nombre2 = entrada.nextLine();
        System.out.println("Favor ingresar la nota del estudiante " + nombre2);
        nota2 = entrada.nextDouble();
        
        System.out.println("Señor usiario favor ingresar " + "el nombre del tercer estudiante");
                entrada.nextLine();
        nombre3 = entrada.nextLine();
        System.out.println("Favor ingresar la nota del estudiante " + nombre3);
        nota3 = entrada.nextDouble();
        
        // calcular promedio
        
        suma = nota1 + nota2 + nota3;
        promedio = suma / cantidad;
        
        //mostrar notas y promedio
        System.out.println("\n  Nombre Estudiante     |     nota");
        System.out.println("                                    ");
        System.out.println(" " + nombre1 + "          |   "+nota1);
        System.out.println(" " + nombre2 + "          |   "+nota2);
        System.out.println(" " + nombre3 + "          |   "+nota3);
        System.out.println("                          |         ");
        System.out.println("promedio: "+ promedio);
        */
        
        // crear variables de la tienda de pepe
        
        String producto1, producto2, producto3, producto4, producto5;
        double precio1, precio2, precio3, precio4, precio5, suma, promedio;
        byte cantidad = 5;
        Scanner entrada = new Scanner(System.in);
        
        //solicitar datos de los productos
        System.out.println("Favor ingresar el producto");
        producto1 = entrada.nextLine();
        System.out.println("Favor ingresar el precio del " + producto1);
        precio1 = entrada.nextDouble();
        
        System.out.println("Favor ingresar el producto");
        entrada.nextLine();
        producto2 = entrada.nextLine();
        System.out.println("Favor ingresar el precio del " + producto2);
        precio2 = entrada.nextDouble();
        
        System.out.println("Favor ingresar el producto");
        entrada.nextLine();
        producto3 = entrada.nextLine();
        System.out.println("Favor ingresar el precio del " + producto3);
        precio3 = entrada.nextDouble();
        
        System.out.println("Favor ingresar el producto");
        entrada.nextLine();
        producto4 = entrada.nextLine();
        System.out.println("Favor ingresar el precio del " + producto4);
        precio4 = entrada.nextDouble();
        
        System.out.println("Favor ingresar el producto");
        entrada.nextLine();
        producto5 = entrada.nextLine();
        System.out.println("Favor ingresar el precio del " + producto5);
        precio5 = entrada.nextDouble();
        
        //calcular el promedio
        suma = precio1 + precio2 + precio3 + precio4 + precio5;
        promedio = suma / cantidad;
        
        //mostar el promedio
        System.out.println("\n nombre del producto            |        precio");
        System.out.println("                                                 ");
        System.out.println(" " + producto1 + "                |    " + precio1);
        System.out.println(" " + producto2 + "                |    " + precio2);
        System.out.println(" " + producto3 + "                |    " + precio3);
        System.out.println(" " + producto4 + "                |    " + precio4);
        System.out.println(" " + producto5 + "                |    " + precio5);
        System.out.println("                                  |              ");
        System.out.println("Promedio: " + promedio);
        
        
    }
}
