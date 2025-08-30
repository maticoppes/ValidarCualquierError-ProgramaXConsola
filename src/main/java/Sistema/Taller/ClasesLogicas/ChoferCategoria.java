/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistema.Taller.ClasesLogicas;

/**
 ** La clase cohofer categoria representa la relación entre un chofer y una categoría de licencia específica,
 * incluyendo la fecha de vencimiento de dicha categoría.
 * Permite gestionar las diferentes categorías de licencia que posee un chofer
 * y sus respectivas fechas de vencimiento.
 * @author matia
 */
public class ChoferCategoria {
    private Chofer chofer;
    private CategoriaClase categoria;
    private String fechaVencimiento;
     /**
     * Constructor parametrizado con todos los datos de la relación chofer-categoría.
     * 
     * @param chofer Chofer al que pertenece la categoría
     * @param categoria Categoría de licencia del chofer
     * @param fechaVencimiento Fecha de vencimiento de la categoría
     */
    public ChoferCategoria(Chofer chofer, CategoriaClase categoria, String fechaVencimiento) {
        this.chofer = chofer;
        this.categoria = categoria;
        this.fechaVencimiento = fechaVencimiento;
    }
    /**
     * Constructor que inicializa categoría y fecha de vencimiento.
     * El chofer queda sin asignar.
     * 
     * @param cate Categoría de licencia
     * @param fechaVe Fecha de vencimiento
     */
    public ChoferCategoria(CategoriaClase cate,String fechaVe){
        this.categoria=cate;
        this.fechaVencimiento=fechaVe;
    }
     /**
     * Constructor vacío.
     * Inicializa todos los atributos con valores nulos o por defecto.
     */
    public ChoferCategoria() {
        this.chofer = null;
        this.categoria = null;
        this.fechaVencimiento = "";
    }
    
    /**
     * Devuelve el chofer asociado a esta categoría.
     * @return Chofer de tipo Chofer
     */
    public Chofer getChofer() {
        return chofer;
    }
    
    /**
     * Establece el chofer asociado a esta categoría.
     * @param chofer de tipo Chofer
     */
    public void setChofer(Chofer chofer) {
        this.chofer = chofer;
    }
    
    /**
     * Devuelve la categoría de licencia.
     * @return Categoría de tipo CategoriaClase
     */
    public CategoriaClase getCategoria() {
        return categoria;
    }
    
    /**
     * Establece la categoría de licencia.
     * @param categoria de tipo CategoriaClase
     */
    public void setCategoria(CategoriaClase categoria) {
        this.categoria = categoria;
    }
    
    /**
     * Devuelve la fecha de vencimiento de la categoría.
     * @return Fecha de vencimiento de tipo String
     */
    public String getFechaVencimiento() {
        return fechaVencimiento;
    }
    
    /**
     * Establece la fecha de vencimiento de la categoría.
     * @param fechaVencimiento de tipo String
     */
    public void setFechaVencimiento(String fechaVencimiento) {
        //Ver que onda las fechas, que no sea negativo ni que se haya pasado
        this.fechaVencimiento = fechaVencimiento;
    }
    
    /**
     * Devuelve los datos de la relación chofer-categoría en formato texto.
     * @return String con los datos de ChoferCategoria
     */
    @Override
    public String toString() {
        return "ChoferCategoria{" + "chofer=" + chofer + ", categoria=" + categoria + ", fechaVencimiento=" + fechaVencimiento + '}';
    }   
}
