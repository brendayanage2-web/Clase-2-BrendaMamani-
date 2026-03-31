/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CondicionesyBucles;
import java.util.Scanner;
/**
 *
 * @author Estudiante
 */
public class Ej5 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Menu de opciones:");
        System.out.println("1. Ver perfil");
        System.out.println("2. Editar datos");
        System.out.println("3. Cerrar sesion");
        System.out.print("Ingrese una opcion (1-3): ");

        int opcion = 0;
        if (sc.hasNextInt()) {
            opcion = sc.nextInt();
        } else {
            System.out.println("Entrada no valida. Debe ingresar un numero.");
            sc.close();
            return;
        }

        switch (opcion) {
            case 1:
                System.out.println("Seleccionaste: la Opción 1: Ver perfil");
                break;
            case 2:
                System.out.println("Seleccionaste: la Opción 2: Editar datos");
                break;
            case 3:
                System.out.println("Seleccionaste: la Opción 3: Cerrar sesion");
                break;
            default:
                System.out.println("Opcion invalida. Por favor ingrese 1, 2 o 3.");
        }
    }
}
