/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proceso;


public class Proceso {

    
    public static void main(String[] args) {
        int operacion = 1;
        int numero_uno = 8;
        int numero_dos = 4;
        int resultado = 0;
        
        if(operacion == 1){
        resultado = numero_uno + numero_dos;
        System.out.println("el resultado de la suma es:" + resultado);
       
    }
        else if(operacion ==2){
        resultado = numero_dos - numero_uno;
        System.out.println("el resultado de la resta es:" + resultado);
        
    }
         else if(operacion == 3){
          resultado = numero_uno * numero_dos;
          System.out.println("el resultado de la multiplicacion es:" + resultado);
    }

        else if(operacion == 4){
        resultado = numero_uno / numero_dos;
        System.out.println("el resultado de la division es:" + resultado);
         }    
    
    
    
    }
    
}
