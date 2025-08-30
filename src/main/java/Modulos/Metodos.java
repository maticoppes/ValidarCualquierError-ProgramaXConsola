/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modulos;
import Gestores.GestorViajes;
import Gestores.Listar;
import static Modulos.menu.ejecutarMenu;
import Sistema.Taller.ClasesLogicas.*;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Clase utilitaria que proporciona métodos estáticos para agregar, asociar y consultar
 * datos relacionados con choferes, vehículos y viajes. También ofrece menús para que
 * el usuario seleccione registros o listados mediante consola.
 * 
 * @author Valen
 */

public class Metodos {
    /**
     * Agrega un nuevo chofer al sistema.
     *
     * @param f El chofer a agregar.
     */
    
    public static void agregarChofer(Chofer f){    
        menu.gestorchofer.agregarChofer(f);
    }
    
    public static void agregarCategoria(ChoferCategoria c){    
        menu.gestorchofer.agregarCategoria(c);
    }
    
     /**
     * Agrega un nuevo vehículo al sistema.
     *
     * @param v El vehículo a agregar.
     */
    public static void agregarVehiculo(Vehiculo v){
        menu.gestorvehiculos.agregarVehiculo(v);
    }
    
    /**
     * Agrega un nuevo viaje al sistema.
     *
     * @param v El viaje a agregar.
     */
    public static void agregarViaje(Viaje v){
        menu.gestorviajes.agregarViaje(v);
    }
    
    /**
     * Asocia un vehículo y un chofer a un viaje existente, validando que:
     * 
     *     Los datos existan en el sistema.
     *     El chofer no tenga otro viaje superpuesto en fecha y hora.
     *     Si todo es válido, se actualiza el viaje con el chofer y vehículo correspondientes.
     *
     * @param id El ID del viaje.
     * @param patente La patente del vehículo.
     * @param dni El DNI del chofer.
     */
    public static void asociarVehiculoChoferAViaje(String id,String patente, long dni) {
        
        //Adquiero el vehiculo por patente
        Vehiculo vehiculo= menu.gestorvehiculos.getVehiculo(patente);
        //Adquiero el chofer por dni
        Chofer chofer= menu.gestorchofer.retornarChoferPorDni(dni);       
        //Busco el viaje asi lo trabajo
        Viaje viaje=menu.gestorviajes.retornarViajePorId(id);
        
         ArrayList<Viaje> viajes = menu.gestorviajes.getViajes();

        // Recorro todos los viajes para verificar si el chofer ya tiene otro viaje que se superpone.
        for (int i = 0; i < viajes.size(); i++) {
            Viaje v = viajes.get(i);
            // Ignoro el mismo viaje que quiero actualizar para no dar falsos positivos
            if (v.equals(viaje)) continue;

            if (v.getChofer() != null && v.getChofer().equals(chofer)) {
                if (v.seSuperponeCon(viaje)) {
                    System.out.println("Error: El chofer ya tiene otro viaje asignado que se superpone en fecha y horario.");
                    return;
                }
            }
        }
        viaje.setChofer(chofer);
        viaje.setVehiculo(vehiculo);

        // Actualizo la lista de viajes
        menu.gestorviajes.eliminarViaje(viaje);
        menu.gestorviajes.agregarViaje(viaje);
        System.out.println("---------------------------------------------------------");
        System.out.println("VEHICULO Y CHOFER ASOCIADO CON EXITO!!");
        System.out.println("---------------------------------------------------------");
        ejecutarMenu();
    }
    
     /**
     * Muestra un menú en consola para que el usuario seleccione una acción de registro:
     * 
     *     Registrar chofer
     *     Registrar vehículo
     *     Planificar viaje
     *     Asociar chofer y vehículo a un viaje
     * 
     * Si la entrada no es válida, se solicita nuevamente.
     */
    public static void selecccionarRegistro(){
        Scanner sc = new Scanner(System.in);
        //Hay que inicializarlo si o si porque si no se carga el programa:p
        int registro = -1;
        try {
            System.out.println("-----------------------------------------");
            System.out.println("*****************************************");
            System.out.println("-----------------------------------------");
            System.out.println("0. Volver atras");
            System.out.println("1. Registrar Chofer");
            System.out.println("2. Registrar Vehiculo");
            System.out.println("3. Planificar nuevo viaje");
            System.out.println("4. Asociar un vehiculo y un chofer a un viaje");
            System.out.println("-----------------------------------------");
            System.out.println("*****************************************");
            System.out.println("-----------------------------------------");

            registro = sc.nextInt();
        } catch (Exception e) {
            System.out.println("Entrada inválida. Por favor, ingrese un número del 0 al 4.");
            sc.nextLine(); // limpiar el buffer
            Metodos.selecccionarRegistro();
            //return para que no se siga ejecutando el código debajo del try-catch , por ahora no lo hace pero si agregamos mas cosas puede q si
            return ;
        }

        switch(registro){
            case 0 -> menu.ejecutarMenu();
            case 1 -> CargaDatos.registroChoferes();
            case 2 -> CargaDatos.registroVehiculos();
            case 3 -> CargaDatos.planificarViaje();
            case 4 -> CargaDatos.CargaAsociarVehiculoChoferAViaje();
                        
            default -> System.out.println("Opción no válida. Intente de nuevo.");
        }
        Metodos.selecccionarRegistro();
    }

    
    /**
     * Muestra un menú en consola para que el usuario seleccione un tipo de listado:
     * 
     *     Choferes, colectivos, minibuses, viajes
     *     Viajes futuros de un colectivo
     *     Cantidad de viajes realizados por choferes de colectivos
     * Si la entrada no es válida, se solicita nuevamente.
     */
    public static void seleccionarListados(){
        Scanner sc = new Scanner(System.in);
        
        int listado = -1;
        try {
            System.out.println("-----------------------------------------");
            System.out.println("*****************************************");
            System.out.println("-----------------------------------------");
            System.out.println("0. Volver atras");
            System.out.println("1. Listado de Choferes");
            System.out.println("2. Listado de Colectivos");
            System.out.println("3. Listado de Minibuses");
            System.out.println("4. Listado de Viajes");
            System.out.println("5. Listado de viajes a futuro de un colectivo");
            System.out.println("6. Cantidad de viajes realizados de cada chofer de colectivos");
            System.out.println("-----------------------------------------");
            System.out.println("*****************************************");
            System.out.println("-----------------------------------------");

            listado = sc.nextInt();
        } catch (Exception e) {
            System.out.println("Entrada inválida. Por favor, ingrese un número del 0 al 6.");
            sc.nextLine(); // limpiar buffer
            ejecutarMenu();
            //return para que no se siga ejecutando el código debajo del try-catch , por ahora no lo hace pero si agregamos mas cosas puede q si
            return ;
    }

        switch(listado){
            case 0 -> menu.ejecutarMenu();
            case 1 -> Listar.listarChoferes();
            case 2 -> Listar.listarColectivos();
            case 3 -> Listar.listarMinibuses();
            case 4 -> Listar.listarViajes();
            case 5 -> CargaDatos.cargaInformeViajesDeColectivo();
            case 6 -> Listar.informeCantidadViajesChoferesColectivo();
            default -> System.out.println("Opción no válida. Intente de nuevo.");
        }
        ejecutarMenu();
}

    
    /**
     * Muestra los viajes realizados y futuros de un colectivo específico
     * según la patente proporcionada.
     *
     * @param patente La patente del colectivo.
     */
    //Preguntar si hay viajes realizados y a realizar en colectivo
    public static void informeViajesDeColectivo(String patente) {
        Listar.listarColectivosPorPatente(patente);
    }
    
    
    
  }
    

