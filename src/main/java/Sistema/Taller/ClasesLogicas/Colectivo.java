/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistema.Taller.ClasesLogicas;

/**
 *Subclase de Vehiculo que representa un Colectivo
 * y posee un atributo booleano sobre si posee
 * o no doble piso.
 * 
 * @author Valen
 */
public class Colectivo extends Vehiculo{
    private boolean pisoDoble;
     /**
     * Constructor parametrizado que inicializa la 
     * variable por defecto y llama al constructor 
     * por defecto de la superclase Vehiculo
     */
    public Colectivo() {
        super();
        this.pisoDoble = false;
    }
    /**
     * Constructor parametrizado que inicializa la variable
     * y llama al constructor parametrizado de la superclase
     * Vehiculo
     * @param pisoDoble
     * @param patente
     * @param capacidad 
     */
    public Colectivo(boolean pisoDoble, String patente, int capacidad) {
        super(patente, capacidad);
        this.pisoDoble = pisoDoble;
    }
    
    /**
     * Devuelve un booleano si posee
     * doble piso o no
     * @return boolean 
     */
    public boolean getPisoDoble() {
        return pisoDoble;
    }

    /**
     * Establece true o false dependiendo
     * si posee o no doble piso
     * @param pisoDoble 
     */
    public void setPisoDoble(boolean pisoDoble) {
        this.pisoDoble = pisoDoble;
    }

    /**
     * Devuelve los datos del Colectivo en
     * formato texto
     * @return String con los datos del Colectivo
     */
    @Override
    public String toString() {
        return "Colectivo{"+" Patente:"+super.getPatente() +", Capacidad: " + super.getCapacidad()+ ", PisoDoble=" + pisoDoble + '}';
    }    
    public String toStringListado(){
    if(pisoDoble){
        return "Colectivo{"+" Patente:"+super.getPatente() +", Capacidad: " + super.getCapacidad()+ ", Posee doble piso"+'}';
    }else{
        return "Colectivo{"+" Patente:"+super.getPatente() +", Capacidad: " + super.getCapacidad()+ ", No posee doble piso"+'}';
       
    }
}
}
