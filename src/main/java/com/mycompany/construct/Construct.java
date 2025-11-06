/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.construct;
import java.util.Scanner;
/**
 *
 * @author Usuario
 */
public class Construct {
   
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
                   
        System.out.println("ingrese nombre: ");
        String nombre = sc.nextLine();
        
        System.out.println("ingrese edad: ");
        int edad = sc.nextInt();
        
         Cons c= new Cons(nombre,edad) ;
        
        System.out.println("datos nombre: " + c.getNombre());
        System.out.println("datos edad: " + c.getEdad());
        
        
    }
}
