package Sistema.Taller.ClasesLogicas;


import Sistema.Taller.ClasesLogicas.Categoria;
import Sistema.Taller.ClasesLogicas.ChoferCategoria;
import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * La clase CategoriaClase representa una categoría de licencia específica con su tipo
 * y la lista de choferes que poseen esta categoría.
 * Permite gestionar las relaciones entre categorías de licencia
 * y los choferes que las poseen.
 *
 * @author matia
 */
public class CategoriaClase {
    private ArrayList<ChoferCategoria> categorias;
    private Categoria tipo;
    
    /**
     * Constructor parametrizado con todos los datos de la categoría.
     * 
     * @param categorias Lista de relaciones chofer-categoría
     * @param tipo Tipo de categoría de licencia
     */
    public CategoriaClase(ArrayList<ChoferCategoria> categorias, Categoria tipo) {
        this.categorias = categorias;
        this.tipo = tipo;
    }
    /**
     * Constructor que inicializa solo el tipo de categoría.
     * Crea una lista vacía para chofer-categoría.
     * 
     * @param tipo Tipo de categoría de licencia
     */
    public CategoriaClase(Categoria tipo){
        this.tipo=tipo;
    }
    /**
     * Constructor vacío.
     * Inicializa los atributos con valores por defecto y
     * crea una lista vacía para las categorías.
     */
    public CategoriaClase(){
        this.categorias = new ArrayList<ChoferCategoria>();
        this.tipo = null;
    }
    /**
     * Devuelve la lista de chofer-categoría.
     * @return Lista de tipo ChoferCategoria
     */
    public ArrayList<ChoferCategoria> getCategorias() {
        return categorias;
    }
    
    /**
     * Establece la lista de chofer-categoría.
     * @param categorias Lista de tipo ChoferCategoria
     */
    public void setCategorias(ArrayList<ChoferCategoria> categorias) {
        this.categorias = categorias;
    }
    
    /**
     * Devuelve el tipo de categoría de licencia.
     * @return Tipo de categoría de tipo Categoria
     */
    public Categoria getTipo() {
        return tipo;
    }
    
    /**
     * Establece el tipo de categoría de licencia.
     * @param tipo de tipo Categoria
     */
    public void setTipo(Categoria tipo) {
        this.tipo = tipo;
    }
    
    /**
     * Devuelve los datos de la categoría en formato texto.
     * @return String con los datos de CategoriaClase
     */
    @Override
    public String toString() {
            return "CategoriaClase{" + "categorias=" + categorias + ", tipo=" + tipo + '}';
    }
}
