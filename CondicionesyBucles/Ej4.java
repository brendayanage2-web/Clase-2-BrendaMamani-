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
public class Ej4 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese el primer numero: ");
        double a = sc.nextDouble();
        System.out.print("Ingrese el segundo numero: ");
        double b = sc.nextDouble();
        System.out.print("Ingrese el tercer numero: ");
        double c = sc.nextDouble();

        if (a == b || a == c || b == c) {
            System.out.println("Los numeros no son distintos.");
        } else {
            double mayor = a;
            String quien = "primer numero";

            if (b > mayor) {
                mayor = b;
                quien = "segundo numero";
            }
            if (c > mayor) {
                mayor = c;
                quien = "tercer numero";
            }

            System.out.println("El " + quien + " es el mayor: " + mayor);
        }
    }
}
