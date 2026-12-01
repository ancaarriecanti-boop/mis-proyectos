/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author user
 */
public class tienda {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Crear objetos
         actividad actividad1= new actividad("001", "Camiseta", 50000);
        actividad actividad2= new actividad("002", "Pantalón", 80000);
        
        actividad1.mostrarInformacion();
        System.out.println("precio con descuente: $ " + actividad1.aplicarDescuento(0));
        System.out.println("");
        
        actividad2.mostrarInformacion();
        System.out.println("precio con descuente: $ " + actividad2.aplicarDescuento(0));
        
    }
        
        
    }
    

