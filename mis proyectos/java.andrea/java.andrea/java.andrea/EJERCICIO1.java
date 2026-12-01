/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio1;
import java.util.Scanner;

public class EJERCICIO1 {

  
    public static void main(String[] args) {
      
    Scanner entrada = new Scanner(System.in);
    String nombre = "";
    int clave = 0;
    int antiguedad = 0;

    System.out.println("************************************************");
    System.out.println("*Bienvenido al sistema vacacional de ejercicio Company*");
    System.out.println("************************************************");
    System.out.println("");
    System.out.println("");

    System.out.println("digite el nombre del empleado");
    nombre = entrada.nextLine();

    System.out.println("digite la antigüedad de empleado");
    antiguedad = entrada.nextInt();

    System.out.println("digite la clave del empleado");
    clave = entrada.nextInt();

    if (clave == 1) {

        if (antiguedad == 1) {
            System.out.println("El trabajador " + nombre +
                    " tiene derecho a 6 dias de vacaciones");
        } else if (antiguedad >= 2 && antiguedad <= 6) {
            System.out.println("El trabajador " + nombre +
                    " tiene derecho a 14 dias de vacaciones");
        } else if (antiguedad >= 7) {
            System.out.println("El trabajador " + nombre +
                    " tiene derecho a 20 dias de vacaciones");
        } else {
            System.out.println("El trabajador aun no tiene derecho a vacaciones");
        }
    }
     else if (clave == 2) {

    if (antiguedad == 1) {
        System.out.println("El trabajador " + nombre +  " tiene derecho a 7 dias de vacaciones");
    } else if (antiguedad >= 2 && antiguedad <= 6) {
        System.out.println("El trabajador " + nombre + " tiene derecho a 15 dias de vacaciones");
    } else if (antiguedad >= 7) {
        System.out.println("El trabajador " + nombre + " tiene derecho a 22 dias de vacaciones");
    } else {
        System.out.println("El trabajador aun no tiene derecho a vacaciones");
    }
        
        
        
        }
    
    
    }
    
  
    
    
    
    
    
    
    }
   
    
    
}
        
        
       
    
    

