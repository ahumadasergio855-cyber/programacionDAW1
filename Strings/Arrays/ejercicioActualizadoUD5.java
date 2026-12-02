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
           int opcionMenu = 0 ;
        System.out.println("1. Ejercicio de Tabla de ordenadores ");
        System.out.println("2. Ejercicio de dias");
        System.out.println("Introduce la opcion que quieres de ejercicio: ");
        opcionMenu = sc.nextInt();
     
        switch(opcionMenu){
            
            case 1: 
                int estadoActual = 0;
        int puestoModificar = 0;
        int tablaOrdenadores[];
        tablaOrdenadores = new int[15];
        Arrays.fill(tablaOrdenadores, -1);
 // validacion de los puesto a modificar del usuario en elarray de ordenadores
        while (puestoModificar <=14 && puestoModificar >= 0) {
            
            System.out.println("Introduce el numero de puesto:");
            puestoModificar = sc.nextInt();
            // traduccion: si el puesto a modificar es mayor que 0 y menor que la longitud del array de Tablaordenadores, se realiza el while donde
            // si ele stado es valido se guardara eld ato y se introduce la modificacion en el arra, y caso contrario se vuelve a pedir al usuario el estado del ordenador 
                if(puestoModificar >= 0 && puestoModificar <= tablaOrdenadores.length){
            // mantiene el valor actual en -1
                    estadoActual = -1;
            while (estadoActual != 1 && estadoActual != 0) {
               System.out.println("Introduce el estado que deseas ponerle a ese ordenador: ");
                    estadoActual = sc.nextInt();
            }
          
            // tratamos de tomar el indice que a indicado el usuario en el puestoModificar
            // para luego igualarlo al valor actual que es lo que hemos introducido anteriormente
            // se encarga de acumular los valores
            tablaOrdenadores[puestoModificar] = estadoActual;
            
                }else{         
            System.out.println("Puesto no valido");
                }
              
        }
        // muestra directamente el array entero de la tabla de ordenadores
            System.out.println(Arrays.toString(tablaOrdenadores));
                break;
                
            case 2: 
                
                
                
                 int dias = 7;
                 double importeTotal = 0 ;
             
                 double importe = 0;
                for(int i = 1; i == dias ; i++){
                    System.out.print("Registra el importe de los 7 dias de la semana: ");
                    System.out.println("importe del dia"+ i);
                    importe =  sc.nextDouble();
                     importeTotal +=importe ;
                     
                }
                double media = mediaFacturacion(importeTotal);
                System.out.println("Importe de facturacion total : " + importeTotal);
                System.out.println("Media diaria de los ingresos: "+ media);
                System.out.println("El importe mas alto es: " + mayorImporte (importe));
                System.out.println("El importe mas bajo es: " + menorImporte (importe));
                System.out.println("El numero de dias que se supera la media son: " + diasSuperadosMedia ( importeTotal, media));
        }
        
        
    }
    
    public static double mediaFacturacion (double importeTotal){
        double mediaFacturacion = importeTotal / 7 ;
        return mediaFacturacion;
    }
    
    public static double mayorImporte ( double importe){
        double importeMayor = 0;
        if(importe > importeMayor){
           importeMayor += importe; 
        }
        return importeMayor;
    }
    
    public static double menorImporte ( double importe){
        double importeMenor = 0;
        if(importe < importeMenor){
           importeMenor += importe; 
        }
        return importeMenor;
    }
    
    public static double diasSuperadosMedia (double importeTotal , double media){
        int dias = 0;
    if(importeTotal > media){
        dias++;
    }
    return dias;
}
}
