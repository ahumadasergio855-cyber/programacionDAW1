package com.mycompany.ejercicioayer;

/**
 *
 * @author Carmen
 */
import java.util.Scanner;
public class EjercicioAyer {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
                /**Clinica de depilacion laser tiene 2 tipos de sesiones
        0.- Acaba el programa
        1.- Corporal
        2.- Facial
        Precio corporal: 20€
        Precio facial: 40€
        Si quiere sessión indolora un suplemento de 20€
        Ejercicio:
        Preguntar nombre al usuario, su edad, presupuesto
        Mensaje si el presupuesto es menor al precio:
        System.out.print( nombre + " no te puedes permitir esa sesion ");
        Si se la puede permitir entonces
        System.out.print( "Realizando Session....");
        System.out.print( nombre + " has terminado su sesion\nTe sobran: " +
        precioRestante );
        System.out.print("Gracias por su visita");
        sigue dentro del bucle*/
                // declaracion de las variables
        double precioTratamiento = 0 ;
        String nombre  = "";
        int opcionMenu = 0;
            do {
                System.out.println("MENU DE CLINICA DE DEPILACIÓN");
                System.out.println("0. Salir ");
                System.out.println("1. Tratamiento Corporal ( 20 EUROS)");
                System.out.println("2. Tratamiento Facial ( 40  EUROS)");
                System.out.println("Si desea que sea una sesion indolora 20 Euros extra");
                System.out.println("Seleccione la opcion: ");
                opcionMenu =  sc.nextInt();
            System.out.println("Introduce tu nombre: ");
                    sc.nextLine();
                    nombre = sc.nextLine();
                    System.out.println("Introduce tu edad: ");
                    int edadCliente = sc.nextInt();
            switch(opcionMenu){
                case 1: 
                    precioTratamiento = 20;
                    
                    System.out.println("Si desea el tratamiento indoloro seran 20 euros extras ( 1- si , 2- no) : ");
                    int tratamientoIndoloro = sc.nextInt();
                    sc.nextLine();
                    if( tratamientoIndoloro == 1 ){
                        precioTratamiento = precioTratamiento + 20;
                    }
                    System.out.println("Introduce el presupuesto: ");
                    double presupuestoCliente =  sc.nextDouble();
                    if(presupuestoCliente < precioTratamiento){
                        System.out.println("no te lo puedes permitir");
                        
                    } else {
                        System.out.println("Realizando sesion...");
                        System.out.println(nombre  +  " te sobran " + (presupuestoCliente - precioTratamiento));
                    }
                    break;
                    
                case 2:
                    precioTratamiento = 40;
                    System.out.println("Si desea el traamiento indoloro seran 20 euros extras ( 1- si , 2- no) : ");
                    tratamientoIndoloro = sc.nextInt();
                    if( tratamientoIndoloro == 1 ){
                        precioTratamiento = precioTratamiento + 20;
                    }else {
                        System.out.println("Introduce el presupuesto: ");
                    presupuestoCliente =  sc.nextDouble();
                    if(presupuestoCliente < precioTratamiento){
                        System.out.println("no te lo puedes permitir");
                        System.out.println("Introduce el presupuesto: ");
                        presupuestoCliente = sc.nextDouble();
                    } else {
                        System.out.println("Realizando sesion...");
                        System.out.println(nombre +  "te sobran " + (presupuestoCliente - precioTratamiento));
                    }
                    
                    }
                    break;
                default:
                    System.out.println("Error");
            }
            }while(opcionMenu !=0);
        
    }
}
