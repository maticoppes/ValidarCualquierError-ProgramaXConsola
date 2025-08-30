/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestores;
import Modulos.menu;
import Sistema.Taller.ClasesLogicas.Categoria;
import Sistema.Taller.ClasesLogicas.CategoriaClase;
import Sistema.Taller.ClasesLogicas.Chofer;
import Sistema.Taller.ClasesLogicas.ChoferCategoria;
import Sistema.Taller.ClasesLogicas.Colectivo;
import Sistema.Taller.ClasesLogicas.Minibus;
import Sistema.Taller.ClasesLogicas.Vehiculo;
import Sistema.Taller.ClasesLogicas.Viaje;
import java.time.LocalDate;
import java.util.*;
import java.time.LocalTime;

/**
 *  Esta clase posee métodos encargados de mostrar listas de Choferes,
 * Colectivos, Minibuses, Viajes y el informe por Chofer de la cantidad
 * de viajes realizados.
 * @author Valen Un dato mas
 */
public class Listar {
    /**
     * Lista todos los choferes que se encuentran cargados en el sistema.
     */
    public static void listarChoferes(){
        
        ArrayList<Chofer> choferes = menu.gestorchofer.getChoferes();
        System.out.println("---------------------------------------------------------");
        System.out.println("Lista de choferes");
        System.out.println("---------------------------------------------------------");
        String categoriass;
        for(Chofer c : choferes){
            ArrayList<CategoriaClase> categorias = new ArrayList<>();
            System.out.println("DNI: " + c.getDni() + " - Nombre completo: " + c.getApellido() + ", " + c.getNombre());
            System.out.println("Categoriaaaaas:");
            for(ChoferCategoria categoria : c.getCategorias()){
                categoriass="";
                LocalDate fecha= LocalDate.parse(categoria.getFechaVencimiento());
                LocalDate fechaahora = LocalDate.now();
                if(fechaahora.isBefore(fecha)){
                    categorias.add(categoria.getCategoria());
                    categoriass=categoriass+categoria.getCategoria().getTipo()+"   ";
                }
                System.out.println(categoriass);
            }
            
        }
        System.out.println("---------------------------------------------------------");
    }
    /**
     * Lista todos los Colectivos que se encuentran cargados en el sistema.
     */
    public static void listarColectivos(){
        for (Vehiculo v : menu.gestorvehiculos.getVehiculos()) {
            if(v instanceof Colectivo){
                System.out.println(((Colectivo) v).toStringListado());
            }
        }
    }
    /**
     * Detalla la información de los viajes que tiene para realizar un Colectivo
     * determinado.
     * Este método no solo tiene en cuenta la fecha a futuro, sino también la hora a futuro
     * en caso de que la fecha coincida.
     * @param patente String de la patente del Colectivo.
     */

    public static void listarColectivosPorPatente(String patente){
        boolean poseeviaje = false;
        ArrayList <Viaje> viajes = menu.gestorviajes.getViajes();
        for(Viaje v : viajes){
            if(v.getVehiculo()!=null){
            LocalDate ahora = LocalDate.now();
            LocalDate horaviaje = LocalDate.parse(v.getFecha());
            if(v.getVehiculo().getPatente().equalsIgnoreCase(patente)&&v.getVehiculo() instanceof Colectivo){
                if(ahora.isBefore(horaviaje)){
                    System.out.println(v.toString());
                    poseeviaje=true;
                    }
                if(true){
                    LocalTime horaahora = LocalTime.now();
                    LocalTime horasalidaviaje= LocalTime.parse(v.getHorarioSalida());
                    if(horaahora.isBefore(horasalidaviaje)){
                        System.out.println(v.toString());
                        poseeviaje=true;
                    }
                }
            }
            }
        }
        if(poseeviaje==false){
            System.out.println("El Colectivo ingresado no posee viajes para realizar a futuro.");
        }
    }
    
    /**
     * Lista todos los Minibuses que se encuentran cargados en el sistema.
     */
    public static void listarMinibuses(){
         Iterator<Vehiculo> it = menu.gestorvehiculos.getVehiculos().iterator();
         while(it.hasNext()){
            Vehiculo v = it.next();
            if(v instanceof Minibus){
                System.out.println(((Minibus) v).toStringListado());
            }
         }
    }
    /**
     * Lista todos los Viajes que se encuentran cargados en el sistema.
     */
    public static void listarViajes(){
            ArrayList<Viaje> lista = menu.gestorviajes.getViajes();
            System.out.println("Cantidad de viajes: " + lista.size());
            for (int i = 0; i < lista.size(); i++) {
                System.out.println("VIAJE #" + (i+1));
                System.out.println(lista.get(i));
                System.out.println("-----------");
            }
        }

    /**
     * El siguiente método se encarga de cargar la lista de viajes, para sacar información
     * de cada uno y verificar si se realizó en colectivos. Si el viajes se realizó en colectivo, se 
     * utiliza el HasMap(Clave, valor) para contar la cantidad de viajes realizados por chofer.
     */
    public static void informeCantidadViajesChoferesColectivo() {
        Map<Chofer, Integer> informe= new HashMap<>();
        
        ArrayList<Viaje> viajes = menu.gestorviajes.getViajes();
        for(Viaje v : viajes){
            Vehiculo vehiculo = v.getVehiculo();
            if(vehiculo instanceof Colectivo){
                
                LocalDate horallegada = LocalDate.parse(v.getFecha());                
                LocalDate ahora = LocalDate.now();
                if(ahora.isAfter(horallegada)){
                    if(informe.containsKey(v.getChofer())){
                        int contador = informe.get(v.getChofer());
                        informe.put(v.getChofer(),contador+1);
                    }else{
                        informe.put(v.getChofer(),1);
                    }
                }
            }
        }
        for(Chofer c: informe.keySet()){
            if(informe.get(c)>1){
                System.out.println("El chofer: "+c.toStringDatosNecesarios()+ ". Ha realizado "+ informe.get(c)+" viajes.");
            }else{
                System.out.println("El chofer: "+c.toStringDatosNecesarios()+ ". Ha realizado "+ informe.get(c)+" viaje.");
            }
        }
}
}
