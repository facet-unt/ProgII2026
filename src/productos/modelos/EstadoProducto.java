package productos.modelos;

/**
 *
 * @author Arebalo
 */
public enum EstadoProducto {
    DISPONIBLE("Disponible"),
    NO_DISPONIBLE("No Disponible");
    
    private String valor;

    private EstadoProducto(String valor) {
        this.valor = valor;
    }
    
    @Override
    public String toString(){
        return this.valor;
    }
}
