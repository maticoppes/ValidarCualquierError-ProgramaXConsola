/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistema.Taller.ClasesLogicas;

/**
 *Subclase de Vehiculo que representa un Minibus
 * y posee atributos booleanos sobre características 
 * como si posee bodega o si cuenta con aire acondicionado.
 * 
 * @author Valen
 */
public class Minibus extends Vehiculo{
    private boolean tieneBodega;
    private boolean aireAcondicionado;
    
    /**
     * Constructor parametrizado que inicializa las 
     * variables por defecto y llama al constructor 
     * por defecto de la superclase Vehiculo
     */
    public Minibus(){
        super();
        this.tieneBodega = false;
        this.aireAcondicionado = false;
    }
    
    /**
     * Constructor parametrizado que inicializa sus
     * respectivas variables y llama al constructor
     * parametrizado de la superclase Vehiculo
     * 
     * @param tieneBodega boolean
     * @param aireAcondicionado boolean
     * @param patente String con la patente del Minibus
     * @param capacidad int con la capacidad de pasajeros
     */
    public Minibus(boolean tieneBodega, boolean aireAcondicionado, String patente, int capacidad) {
        super(patente, capacidad);
        this.tieneBodega = tieneBodega;
        this.aireAcondicionado = aireAcondicionado;
    }

    /**
     * Devuelve un booleano dependiendo si 
     * cuenta o no con bodega
     * @return boolean
     */
    public boolean isTieneBodega() {
        return tieneBodega;
    }

    /**
     * Establece true o false sobre
     * si tiene o no bodega
     * @param tieneBodega de tipo boolean
     */
    public void setTieneBodega(boolean tieneBodega) {
        this.tieneBodega = tieneBodega;
    }

    /**
     * Devuelve un booleano sobre si cuenta o no 
     * con aire acondicionado
     * @return boolean
     */
    public boolean isAireAcondicionado() {
        return aireAcondicionado;
    }

    /**
     * Establece true o false sobre si cuenta
     * o no con aire acondicionado
     * @param aireAcondicionado de tipo boolean
     */
    public void setAireAcondicionado(boolean aireAcondicionado) {
        this.aireAcondicionado = aireAcondicionado;
    }

    /**
     * Devuelve los datos del Minibus en texto
     * @return String con los datos del Minibus
     */
    @Override
    public String toString() {
        return "Minibus{" +" patente= " +super.getPatente()+ " tieneBodega= " + tieneBodega + ", aireAcondicionado= " + aireAcondicionado + '}';
    }    
    public String toStringListado(){
        if(tieneBodega&&aireAcondicionado){
            return "Minibus{" +" patente= " +super.getPatente()+ ", cuenta con bodega"+ " y aire acondicionado"+ '}'; 
        }
        if(tieneBodega&&!aireAcondicionado){
            return "Minibus{" +" patente= " +super.getPatente()+ ", solo cuenta con bodega"+ '}'; 
        }
        if(!tieneBodega&&aireAcondicionado){
            return "Minibus{" +" patente= " +super.getPatente()+ ", solo cuenta con aire acondicionado"+ '}'; 
        }
        if(!tieneBodega&&!aireAcondicionado){
            return "Minibus{" +" patente= " +super.getPatente()+ ", no cuenta con bodega ni aire acondicionado"+ '}'; 
        }
        return null;
    }
}
