/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistema.Taller.ClasesLogicas;

/**
 * Representa a las personas de la empresa, en específico a los
 * choferes encargados de conducir los vehículos de la empresa.
 * Posee atributos característicos de cada persona como dni, nombre y apellido.
 * Es una clase abstractra utilizada como superclase.
 *
 * @author Valen
 */


public abstract class Persona {
    private long dni;
    private String nombre;
    private String apellido;
    
/**
 * Constructor parametrizado que inicializa todas las variables.
 * @param dni   numero de documento de tipo long
 * @param nombre nombre de la persona de tipo String
 * @param apellido  apellido de la persona de tipo String
 */
    public Persona(long dni, String nombre, String apellido) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
    
    }
    /**
     * Constructor vacío que inicializa las variables 
     * con valores por defecto
     * 
     */
    public Persona() {
        this.dni = 0;
        this.nombre = "";
        this.apellido = "";
    }

    /**
     * Devuelve el número de documento de la persona
     * @return Número de documento de tipo long
     */
    public long getDni() {
        return dni;
    }
    
    /**
     * Establece el número de documento de la persona
     * @param dni de tipo long
     */
    public void setDni(long dni) {
        this.dni = dni;
    }
    
    /**
     * Devuelve el nombre de la persona
     * @return Nombre de tipo String
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre de la persona
     * @param nombre de tipo String
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

     /**
     * Devuelve el apellido de la persona
     * @return Apellido de tipo String
     */
    public String getApellido() {
        return apellido;
    }
    
    /**
     * Establece el apellido de la persona
     * @param apellido de tipo String
     */
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    /**
     * Devuelve los datos de la persona en
     * texto
     * @return String con datos de la persona
     */
    @Override
    public String toString() {
        return "Persona{" + "dni=" + dni + ", nombre=" + nombre + ", apellido=" + apellido + '}';
    }    
}
