/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.modelos;

/**
 *
 * @author estudiante
 */
public class Producto implements Comparable<Producto>{
    private int codigo;
    private String descripcion;
    private float precio;
    
    //Relacion:Un producto tiene una categoria y un estado.
    private Categoria categoria;
    private Estado estado;

    /**
     * Cosntructor Producto
     * @param codigo
     * @param descripcion
     * @param precio
     * @param categoria
     * @param estado 
     */
    public Producto(int codigo, String descripcion, float precio,Categoria categoria, Estado estado) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.estado = estado;
        this.precio = precio;
    }
    
    public void mostrar() {        
        System.out.println("Producto "+verCodigo()+" "+verDescripcion());
        System.out.println("Categoria: "+verCategoria()+" Estado: "+verEstado()+" Precio: "+verPrecio());
    }
    
    //<editor-fold defaultstate="collapsed" desc="Metodos 'ver/mostrar'">
    public int verCodigo() {
        return codigo;
    }
    public void asignarCodigo(int codigo) {
        this.codigo = codigo;
    }
    
    
    public String verDescripcion() {
        return descripcion;
    }
    public void asignarDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    
    public float verPrecio() {
        return precio;
    }
        public void asignarPrecio(float precio) {
        this.precio = precio;
    }
    
        
    public Categoria verCategoria() {
        return categoria;
    }
    public void asignarCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
    
    
    public Estado verEstado() {
        return estado;
    }
    public void asignarEstado(Estado estado) {
        this.estado = estado;
    }
    //</editor-fold>
    
    @Override
    public String toString(){
        return "Producto: " + descripcion;
    }

    @Override
    public int compareTo(Producto o) {
        if (this.descripcion == null && o.verDescripcion() == null) {
        return 0; //Si ambos productos tienen descripción null, los considera iguales en cuanto a descripcion
        }
        if (this.descripcion == null) {
        return -1; //Si el producto actual (this) tiene null y el otro (o) si tiene texto, devuelve -1. Es decir, pone los null primero
        }
        if (o.verDescripcion() == null) {
        return 1; //Si el otro producto (o) tiene null y el actual (this) si tiene texto, devuelve 1 (o sea el null queda antes)
        }
        return this.descripcion.compareToIgnoreCase(o.verDescripcion()); //Cuando ninguno de los dos es null ahi compara las descripciones
    }

    //<editor-fold defaultstate="collapsed" desc="Metodos 'equals' y 'hashCode'">
    @Override
    public int hashCode() {
        int hash = 3;
        hash = 23 * hash + this.codigo;
        return hash;
    }
    
    @Override    
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Producto other = (Producto) obj;
        return this.codigo == other.codigo;
    }
    //</editor-fold>
    
}
