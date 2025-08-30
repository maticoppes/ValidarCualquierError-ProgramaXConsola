/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modulos;

import Sistema.Taller.ClasesLogicas.Categoria;
import Sistema.Taller.ClasesLogicas.CategoriaClase;
import Sistema.Taller.ClasesLogicas.Chofer;
import Sistema.Taller.ClasesLogicas.ChoferCategoria;
import Sistema.Taller.ClasesLogicas.Ciudad;
import Sistema.Taller.ClasesLogicas.Colectivo;
import Sistema.Taller.ClasesLogicas.Minibus;
import Sistema.Taller.ClasesLogicas.Provincia;
import Sistema.Taller.ClasesLogicas.Vehiculo;
import Sistema.Taller.ClasesLogicas.Viaje;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * Esta clase contiene métodos que cargan datos en las 
 * listas con el fin de poder testear el sistema. 
 * @author Valen
 */
public class RellenoListas {
    /**
     * Precarga una lista de choferes con sus respectivas categorías habilitantes
     * y los agrega al gestor de choferes.
     */
     public static void rellenoDeListasChoferes(){
                
        Chofer matias = new Chofer("1234", 44282919," Matias", " Coppes" );
        Chofer valen = new Chofer("123234", 23382919," Valen", " Benedetto" );
        Chofer lucas = new Chofer("9876", 30111222, "Lucas", "Coquet");
        Chofer flor = new Chofer("4567", 40999888, "Florencia", "Martínez");              

        CategoriaClase ca=new CategoriaClase(Categoria.COLECTIVO);
        ChoferCategoria caCho=new ChoferCategoria(ca, "2026-06-30");
        CategoriaClase ca2=new CategoriaClase(Categoria.MICROBUS);
        ChoferCategoria caCho2=new ChoferCategoria(ca2, "2025-12-31");
        CategoriaClase ca3=new CategoriaClase(Categoria.COLECTIVO);
        ChoferCategoria caCho3=new ChoferCategoria(ca3, "2026-04-25");
        CategoriaClase ca4=new CategoriaClase(Categoria.MICROBUS);
        ChoferCategoria caCho4=new ChoferCategoria(ca4, "2026-04-25");
        
        
        matias.getCategorias().add(caCho);
        valen.getCategorias().add(caCho2);
        lucas.getCategorias().add(caCho3);
        flor.getCategorias().add(caCho4);
        flor.getCategorias().add(caCho3);
        
        menu.gestorchofer.agregarChofer(matias);
        menu.gestorchofer.agregarChofer(valen);
        menu.gestorchofer.agregarChofer(lucas);
        menu.gestorchofer.agregarChofer(flor);       
        
        
    }
    
    /**
     * Precarga una lista de vehículos (colectivos y minibuses)
     * y los agrega al gestor de vehículos.
     */
    public static void rellenoDeListasVehiculos(){
        Vehiculo v1 = new Colectivo(true, "WSS866", 60);
        Vehiculo v2 = new Colectivo(false, "KPU895", 38);
        Vehiculo v3 = new Colectivo(true, "JPA789", 62);
        Vehiculo v4 = new Minibus(true, true, "FPE856", 20);
        Vehiculo v5 = new Minibus(true, false, "IJH865", 18);
        Vehiculo v6 = new Minibus(false, false, "DMU844", 16);
        menu.gestorvehiculos.agregarVehiculo(v1);
        menu.gestorvehiculos.agregarVehiculo(v2);
        menu.gestorvehiculos.agregarVehiculo(v3);
        menu.gestorvehiculos.agregarVehiculo(v4);
        menu.gestorvehiculos.agregarVehiculo(v5);
        menu.gestorvehiculos.agregarVehiculo(v6);
    }
    
     /**
     * Precarga viajes con fechas pasadas y futuras,
     * y los relaciona con choferes y vehículos válidos.
     * Agrega los datos a los gestores correspondientes.
     */
    public static void rellenoDeViajes() {
        Ciudad cOrigen = new Ciudad("Rosario", Provincia.SANTA_FE);
        Ciudad cDestino = new Ciudad("Buenos Aires", Provincia.BUENOS_AIRES);

        Colectivo colectivo1 = new Colectivo(true, "ABC123", 50);
        Colectivo v5 = new Colectivo(true, "def322", 50);
        

        Chofer chofer1 = new Chofer("12345", 12345678L, "Juan", "Perez");
        Chofer chofer2 = new Chofer("34567", 24567378L, "Roberto", "Gomez");
    
        CategoriaClase categoriaColectivo = new CategoriaClase(Categoria.COLECTIVO);

        ChoferCategoria choferCategoria = new ChoferCategoria(categoriaColectivo, "2026-12-31");

        chofer1.agregarCategoria(choferCategoria);
        chofer2.agregarCategoria(choferCategoria);

        // Creacion con fecha pasada (el contador suma porque es viaje realizado)
        Viaje viaje1 = new Viaje("2020-06-15", "08:00", "12:00", "V001", chofer1, cDestino, cOrigen, colectivo1);
        Viaje viaje2 = new Viaje("2021-06-15", "03:00", "19:00", "V002", chofer1, cDestino, cOrigen, colectivo1);
        Viaje viaje3 = new Viaje("2019-06-15", "03:00", "19:00", "717A", chofer2, cDestino, cOrigen,v5);
        
        chofer1.agregarViaje(viaje1);
        chofer1.agregarViaje(viaje2);
        chofer2.agregarViaje(viaje3);

        menu.gestorchofer.agregarChofer(chofer1);
        menu.gestorchofer.agregarChofer(chofer2);
        menu.gestorvehiculos.agregarVehiculo(colectivo1);
        menu.gestorvehiculos.agregarVehiculo(v5);
        menu.gestorviajes.agregarViaje(viaje1);
        menu.gestorviajes.agregarViaje(viaje2);
        menu.gestorviajes.agregarViaje(viaje3);
    }
}
