m/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.ud5ejerciciostablas;

import java.util.Scanner;
import java.util.Arrays;

/**
 *
 * @author usuario
 */
public class UD5EjerciciosTablas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int estadoActual = 0;
        int puestoModificar = 0;
        int estadoNuevo = 0;
        int tablaOrdenadores[];
        tablaOrdenadores = new int[15];
        Arrays.fill(tablaOrdenadores, -1);

        while (puestoModificar !=15) {
            System.out.println("Introduce el numero de puesto:");
            puestoModificar = sc.nextInt();
                if(puestoModificar == 15){
                    break;
                }else if(puestoModificar < 0 || puestoModificar >= tablaOrdenadores.length){
                    System.out.println("Puesto no valido");
                    
                }else{
                    estadoActual = -1;

            while (estadoActual != 1 && estadoActual != 0) {
                System.out.println("Introduce el estado que deseas ponerle a ese ordenador: ");
                estadoActual = sc.nextInt();

            }
            if (puestoModificar >= 0 && puestoModificar < tablaOrdenadores.length) {
            // tratamos de tomar el indice que a indicado el usuario en el puestoModificar
            // para luego igualarlo al valor actual que es lo que hemos introducido anteriormente
            tablaOrdenadores[puestoModificar] = estadoActual;
            estadoNuevo += puestoModificar;
        }
                }
               
        }
        

        for (int i = 0; i < tablaOrdenadores[puestoModificar]; i++) {
            System.out.println(Arrays.toString(tablaOrdenadores));
        }
    }
}
