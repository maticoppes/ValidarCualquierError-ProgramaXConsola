/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistema.Taller.ClasesLogicas;

import java.util.ArrayList;

/**
 *La clase ciudad representa una ciudad de una provincia Argentina,
 * posee atributos de nombre, provincia de tipo Provincia y 
 * dos listas perteneciente a los viajes que arriban y salen
 * de la ciudad.
 * 
 * @author Valen
 */
public class Ciudad {
    private String nombre;
    private Provincia provincia;
    private ArrayList<Viaje> viajesDestino;
    private ArrayList<Viaje> viajesOrigen;
    /**
     * Constructor parametrizado con todos los datos de la ciudad.
     * @param nombre Nombre de la ciudad
     * @param provincia Provincia a la que pertenece la ciudad
     * @param viajesDestino Lista de viajes que llegaron/llegarán a la ciudad
     * @param viajesOrigen Lista de viajes que partieron/partirán de la ciudad
     */
    public Ciudad(String nombre, Provincia provincia, ArrayList<Viaje> viajesDestino, ArrayList<Viaje> viajesOrigen) {
        this.nombre = nombre;
        this.provincia = provincia;
        this.viajesDestino = viajesDestino;
        this.viajesOrigen = viajesOrigen;
    }
    /**
     * Constructor parametrizado solo con datos del nombre de la ciudad
     * y la provincia, se inicializan las dos listas como vacías. 
     * @param nombre
     * @param provincia 
     */
    public Ciudad(String nombre, Provincia provincia){
        this.nombre=nombre;
        this.provincia=provincia;
        this.viajesDestino = new ArrayList<Viaje>() ;
        this.viajesOrigen = new ArrayList<Viaje>();
    }
    /**
    * Constructor vacío
    * Se inicializan los atributos con valores por
    * defecto, nulos o vacíos
    */
    public Ciudad (){
        this.nombre = "";
        this.provincia = null;
        this.viajesDestino = new ArrayList<Viaje>() ;
        this.viajesOrigen = new ArrayList<Viaje>();
    }
    
    /**
     * Devuelve el nombre de la ciudad
     * @return String 
     */
    public String getNombre() {
        return nombre;
    }
    
    /**
     * Establece el nombre de la ciudad
     * @param nombre de tipo String
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve la provincia a la que pertenece la ciudad
     * @return Provincia de tipo Provincia
     */
    public Provincia getProvincia() {
        return provincia;
    }

    /**
     * Establece la provincia a la que pertenece la ciudad
     * @param provincia de tipo Provincia
     */
    public void setProvincia(Provincia provincia) {
        this.provincia = provincia;
    }

    /**
     * Devuelve una lista de los viajes que llegaron/llegarán a la ciudad
     * @return Lista de tipo Viaje
     */
    public ArrayList<Viaje> getViajesDestino() {
        return viajesDestino;
    }

    /**
     * Establece la lista de viajes que llegaron/llegarán a la ciudad
     * @param viajesDestino Lista de tipo Viaje
     */
    public void setViajesDestino(ArrayList<Viaje> viajesDestino) {
        this.viajesDestino = viajesDestino;
    }

    /**
     * Devuelve la lista de viajes que partieron/partirán de la ciudad
     * @return Lista de tipo Viaje
     */
    public ArrayList<Viaje> getViajesOrigen() {
        return viajesOrigen;
    }
    
    /**
     * Se agrega el viaje pasado por parámetro a la lista de viajes 
     * que llegaron/llegarán a la ciudad
     * @param viaje de tipo Viaje
     */
     public void agregarViajeDestino(Viaje viaje){
        viajesDestino.add(viaje);
    }
    
     /**
      * Se elimina el viaje pasado por parámetro de la listas de viajes 
      * que llegaron/llegarán a la ciudad
      * @param viaje de tipo Viaje
      */
    public void eliminarViajeDestino(Viaje viaje){
        viajesDestino.remove(viaje);
    }
    /**
      * Se agrega el viaje pasado por parámetro a la listas de viajes 
      * que partieron/partirán de la ciudad
      * @param viaje de tipo Viaje
      */
     public void agregarViajeOrigen(Viaje viaje){
        viajesOrigen.add(viaje);
    }
    
     /**
      * Se elimina el viaje pasado por parámetro de la lista de 
      * viajes que partieron/partirán de la ciudad.
      * @param viaje 
      */
    public void eliminarViajeOrigen(Viaje viaje){
        viajesOrigen.remove(viaje);
    }
    
   /**
     * Establece la lista de viajes que partieron/partirán a la ciudad
     * @param viajesOrigen Lista de tipo Viaje
     */
    public void setViajesOrigen(ArrayList<Viaje> viajesOrigen) {
        this.viajesOrigen = viajesOrigen;
    }

    /**
     * Devuelve los detalles de la ciudad en forma de texto
     * @return String con detalles de la ciudad
     */
    @Override
    public String toString() {
        return "Ciudad{" + "nombre=" + nombre + ", provincia=" + provincia + ", viajesDestino=" + viajesDestino + ", viajesOrigen=" + viajesOrigen + '}';
    }
}
