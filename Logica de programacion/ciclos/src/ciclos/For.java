/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ciclos;

public class For {

    
    public static void main(String[] args) {
        
        /*
        los ciclos o bucles son estructuras de control que permiten
        repetir una secuencia de instrucciones de manera controlada.
        Estas estructuras son fundamentales en cualquier lenguaje de 
        programaciones y se utilizan para realizar tareas que requieren
        iteracion, como arreglos, realizar calculos entre otros.
        Los ciclos mas comunes son While, For y Do While
        
        crear una cuenta que permita generar una cuenta progresiva
        de 1 a 10
        */
        /*
        System.out.println("Cuenta generada por un ciclo");
        for(int i=1; i<=10; i++){
            
            System.out.println("Este es el numero: "+ i);
        }
        System.out.println("Cuenta generada manual");
        System.out.println("1");
        System.out.println("2");
        System.out.println("3");
        System.out.println("4");
        System.out.println("5");
        System.out.println("6");
        System.out.println("7");
        System.out.println("8");
        System.out.println("9");
        System.out.println("10");
        
        for(int i=10; i>=1; i--){
            System.out.println("Esta es la cuenta regresiva: "+ i);
        }   
        */
        
        /*cronometro para visualisar los segundos de un minuto, en el siguiente formato
        00m;00s
        */
        for (int h = 0; h < 24; h++){
        for (int m = 0; m <60; m++){
            for (int s = 0; s <60; s++){
                if (h <10){
                    if (m <10) {
                        if (s <10) {
                        System.out.println(":0"+ h +"h:0"+ m +"m:0" + s +"s");
                        }else{
                        System.out.println(":0"+ h +"h:0"+ m + "m:"+ s +"s");
                }
             }
            }else{  
                    if (s <10) {
                    System.out.println(":"+ h +"h:"+ m +"m:0"+ s +"s");
                    }else{
                    System.out.println(":"+ h +"h:"+ m +"m:"+ s +"s");
                    }  
                }
            }
        }
        
     }
    
      }   
   }
