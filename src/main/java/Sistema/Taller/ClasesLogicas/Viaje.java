/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistema.Taller.ClasesLogicas;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Representa un viaje programado de un vehículo entre dos ciudades,
 * con información sobre chofer, vehículo, horarios y fecha.
 * Permite verificar si dos viajes se superponen en el tiempo.
 * 
 * @author matia
 */
    public class Viaje {
    private String id;
    private String fecha;
    private String horarioSalida;
    private String horarioLlegada;
    private Chofer chofer;
    private Ciudad ciudadDestino;
    private Ciudad ciudadOrigen;
    private Vehiculo vehiculo;

     /**
     * Constructor con todos los datos de un viaje.
     * 
     * @param fecha Fecha del viaje (yyyy-MM-dd)
     * @param horarioSalida Hora de salida (HH:mm)
     * @param horarioLlegada Hora de llegada (HH:mm)
     * @param id Identificador del viaje
     * @param chofer Chofer asignado
     * @param ciudadDestino Ciudad de destino
     * @param ciudadOrigen Ciudad de origen
     * @param vehiculo Vehículo asignado
     */
    public Viaje(String fecha, String horarioSalida, String horarioLlegada, String id,Chofer chofer, Ciudad ciudadDestino, Ciudad ciudadOrigen, Vehiculo vehiculo) {
        this.id=id;
        this.fecha = fecha;
        this.horarioSalida = horarioSalida;
        this.horarioLlegada = horarioLlegada;
        this.chofer = chofer;
        this.ciudadDestino = ciudadDestino;
        this.ciudadOrigen = ciudadOrigen;
        this.vehiculo = vehiculo;
    }
    /**
     * Constructor vacío.
     * Inicializa los atributos con valores nulos.
     */
    public Viaje (){
        this.fecha=null;
        this.horarioSalida=null;
        this.horarioLlegada=null;
        this.chofer = null;
        this.ciudadDestino = null;
        this.ciudadOrigen = null;
        this.vehiculo = null;
    }
    /**
     * Constructor que inicializa solo el origen, destino, fecha y horarios, chofer y vehículo quedan sin asignar.
     * @param origen
     * @param destino
     * @param fecha
     * @param llegada
     * @param salida
     */
    public Viaje(Ciudad origen, Ciudad destino,String fecha, String llegada,String salida) {
    this.ciudadOrigen = origen;
    this.ciudadDestino = destino;
    this.fecha= fecha;
    this.horarioLlegada = llegada;
    this.horarioSalida = salida;
    this.chofer = null;
    this.vehiculo = null;
}
    
    /**
     * Devuelve la fecha del viaje.
     * @return Fecha en formato yyyy-MM-dd
     */
    public String getFecha() {
        return fecha;
    }
    /**
     * Establece la fecha del viaje.
     * @param fecha Fecha en formato yyyy-MM-dd
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    /**
     * Devuelve el horario de salida
     * @return Hora de salida (HH:mm)
     */
    public String getHorarioSalida() {
        return horarioSalida;
    }
    /**
     * Establece el horario de salida
     * @param horarioSalida Hora en formato(HH:mm)
     */
    public void setHorarioSalida(String horarioSalida) {
        this.horarioSalida = horarioSalida;
    }
    /**
     * Devuelve el horario de llegada
     * @return Hora de llegada (HH:mm)
     */
    public String getHorarioLlegada() {
        return horarioLlegada;
    }
    /**
     * Establece el horario de llegada
     * @param horarioLlegada Hora en formato(HH:mm)
     */
    public void setHorarioLlegada(String horarioLlegada) {
        this.horarioLlegada = horarioLlegada;
    }
    /**
     * Devuelve el chofer asignado a este viaje
     * @return Chofer tipo Chofer
     */
    public Chofer getChofer() {
        return chofer;
    }
    /**
     * Establece el chofer que realizará el viaje
     * @param chofer tipo Chofer
     */
    public void setChofer(Chofer chofer) {
        this.chofer = chofer;
    }
    /**
     * Devuelve la ciudad donde se dirige el viaje.
     * @return Ciudad de tipo Ciudad
     */
    public Ciudad getCiudadDestino() {
        return ciudadDestino;
    }
    /**
     * Establece la ciudad hacia donde se dirige  el viaje
     * @param ciudadDestino tipo Ciudad
     */
    public void setCiudadDestino(Ciudad ciudadDestino) {
        this.ciudadDestino = ciudadDestino;
    }
    /**
     * Devuelve la ciudad de donde sale el viaje
     * @return tipo Ciudad
     */
    public Ciudad getCiudadOrigen() {
        return ciudadOrigen;
    }
    /**
     * Establece la ciudad de donde sale el viaje
     * @param ciudadOrigen tipo Ciudad
     */
    public void setCiudadOrigen(Ciudad ciudadOrigen) {
        this.ciudadOrigen = ciudadOrigen;
    }
    /**
     * Devuelve el vehículo en que se realiza el viaje
     * @return tipo Vehiculo(Colectivo o Microbus)
     */
    public Vehiculo getVehiculo() {
        return vehiculo;
    }
    /**
     * Establece el vehiculo en que se realizará el viaje
     * @param vehiculo tipo Vehiculo
     */
    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }
    /**
     * Devuelve la id característica del viaje
     * @return Id en formato de cadena de texto
     */
    public String getId() {
        return id;
    }
    /**
     * Establece la id característica del viaje
     * @param id tipo String
     */
    
    public void setId(String id) {
        this.id = id;
    }
    /**
     * Se encarga de comparar si este viaje
     * se superpone, en la misma fecha, con 
     * el viaje cargado como parámetro (otro)
     * @param otro de tipo Viaje
     * @return boolean
     */
    public boolean seSuperponeCon(Viaje otro) {
        // Verificar que sea la misma fecha
        LocalDate fechaThis = LocalDate.parse(this.fecha);
        LocalDate fechaOtro = LocalDate.parse(otro.fecha);
       
        if (!fechaThis.equals(fechaOtro)) {
            return false; // No se superponen si son en diferentes días
        }

        // Convertimos los horarios de salida y llegada a LocalTime
        LocalTime salidaThis = LocalTime.parse(this.horarioSalida);
        LocalTime llegadaThis = LocalTime.parse(this.horarioLlegada);
        LocalTime salidaOtro = LocalTime.parse(otro.horarioSalida);
        LocalTime llegadaOtro = LocalTime.parse(otro.horarioLlegada);

        // Verificamos si los horarios se superponen
        return (salidaThis.isBefore(llegadaOtro) && salidaOtro.isBefore(llegadaThis));
    }
    /**
     * Devuelve los detalles del viaje en texto
     * @return String con los datos del viaje
     */
    @Override
    public String toString() {
        return "--------------------------------------------" +
           "\nID del Viaje: " + id +
           "\nFecha: " + fecha +
           "\nHora de Salida: " + horarioSalida +
           "\nHora de Llegada: " + horarioLlegada +
           "\nOrigen: " + (ciudadOrigen != null ? ciudadOrigen.getNombre() + ", " + ciudadOrigen.getProvincia() : "No asignado") +
           "\nDestino: " + (ciudadDestino != null ? ciudadDestino.getNombre() + ", " + ciudadDestino.getProvincia() : "No asignado") +
           "\nChofer: " + (chofer != null ? chofer.getNombre() + " " + chofer.getApellido() : "No asignado") +
           "\nVehículo: " + (vehiculo != null ? vehiculo.getPatente() : "No asignado") +
           "\n--------------------------------------------";
    }
}
