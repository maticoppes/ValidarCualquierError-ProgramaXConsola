/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestores;

import Sistema.Taller.ClasesLogicas.Vehiculo;
import java.util.ArrayList;
import java.util.*;

/**
 * Gestor encargado de administrar los vehículos de la empresa.
 * Permite realizar operaciones de gestión sobre los vehículos como
 * agregar, eliminar y buscar vehículos por patente.
 * Utiliza un ArrayList para almacenar los objetos de tipo Vehiculo
 * @author Valen
 */
public class GestorVehiculos {
    ArrayList<Vehiculo> vehiculos = new ArrayList<>();
    
    /**
     * Agrega un nuevo vehículo a la empresa.
     * @param v Objeto de tipo Vehiculo a agregar
     */
    public void agregarVehiculo(Vehiculo v){
        vehiculos.add(v);
    }
    
    /**
     * Elimina un vehículo de la empresa basándose en su patente.
     * Utiliza un Iterator para evitar problemas de concurrencia
     * durante la eliminación.
     * @param patente String con la patente del vehículo a eliminar
     */
    public void  eliminarVehiculo(String patente){
        Iterator <Vehiculo> it=vehiculos.iterator();
        while(it.hasNext()){
            Vehiculo v = it.next();
            if(v.getPatente().equalsIgnoreCase(patente)){
                it.remove();
            }
        }
    }
    
    /**
     * Busca y retorna un vehículo específico basado en su patente.
     * La búsqueda es insensible a mayúsculas y minúsculas.
     * @param patente String con la patente del vehículo buscado
     * @return Objeto Vehiculo si se encuentra, null si no existe
     */
    public Vehiculo getVehiculo(String patente){
        for(Vehiculo v : vehiculos){
            if(v.getPatente().equalsIgnoreCase(patente))
                return v;
        }
        return null;
    }
    
    
    /**
     * Devuelve la lista completa de vehículos de la empresa.
     * @return ArrayList de vehículos
     */
    public ArrayList<Vehiculo> getVehiculos(){
        return vehiculos;
    }
}
