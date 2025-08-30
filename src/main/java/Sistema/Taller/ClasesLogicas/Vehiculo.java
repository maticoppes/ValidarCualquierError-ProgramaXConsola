/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistema.Taller.ClasesLogicas;
import java.util.*;
/**
 * Clase abstracta que representa a los vehículos
 * encargados de realizar viajes en la empresa, 
 * tiene informacion de la patente y la capacidad,
 * así como tambien un registro de los viajes realizados
 * o por hacer.
 *
 * @author Valen
 */

public abstract class Vehiculo {
    private  String patente;
    private int capacidad;
    private ArrayList<Viaje> viajes;
    
    /**
     * Constructor con los datos asociados al vehículo.
     * @param patente String perteneciente a la patente
     * @param capacidad Entero que representa la capacidad de pasajeros
     * @param viajes ArrayList con los viajes correspondientes a este vehículo
     */
    public Vehiculo(String patente, int capacidad, ArrayList<Viaje> viajes) {
        this.patente = patente;
        this.capacidad = capacidad;
        this.viajes = viajes;
    }
    
    
    /**
     * Constructor que solo inicializa patente y capacidad, 
     * se crea un arraylist vacío para viaje
     * 
     * @param patente
     * @param capacidad 
     */
    
    public Vehiculo(String patente, int capacidad) {
        this.patente = patente;
        this.capacidad = capacidad;
        this.viajes= new ArrayList<>();
    }
    
    /**
     * Constructor vacío.
     * Inicializa los atributos con valores por defecto
     */
    public Vehiculo() {
        this.patente = "";
        this.capacidad = 0;
        this.viajes= new ArrayList<>();
    }
    /**
     * Devuelve la patente del vehículo
     * @return String en formato (XXX000) o (XX000XX)
     */
    public String getPatente() {
        return patente;
    }
    /**
     * Establece la patente del vehículo
     * @param patente String en formato (XXX000) o (XX000XX)
     */
    public void setPatente(String patente) {
        this.patente = patente;
    }
    /**
     * Devuelve una lista de los viajes asociado a este vehículo
     * @return Lista de tipo Viaje
     */
    public ArrayList<Viaje> getViajes() {
        return viajes;
    }
    /**
     * Establece una lista de viajes asociada a este vehículo
     * @param viajes Lista de tipo Viaje
     */
    public void setViajes(ArrayList<Viaje> viajes) {
        this.viajes = viajes;
    }
    /**
     * Devuelve la capacidad del vehículo
     * @return Entero representando capacidad de pasajeros
     */
    public int getCapacidad() {
        return capacidad;
    }
    /**
     * Establece la capacidad de pasajeros del vehículo
     * @param capacidad de tipo int
     */
    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
    /**
     * Devuelve en formato texto una lista de viajes
     * @return String con los viajes asociados al vehículo
     */
    public String getViajesToString() {
        return "Viajes: "+viajes;
    }
    /**
     * Devuelve en formato texto los datos del vehículo
     * @return String con los datos del vehículo
     */
    @Override
    public String toString() {
        return "Vehiculo{" + "patente=" + patente + ", capacidad=" + capacidad + '}';
    }
    
}
