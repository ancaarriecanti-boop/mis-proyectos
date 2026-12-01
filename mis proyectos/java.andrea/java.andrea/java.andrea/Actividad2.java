/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actividad.pkg2;

import java.util.Scanner;
public class Actividad2 {

    
    public static void main(String[] args) {
        int numero1 = 2;
        int numero2 = 4;
        int resultado = 0;
        
        
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("seleccione una opcion:");
        System.out.println("1 - suma");
        System.out.println("2 - resta");
        System.out.println("3 - multiplicacion");
        System.out.println("4 - dividir");
        
        //
        int Parametro = entrada.nextInt();
        

     switch(Parametro) {

    case 1 : resultado = numero1 + numero2;
           System.out.println("el rultado de la suma es:" + resultado);
           
           
           break;
           
           
           
           
            case 2 : resultado = numero1 - numero2;
           System.out.println("el rultado de la resta es:" + resultado);
           
           
           break;
           
            case 3 : resultado = numero1 * numero2;
           System.out.println("el rultado de la multiplicacion es:" + resultado);
           
           
           break;
           
           
           
            case 4 : resultado = numero1 / numero2;
           System.out.println("el rultado de la divicion es:" + resultado);
           
           
           break;
           
           
            default: 
                System.out.println("la opcion digitada no es correcta");
                
            break;    

           

    
           

           





}

    }
    
}
