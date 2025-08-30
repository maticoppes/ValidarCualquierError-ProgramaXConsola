/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestores;
import Sistema.Taller.ClasesLogicas.Viaje;

import java.util.ArrayList;

/**
 *Gestor encargado de administrar la colección de viajes de la empresa.
 * Permite realizar operaciones CRUD (crear, leer, actualizar, eliminar) 
 * sobre los viajes almacenados en el sistema.
 * Utiliza un ArrayList para almacenar los objetos de tipo Viaje.
 * @author matia
 */
public class GestorViajes {
    private ArrayList<Viaje> viajes;
    
    /**
     * Constructor que inicializa la lista de viajes vacía.
     */
    public GestorViajes(){
        this.viajes= new ArrayList<>();
    }
    
    /**
     * Devuelve la lista completa de viajes almacenados en el sistema.
     * @return ArrayList de viajes
     */
    public ArrayList<Viaje> getViajes(){
        return viajes;
    }
    
    /**
     * Agrega un nuevo viaje al sistema.
     * @param v Objeto de tipo Viaje a agregar
     */
    public void agregarViaje(Viaje v){
        viajes.add(v);
    }
    
    /**
     * Elimina un viaje específico del sistema.
     * @param v Objeto de tipo Viaje a eliminar
     */
    public void eliminarViaje(Viaje v){
        viajes.remove(v);
        System.out.println("Viaje eliminado");
    }
    
    /**
     * Busca y retorna un viaje específico basado en su identificador único.
     * @param id String con el identificador del viaje
     * @return Objeto Viaje si se encuentra, null si no existe
     */
    public Viaje retornarViajePorId(String id){
        for (Viaje v : viajes) {
            if (v.getId().equals(id)) {
                return v;
            }
        }
        return null;
    }
}
