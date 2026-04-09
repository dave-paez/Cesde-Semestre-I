/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.examen_2_ciclos;

import java.util.Scanner;


public class Examen_2_ciclos {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        String[] pacientes = new String[5];
        int pacientesRegistrados = 0;
        int citasRegistradas = 0;
        boolean ejecutar = true;
        byte opcion;

        do {
            System.out.println("""
            SISTEMA DE GESTION DE CLINICA
            1) Registrar un paciente
            2) Registrar una cita medica
            3) Mostrar total de citas realizadas
            4) Salir
            Elija una opcion:
            """);
            opcion = sc.nextByte();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    if (pacientesRegistrados >= 5) {
                        System.out.println("\nYa se alcanzo el limite de 5 pacientes.\n");
                    } else {
                        System.out.println("Ingrese el nombre del paciente:");
                        String nombre = sc.nextLine().trim();
                        if (nombre.isEmpty()) {
                            System.out.println("El nombre no puede estar vacio.\n");
                        } else {
                            pacientes[pacientesRegistrados] = nombre;
                            pacientesRegistrados++;
                            System.out.println("Paciente registrado exitosamente: " + nombre + "\n");
                        }
                    }
                break;

                case 2:
                    if (pacientesRegistrados == 0) {
                        System.out.println("\nNo hay pacientes registrados. Registre al menos uno primero.\n");
                        break;
                    }
                    if (citasRegistradas >= 5) {
                        System.out.println("\nYa se alcanzo el limite de 5 citas por dia.\n");
                        break;
                    }

                    System.out.println("Pacientes registrados:");
                    for (int i = 0; i < pacientesRegistrados; i++) {
                        System.out.println((i + 1) + ". " + pacientes[i]);
                    }

                    System.out.println("Seleccione el numero del paciente que tendra la cita:");
                    int pacienteSeleccionado = sc.nextInt();
                    if (pacienteSeleccionado < 1 || pacienteSeleccionado > pacientesRegistrados) {
                        System.out.println("Paciente no valido.\n");
                        break;
                    }

                    System.out.println("""
                    Seleccione el tipo de cita:
                    1) Consulta general ($50)
                    2) Odontologia ($80)
                    3) Pediatria ($70)
                    """);
                    int tipoCita = sc.nextInt();

                    double costo = 0;
                    String tipo = "";

                    switch (tipoCita) {
                        case 1 -> { costo = 50; tipo = "Consulta general"; }
                        case 2 -> { costo = 80; tipo = "Odontologia"; }
                        case 3 -> { costo = 70; tipo = "Pediatria"; }
                        default -> {
                            System.out.println("Opcion de cita no valida.\n");
                            continue;
                        }
                    }

                    citasRegistradas++;
                    System.out.println("\nCita registrada con exito.");
                    System.out.println("Paciente: " + pacientes[pacienteSeleccionado - 1]);
                    System.out.println("Tipo de cita: " + tipo);
                    System.out.println("Costo: $" + costo + "\n");
                break;

                case 3:
                    System.out.println("\nTotal de citas registradas: " + citasRegistradas + "\n");
                    break;
                case 4:
                    System.out.println("\nGracias por usar el sistema de la clínica. ¡Hasta pronto!\n");
                    ejecutar = false;
                break;

                default:
                    System.out.println("\nOpción no válida. Intente nuevamente.\n");
            }

        } while (ejecutar);

        sc.close();
        
        
        
        
        
    }
}