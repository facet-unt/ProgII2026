package pedidos.modelos;

/**
 *
 * @author Arebalo
 */
public enum EstadoPedido {
    CREADO("Creado"),
    PROCESANDO("Procesando"),
    ENTREGADO("Entregado");
    
    private String valor;

    private EstadoPedido(String valor) {
        this.valor = valor;
    }
    
     @Override
     public String toString(){
         return this.valor;
     }
    
}
