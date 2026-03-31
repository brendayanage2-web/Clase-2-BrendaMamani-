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
public class Ej6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("--- Calculadora Basica ---");
        System.out.print("Ingresa el primer numero: ");
        double num1 = sc.nextDouble();
        System.out.print("Ingresa el segundo numero: ");
        double num2 = sc.nextDouble();

        System.out.print("Ingresa la operacion a realizar (+, -, *, /): ");
        char operacion = sc.next().charAt(0); 

        double resultado = 0;
        boolean operacionValida = true; 

        switch (operacion) {
            case '+':
                resultado = num1 + num2;
                System.out.println("El resultado de la suma es: " + resultado);
                break; 
            case '-':
                resultado = num1 - num2;
                System.out.println("El resultado de la resta es: " + resultado);
                break; 
            case '*':
                resultado = num1 * num2;
                System.out.println("El resultado de la multiplicacion es: " + resultado);
                break;
            case '/':
                if (num2 == 0) {
                    System.out.println("Error: No se puede dividir por cero.");
                    operacionValida = false;
                } else {
                    resultado = num1 / num2;
                    System.out.println("El resultado de la division es: " + resultado);
                }
                break; 
            default:
                System.out.println("Operación no valida. Por favor, ingresa +, -, * o /.");
                operacionValida = false; 
        }

    }

    
}
