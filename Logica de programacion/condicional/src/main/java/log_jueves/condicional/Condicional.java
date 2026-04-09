/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package log_jueves.condicional;

import java.util.Scanner;

public class Condicional {

    public static void main(String[] args) {
        
        //condicionales
        
        /*
        estructura de los ocndicionales if
        if(condicion){
            ejecucion1;
        }
        else{
            ejecucion2;
        }
        
        *regla de los condicionales
            - a N cantidad de condiciones 
            vamos a utilizar N-1 condicionales IF´S
        */
        
        /*
        La discoteca nebula requiere un sistema que le permita administrar el
        acceso de sus clientes, teniendo en cuenta las siguientes restricciones:
        1)determinar si una persona es mayor de edad, de lo contrario de denegara
        el acceso
        2)las mujeres no pagaran cober, los hombres deberan pagar el cober que
        cuesta 20000
        3)segun la hubicacion dentro de la disco se cobrara distintos precios
        genera tarifa plena, vip 20% de incremento en la venta total y
        platinum 40% de incremento en la venta total, los costos del licor es, 
        garrafa de aguardiente 200000, garrafa de ron viejo de caldas 250000 y
        garrafa de chivas 300000
        
        determinar si uma persona es mayor de edad, en caso de que sea
        mayor de edad, el podra entrar a la discoteca, de lo contrario se
        le denegara el acceso
        */
        
        byte edad = 0;
        char sexo = ' ';
        int cover = 0;
        byte opcion = 0;
        double porcentaje = 0;
        int precio = 0;
        String licor = "";
        String localidad = "";
        double total = 0;
        String nombre = "";
        Scanner registro = new Scanner(System.in);
        
        //ingresar datos de entrada
        
        System.out.println("Señor usuario favor ingresar su nombre");
        nombre = registro.nextLine();
        System.out.println("Senor " + nombre + " favor ingresar su edad");
        edad = registro.nextByte();
        
        //procesar los datos
        
        if(edad >= 18){
            cover = 20000;
            System.out.println("Señor " + nombre + " Bienvenido a la discoteca");
            System.out.println("Señor " + nombre + " Favor indicar su sexo M) para masculino o F) para femenino");
            sexo = registro.next().charAt(0);
            System.out.println(sexo);
            if(sexo == 'M' || sexo == 'm'){
                System.out.println("Señor " + nombre + " El cover es de " + cover);
            }else if(sexo == 'F' || sexo == 'f'){
                cover = 0;
                System.out.println("Señorita " + nombre + " El acceso del dia de hoy es gratuito");
            }else{
                System.out.println("Senor la opcion ingresada es incorrecta");
            }
            System.out.println("señor@ " + nombre);
            System.out.println("""
                               favor seleccionar una de las siguientes opcines
                               1)General
                               2)VIP
                               3)Platinum
                               """);
            opcion = registro.nextByte();
            if(opcion == 1){
                localidad = "Genral";
                porcentaje = 0;
            }else if(opcion == 2){
                localidad = "VIP";
                porcentaje = 0.20;
            }else if(opcion == 3){
                localidad = "Platinum";
                porcentaje = 0.40;
            }else{
                System.out.println("Señor usario la localidad elejiga no es correcta");
            }
            
            System.out.println("Señior@ " + nombre);
            System.out.println("""
                               favor seleccionar el licor a consumir
                               1)Garrafa de aguardiente 200000$
                               2)Garrfa de ron viejo de caldas 250000$
                               3)Garrafa de chivas 300000$
                               """);
            opcion = registro.nextByte();
            if(opcion == 1){
                precio = 200000;
                licor = "Garrafa de aguardiente";
            }else if( opcion == 2){
                precio = 250000;
                licor = "Garrfa de ron viejo de caldas";
            }else if(opcion == 3){
                precio = 300000;
                licor = "Garrafa de chivas";
            }else{
                System.out.println("Señor usuario la opcion elejida no es correcta");
            }
            total = cover + (precio * porcentaje) + precio;
            System.out.println("\t factura");
            System.out.println("________________________");
            System.out.println("Nombre          " + nombre);
            System.out.println("Cover           " + cover);
            System.out.println("Consumo licor   " + licor);
            System.out.println("Localidad       " + localidad);
            System.out.println("------------------------");
            System.out.println("Valor    " +  total);
            
            
        }else{
            System.out.println("Señor " + nombre + " Usted no puede ingresar a la discoteca");
        }
                
        
        
        
        
        
    }
}
