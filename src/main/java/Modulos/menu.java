/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modulos;

import Gestores.GestorChofer;
import Gestores.GestorVehiculos;
import Gestores.GestorViajes;
import java.util.*;


/**
 * Esta clase declara las listas globales de Vehiculos, Choferes y Viajes, 
 * además se muestran los mensajes que verá el usuario para navegar
 * por el sistema.
 * @author Valen
 */
public class menu {
    /*Se declaran estas variables estáticas para 
    *que sean listas globales. Pertenecen a la clase y no 
    *a un objeto.
    */
    public static GestorVehiculos gestorvehiculos = new GestorVehiculos();
    public static GestorChofer gestorchofer = new GestorChofer();
    public static GestorViajes gestorviajes = new GestorViajes();
    public static void ejecutarMenu(){
        
        String ingreso;
        System.out.println("-----------------------------------------");
        System.out.println("MENU PRINCIPAL ");    
        System.out.println("0. Salir del sistema");
        System.out.println("1. Registros");       
        System.out.println("2. Listados");
        System.out.println("-----------------------------------------");
        System.out.println("Ingrese una opción: "); 
        Scanner sc = new Scanner (System.in);
        ingreso = sc.nextLine();
        
       switch (ingreso){
            case "0"->{
                System.out.println("-----------------------------------------");
                System.out.println("*****************************************");
                System.out.println("-----------------------------------------");                
                System.out.println("Saliendo del sistema...");
                System.out.println("..");
                System.out.println(".");
                System.exit(0);
            }    
            case "1"-> {
                System.out.println("Seleccionando registro...");
                System.out.println("..");
                System.out.println(".");
                Metodos.selecccionarRegistro();
            }
            case "2"->{
                  System.out.println("Listando resultados...");
                  System.out.println("..");
                  System.out.println(".");
                  Metodos.seleccionarListados();
            }
            
            default -> {
                    System.out.println("-----------------------------------------");
                    System.out.println("*****************************************");
                    System.out.println("-----------------------------------------");
                    System.out.println("Opción inválida. Intente nuevamente: \n");//\n te da un salto de linea :0                    
                    System.out.println("-----------------------------------------");
                    System.out.println("*****************************************");
                    System.out.println("-----------------------------------------");
                    ejecutarMenu();
                }
       }
    }
}



