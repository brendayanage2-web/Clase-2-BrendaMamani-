/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CondicionesyBucles;

/**
 *
 * @author Estudiante
 */
import java.util.Scanner;
public class Ej2 {
    public static void main(String[] args) {
        
        Scanner sc =  new Scanner (System.in);
        
        System.out.println("Ingrese un numero: ");
        double num = sc.nextDouble();

        if (num > 0) {
            System.out.println("Numero positivo");
        } else {
            if (num < 0) {
                System.out.println("Numero negativo");
            } else {
                System.out.println("Numero neutro");
            }
        }
    }
    
}
