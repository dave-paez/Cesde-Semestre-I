/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyecto_momento3;

import java.util.Scanner;

public class Proyecto_momento3 {

    static Scanner sc = new Scanner(System.in);

    // Usuarios
    static int[] id = new int[5];
    static String[] nom = new String[5];
    static String[] ape = new String[5];
    static String[] num = new String[5];
    static String[] Contr = new String[5];
    static int contUser = 0;

    // Productos
    static int[] ID_Prod = new int[5];
    static String[] Nom_Prod = new String[5];
    static double[] Pecio_Prod = new double[5];
    static int[] Stock_Prod = new int[5];
    static int cont_Prod = 0;

    // Facturas
    static int[] ID_Fact = new int[5];
    static String[] Cli_Fact = new String[5];
    static int[] ID_Fact_Prod = new int[5];
    static int[] Cant_Fact = new int[5];
    static int cont_Fact = 0;

    public static void main(String[] args) {
        int opcion = 0;
        do {
            System.out.println("""
                               \n--- SISTEMA DE VENTAS ---
                               1. Iniciar Sesion
                               2. Registrarse
                               3. Salir
                               """);
            opcion = sc.nextInt();
            sc.nextLine();

            if(opcion == 1) {
                login();
            } else if(opcion == 2) {
                registUser();
            } else if(opcion != 3) {
                System.out.println("Opcion invalida");
            }
        } while(opcion != 3);
    }

    public static void registUser() {
        if(contUser >= 5) {
            System.out.println("Base de datos de usuarios llena");
        } else {
            System.out.print("Nombre: ");
            nom[contUser] = sc.nextLine();
            System.out.print("Apellido: ");
            ape[contUser] = sc.nextLine();
            System.out.print("Numero: ");
            num[contUser] = sc.nextLine();
            System.out.print("Contrasenia: ");
            Contr[contUser] = sc.nextLine();
            id[contUser] = contUser + 1;
            contUser++;
            System.out.println("Usuario registrado correctamente");
        }
    }

    public static void login() {
        System.out.print("Usuario: ");
        String user = sc.nextLine();
        System.out.print("Contrasenia: ");
        String pass = sc.nextLine();

        if(user.equals("admin") && pass.equals("1234")) {
            menuAdmin();
        } else {
            boolean encontrado = false;
            for(int i=0; i<contUser; i++) {
                if(nom[i] != null && nom[i].equals(user) && Contr[i].equals(pass)) {
                    menuUser(i);
                    encontrado = true;
                }
            }
            if(!encontrado) {
                System.out.println("Usuario o contrasenia incorrectos");
            }
        }
    }

    public static void menuAdmin() {
        int op = 0;
        do {
            System.out.println("""
                               \n--- MENU ADMIN ---
                               1. Gestionar Productos
                               2. Ver Ventas
                               3. Cerrar Sesion
                               Opcion: 
                               """);
            op = sc.nextInt();
            sc.nextLine();

            if(op == 1) {
                CrudProd();
            } else if(op == 2) {
                verVentas();
            } else if(op != 3) {
                System.out.println("Opcion invalida");
            }
        } while(op != 3);
    }

    public static void CrudProd() {
        System.out.println("1. Crear Producto");
        System.out.println("2. Ver Productos");
        int op = sc.nextInt();
        sc.nextLine();

        if(op == 1) {
            if(cont_Prod >= 5) {
                System.out.println("Inventario lleno");
            } else {
                ID_Prod[cont_Prod] = cont_Prod + 1;
                System.out.print("Nombre Producto: ");
                Nom_Prod[cont_Prod] = sc.nextLine();
                System.out.print("Precio: ");
                Pecio_Prod[cont_Prod] = sc.nextDouble();
                System.out.print("Stock: ");
                Stock_Prod[cont_Prod] = sc.nextInt();
                sc.nextLine();
                cont_Prod++;
                System.out.println("Producto creado");
            }
        } else if(op == 2) {
            for(int i=0; i<cont_Prod; i++) {
                if(Nom_Prod[i] != null) {
                    System.out.println(ID_Prod[i] + " | " + Nom_Prod[i] + " | $" + Pecio_Prod[i] + " | Stock: " + Stock_Prod[i]);
                }
            }
        }
    }

    public static void verVentas() {
        for(int i=0; i<cont_Fact; i++) {
            System.out.println("Factura #" + ID_Fact[i] + " | Cliente: " + Cli_Fact[i] + " | Producto ID: " + ID_Fact_Prod[i] + " | Cantidad: " + Cant_Fact[i]);
        }
    }

    public static void menuUser(int index) {
        int op = 0;
        do {
            System.out.println("\n--- BIENVENIDO " + nom[index] + " ---");
            System.out.println("""
                               1. Ver Productos
                               2. Comprar Producto
                               3. Cerrar Sesion
                               Opcion:
                               """);
            op = sc.nextInt();
            sc.nextLine();

            if(op == 1) {
                for(int i=0; i<cont_Prod; i++) {
                    if(Nom_Prod[i] != null) {
                        System.out.println(ID_Prod[i] + " | " + Nom_Prod[i] + " | $" + Pecio_Prod[i] + " | Stock: " + Stock_Prod[i]);
                    }
                }
            } else if(op == 2) {
                comprarProd(index);
            } else if(op != 3) {
                System.out.println("Opcion invalida");
            }
        } while(op != 3);
    }

    public static void comprarProd(int indexUser) {
        System.out.print("Ingrese ID del producto: ");
        int idProd = sc.nextInt();
        System.out.print("Cantidad: ");
        int cant = sc.nextInt();
        sc.nextLine();

        int idxProd = -1;
        for(int i=0; i<cont_Prod; i++) {
            if(ID_Prod[i] == idProd) {
                idxProd = i;
            }
        }

        if(idxProd == -1) {
            System.out.println("Producto no encontrado");
        } else if(Stock_Prod[idxProd] < cant) {
            System.out.println("Stock insuficiente");
        } else if(cont_Fact >= 5) {
            System.out.println("No se pueden generar mas facturas");
        } else {
            Stock_Prod[idxProd] -= cant;
            ID_Fact[cont_Fact] = 1000 + cont_Fact;
            Cli_Fact[cont_Fact] = nom[indexUser];
            ID_Fact_Prod[cont_Fact] = idProd;
            Cant_Fact[cont_Fact] = cant;
            cont_Fact++;
            System.out.println("Compra exitosa");
        }
    }
}
