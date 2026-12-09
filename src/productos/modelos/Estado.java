package productos.modelos;

/**
 *
 * @author foxeen
 */
public enum Estado {
    DISPONIBLE("disponible"),NO_DISPONIBLE("no disponible");
    
    private final String descripcion;
    
    
    //====================================
    //      Metodos de Estado
    //====================================
    
@Override
    public String toString(){
        return descripcion;
    }
    //====================================
    //      Constructor de Estado
    //====================================
    
    Estado(String descripcion){
        this.descripcion = descripcion;
    }
}

