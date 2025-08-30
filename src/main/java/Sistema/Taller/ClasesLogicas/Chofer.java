/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistema.Taller.ClasesLogicas;

import java.util.ArrayList;

/**
 *La clase Chofer es una subclase de Persona que representa a los choferes de la empresa.
 * Posee información específica como número de licencia, las categorías
 * de licencia que posee y los viajes que tiene asignados.
 * Permite gestionar los viajes y categorías asociados al chofer.
 * @author matia
 */
public class Chofer extends Persona{
    private String nroLicencia;
    private ArrayList<ChoferCategoria> categorias;
    private ArrayList<Viaje> viajes;
    /**
     * Constructor parametrizado con todos los datos del chofer.
     * 
     * @param nroLicencia Número de licencia del chofer
     * @param categorias Lista de categorías de licencia que posee
     * @param viajes Lista de viajes asignados al chofer
     * @param dni Número de documento del chofer
     * @param nombre Nombre del chofer
     * @param apellido Apellido del chofer
     */
    public Chofer(String nroLicencia, ArrayList<ChoferCategoria> categorias, ArrayList<Viaje> viajes, long dni, String nombre, String apellido) {
        super(dni, nombre, apellido);
        this.nroLicencia = nroLicencia;
        this.categorias = categorias;
        this.viajes = viajes;
    }
    /**
     * Constructor que inicializa datos básicos del chofer.
     * Crea listas vacías para viajes y categorías.
     * 
     * @param nroLicencia Número de licencia del chofer
     * @param dni Número de documento del chofer
     * @param nombre Nombre del chofer
     * @param apellido Apellido del chofer
    */
    public Chofer(String nroLicencia, long dni, String nombre, String apellido) {
        super(dni, nombre, apellido);
        this.nroLicencia = nroLicencia;
        this.viajes=new ArrayList<Viaje>();
        this.categorias= new ArrayList<ChoferCategoria>();
    }
    /**
     * Constructor vacío.
     * Inicializa todos los atributos con valores por defecto y
     * crea listas vacías para viajes y categorías.
    */
    public  Chofer(){
        super();
        this.nroLicencia = "";
        this.categorias = new ArrayList<ChoferCategoria>();
        this.viajes = new ArrayList<Viaje>();
    }
    
    /**
     * Devuelve el número de licencia del chofer.
     * @return Número de licencia de tipo String
    */
    public String getNroLicencia() {
        return nroLicencia;
    }

    /**
     * Establece el número de licencia del chofer.
     * @param nroLicencia de tipo String
    */
    public void setNroLicencia(String nroLicencia) {
        this.nroLicencia = nroLicencia;
    }
    
    /**
     * Devuelve la lista de categorías de licencia del chofer.
     * @return Lista de tipo ChoferCategoria
    */
    public ArrayList<ChoferCategoria> getCategorias() {
        return categorias;
    }
    
    /**
     * Establece la lista de categorías de licencia del chofer.
     * @param categorias Lista de tipo ChoferCategoria
    */
    public void setCategorias(ArrayList<ChoferCategoria> categorias) {
        this.categorias = categorias;
    }
    
    /**
     * Devuelve la lista de viajes asignados al chofer.
     * @return Lista de tipo Viaje
    */
    public ArrayList<Viaje> getViajes() {
        return viajes;
    }
    
    /**
     * Establece la lista de viajes asignados al chofer.
     * @param viajes Lista de tipo Viaje
     */
    public void setViajes(ArrayList<Viaje> viajes) {
        this.viajes = viajes;
    }
    
    /**
     * Agrega un viaje a la lista de viajes del chofer.
     * @param viaje de tipo Viaje
     */
    public void agregarViaje(Viaje viaje){
        viajes.add(viaje);
    }
    
    /**
     * Agrega una categoría a la lista de categorías del chofer.
     * @param cat Categoría de tipo ChoferCategoria
    */
    public void agregarCategoria(ChoferCategoria cat){
        categorias.add(cat);
    }
    
    /**
     * Elimina un viaje de la lista de viajes del chofer.
     * @param viaje Viaje de tipo Viaje
    */
    public void eliminarViaje(Viaje viaje){
        viajes.remove(viaje);
    }
    
    /**
     * Devuelve los datos del chofer en formato texto.
     * @return String con los datos del chofer
    */
    @Override
    public String toString() {
        return "Chofer{"+"Nombre: "+super.getNombre()+", Apellido:"+super.getApellido()+", DNI:"+super.getDni() +", Numero de Licencia=" + nroLicencia + ", Categorias=" + categorias + ", Viajes=" + viajes + '}';
    }
    
    /**
     * Devuelve los datos necesarios del chofer en formato texto
     * @return String con datos reducidos del chofer.
     */
    
    public String toStringDatosNecesarios(){
    return super.getNombre()+super.getApellido()+" DNI: "+ super.getDni();    
    }
}
