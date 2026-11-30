
package com.mycompany.ud5ejerciciostablas;
import java.util.Scanner;
import java.util.Arrays;
/**
 *
 * @author usuario
 */
public class UD5EjerciciosTablas {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int estadoActual;
        int tablaOrdenadores [];
        tablaOrdenadores =  new int [15];
        Arrays.fill(tablaOrdenadores, -1);
        int puestoModificar;
        while( puestoModificar < 0 || puestoModificar >= 15){
        System.out.println("Introduce el numero de puesto:");
        puestoModificar = sc.nextInt();
        while (estadoActual !=0 && estadoActual != 1){
            System.out.println("Introduce el estado que deseas ponerle a ese ordenador: ");
        }
        
    }
        
    }
}
