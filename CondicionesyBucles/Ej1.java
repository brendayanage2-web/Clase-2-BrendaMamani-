/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package CondicionesyBucles;
import java.util.Scanner;
/**
 *
 * @author Estudiante
 */
public class Ej1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner sc = new Scanner (System.in);
        
        System.out.println("Ingresa tu edad: ");
        int edad= sc.nextInt();
        
        if(edad > 18){
            System.out.println("Acceso Permitido");
        }else{
            System.out.println("Acceso Denegado");

        }
    }
    
}
