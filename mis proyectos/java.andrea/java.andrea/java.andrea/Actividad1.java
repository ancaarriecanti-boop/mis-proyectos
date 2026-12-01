/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actividad.pkg1;
import java.util.Scanner;
public class Actividad1 {

    
    public static void main(String[] args) {
        
    
             Scanner entrada = new Scanner(System.in);

        String nombre = "";
        String grado = "";
        float nota1 = 0;
        float nota2 = 0;
        float nota3 = 0;
        float promedio = 0;

        System.out.println("¿Cuál es su nombre?");
        nombre = entrada.nextLine();

        System.out.println("¿Cuál es su grado?");
        grado = entrada.nextLine();

        System.out.println("Ingrese la primera nota");
        nota1 = entrada.nextFloat();

        System.out.println("Ingrese la segunda nota");
        nota2 = entrada.nextFloat();

        System.out.println("Ingrese la tercera nota");
        nota3 = entrada.nextFloat();

        promedio = (nota1 + nota2 + nota3) / 3;

        if (promedio < 3) {
            System.out.println("Hola " + nombre + " del grado " + grado);
            System.out.println("Su promedio es: " + promedio);
            System.out.println("Resultado: Deficiente");
        } else {
            System.out.println("Hola " + nombre + " del grado " + grado);
            System.out.println("Su promedio es: " + promedio);
            System.out.println("Resultado: Aprobado");
        }
    }
}