/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ciclos;

import java.util.Scanner;


public class Ciclo_Do_While {
    
   public static void main(String[] args) {
         /*
        Ciclos 
        
        for(i=0;1<10;i++){ => para
            ejecucion;
        }
        
        while(i<=10){ =>
            ejecucion;
        }
        
        do{
            ejecucion
        }while(i<=10);
        
        
        Bancolombia requiere de un programa que le permita a sus usuarios
        crear un usuario y contraseña, y luego le va a pedir que elija
        una opcion de las siguientes:
        1. ver saldo
        2. consignar saldo
        3. transferir saldo
        4. cambiar clave
        5. salir
        */
        
        // variables
        
        String nombre,usuario,passUser, password;
        int saldo = 0, cuentaDestino = 123456789, validarCuenta; 
        byte opcion;
        boolean funcion = true;
        Scanner sc = new Scanner(System.in);
        
        System.out.println("            Bienvenido a Bancolombia\n");
        System.out.println("Creacion de usuaro\n");
        System.out.println("Señor usuario favor ingresar su nombre");
        nombre = sc.nextLine();
        System.out.println("Señor "+ nombre +" favor ingresar la contraseña");
        password = sc.nextLine();

        do{
          
        System.out.println("Favor ingresar su usuario");
        usuario = sc.nextLine();
        System.out.println("Favor ingresar su contraseña");
        passUser = sc.nextLine();
          
        if(usuario.equals(nombre) && passUser.equals(password)){
        
        do{
            
             System.out.println("""
                                favor seleccionar una de las siguientes opciones
                           1. ver saldo
                           2. consignar saldo
                           3. transferir saldo
                           4. cambiar clave
                           5. salir
                           """);
        opcion = sc.nextByte();
            
        
        switch(opcion){
            case 1:
                System.out.println("Señor "+ nombre +" Su saldo es "+ saldo +"$\n");
            break;
            case 2:
                System.out.println("Favor ingresar el monto a consignar");
                int monto = sc.nextInt();
                saldo += monto; //variables acumuladoras
                System.out.println("Su nuevo saldo es: "+ saldo +"$\n");
            break;
            case 3:
                System.out.println("Favor ingresar la cuenta de destino");
                validarCuenta = sc.nextInt();
                if(cuentaDestino == validarCuenta){
                    System.out.println("Favor ingresar el monto a transferir");
                    monto = sc.nextInt();
                    if(saldo >= monto){
                    saldo -= monto;
                    System.out.println("Transferencia realizada con exito");
                    System.out.println("Cuenta de destino "+ cuentaDestino);
                    System.out.println("Monto: "+ monto);
                    System.out.println("Saldo restante: "+ saldo +"$");
                    }else{
                        System.out.println("No cuentas con el suficiente saldo para esta"
                                + "transferencia");
                    }
                }else{
                    System.out.println("Cuenta de destino no es valida\n");
                }
            break;
            case 4:
                sc.nextLine();
                System.out.println("Favor ingresar la contraseña actual");
                passUser = sc.nextLine();
                if (passUser.equals(password)) {
                    System.out.println("Favor ingresar la nueva contraseña");
                    password = sc.nextLine();
                }else{
                    System.out.println("La contraseña ingresa no coincide");
                }
            break;
            case 5:
                System.out.println("Gracias por utilizar los cajeros Bancolombia");
                funcion = false;
            break;
            default:
                System.out.println("Señor "+ nombre +" la opcion ingresada no es correcta");
            
        }
        
      }while(opcion !=5);
      }else{
            System.out.println("Usuario o contraseña invalida, favor inter de nuevo");
        }

        }while(funcion);
        
        
        
        
    }
    
    
}
