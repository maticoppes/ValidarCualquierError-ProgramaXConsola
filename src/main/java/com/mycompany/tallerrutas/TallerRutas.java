/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tallerrutas;
import Modulos.menu;
import Modulos.RellenoListas;


/**
 * Clase principal del sistema de gestión de viajes de Rutas S.A.
 * Inicializa datos de prueba (choferes, vehículos, viajes) y ejecuta el menú principal.
 * 
 * @author Valen
 */
public class TallerRutas {

     /**
     * Método principal que se ejecuta al iniciar el programa.
     * Se encarga de precargar datos y mostrar la bienvenida al sistema.
     *
     * @param args Argumentos de línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        RellenoListas.rellenoDeListasChoferes();
        RellenoListas.rellenoDeListasVehiculos();
        RellenoListas.rellenoDeViajes();
        System.out.println("-----------------------------------------");
        System.out.println("*****************************************");
        System.out.println("-----------------------------------------");
        System.out.println("--------->       Rutas S.A       <-------");
        System.out.println("--------->  Sistema de Gestión   <-------");
        System.out.println("-----------------------------------------");
        System.out.println("*****************************************");
        System.out.println("-----------------------------------------");
        menu.ejecutarMenu();      
    }
    
     
   
    
}
