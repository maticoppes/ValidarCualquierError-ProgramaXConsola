/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestores;

import Sistema.Taller.ClasesLogicas.Chofer;
import Sistema.Taller.ClasesLogicas.ChoferCategoria;
import java.util.ArrayList;
import java.util.Iterator;


/**
 * Gestor encargado de administrar los choferes y sus categorías en el sistema.
 * Permite realizar operaciones CRUD sobre choferes y categorías de choferes.
 * Mantiene dos colecciones separadas: una para choferes y otra para categorías.
 * Utiliza ArrayLists para almacenar los objetos correspondientes.
 * @author matia
 */
public class GestorChofer {
    private ArrayList<Chofer> choferes;
    private ArrayList<ChoferCategoria> categorias;
    
    /**
     * Constructor que inicializa las listas de choferes y categorías vacías.
     */
    public GestorChofer(){
        this.choferes=new ArrayList<>();
        this.categorias=new ArrayList<>();
    }
    
    /**
     * Devuelve la lista completa de choferes registrados en el sistema.
     * @return ArrayList de choferes
     */
    public ArrayList<Chofer> getChoferes() {
        return choferes;
    }
    
    /**
     * Establece la lista de choferes del sistema.
     * @param choferes ArrayList de choferes
     */
    public void setChoferes(ArrayList<Chofer> choferes) {
        this.choferes = choferes;
    }
    
    /**
     * Devuelve la lista completa de categorías de choferes.
     * @return ArrayList de categorías
     */
    public ArrayList<ChoferCategoria> getCategorias() {
        return categorias;
    }
    
    /**
     * Establece la lista de categorías de choferes.
     * @param categorias ArrayList de categorías
     */
    public void setCategorias(ArrayList<ChoferCategoria> categorias) {
        this.categorias = categorias;
    }
    
    /**
     * Agrega un nuevo chofer al sistema.
     * @param chofer Objeto de tipo Chofer a agregar
     */
    public void agregarChofer(Chofer chofer){
        choferes.add(chofer);
    }
    
    /**
     * Agrega una nueva categoría de chofer al sistema.
     * @param categoria Objeto de tipo ChoferCategoria a agregar
     */
    public void agregarCategoria(ChoferCategoria categoria){
        categorias.add(categoria);
    }
    
    /**
     * Elimina una categoría específica del sistema.
     * Utiliza un Iterator para evitar problemas de concurrencia.
     * @param categoria Objeto ChoferCategoria a eliminar
     */
    public void eliminarCategoria(ChoferCategoria categoria){
        Iterator<ChoferCategoria> it = categorias.iterator();
        while(it.hasNext()){
            ChoferCategoria C = it.next();
            if(C==categoria){
                it.remove();
            }
        }
    }
    
    /**
     * Elimina un chofer específico del sistema.
     * Utiliza un Iterator para evitar problemas de concurrencia.
     * @param chofer Objeto Chofer a eliminar
     */
    public void eliminarChofer(Chofer chofer){
        Iterator<Chofer> it = choferes.iterator();
        while(it.hasNext()){
            Chofer f = it.next();
            if(f==chofer){
                it.remove();
            }
        }
    }
    
    /**
     * Elimina un chofer del sistema basándose en su número de DNI.
     * Utiliza un Iterator para evitar problemas de concurrencia.
     * @param dni Número de documento del chofer a eliminar
     */
    public void eliminarChoferPorDni(long dni){
        Iterator<Chofer> it= choferes.iterator();
        while (it.hasNext()){
            Chofer f = it.next();
            if(dni ==f.getDni()){
                it.remove();
            }
        }
    }
    
    /**
     * Busca y retorna un chofer específico basado en su número de DNI.
     * @param dni Número de documento del chofer buscado
     * @return Objeto Chofer si se encuentra, null si no existe
     */
    public Chofer retornarChoferPorDni(long dni){
        for (Chofer c : choferes) {
            if (c.getDni() == dni) {
                return c;
            }
        }
        return null;  // ← esto es lo correcto
    }
    
    /**
     * Devuelve una representación en texto del gestor con sus datos.
     * @return String con información del gestor
     */
    @Override
    public String toString() {
        return "GestorChofer{" + "choferes=" + choferes + ", categorias=" + categorias + '}';
    }
}
