package productos.modelos;

/**
 *
 * @author estudiante
 */
public class Producto implements Comparable<Producto>{  
    private int codigo;
    private String descripcion;
    private Categoria categoria;
    private Estado estado;
    private float precio;
    
    //====================================================================================
    //                            Constructor Producto
    //====================================================================================    
        public Producto(int codigo, String descripcion,Categoria categoria, Estado estado, float precio) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.estado = estado;
        this.precio = precio;
    }

    
    
    //====================================================================================
    //                            Getters Y Setters
    //====================================================================================

    public int verCodigo() {
        return codigo;
    }

    public String verDescripcion() {
        return descripcion;
    }

    public Categoria verCategoria() {
        return categoria;
    }

    public Estado verEstado() {
        return estado;
    }

    public float verPrecio() {
        return precio;
    }

    public void asignarCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void asignarDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Estado getEstado() {
        return estado;
    }

    public void asignarEstado(Estado estado) {
        this.estado = estado;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
   

    
    public void asignarPrecio(float precio) {
        this.precio = precio;
    }
    //====================================================================================
    //                            Metodo mostrar
    //====================================================================================       
    
    public void mostrar() {        
        System.out.println("Producto " + codigo + " " + (this.descripcion != null ? this.descripcion : "-"));
        System.out.print("Categoria: " + (this.categoria != null ? this.categoria :"-"));
        System.out.print("  Estado: " + (this.estado != null ? this.estado : "-"));
        System.out.print("  Precio: " + this.precio);
        System.out.println("\n");
    }

    //====================================================================================
    //                            Equals y hashCode
    //====================================================================================     
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 97 * hash + this.codigo;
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
    //====================================================================================
    //                            ToString
    //====================================================================================     
    @Override
    public String toString(){
        return  "[1]" + descripcion + "\t" +     precio;
    }
    
    @Override
    public int compareTo(Producto o){
        return this.descripcion.compareToIgnoreCase(o.descripcion);
    }
    
}
