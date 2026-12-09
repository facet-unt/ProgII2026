package productos.modelos;

/**
 *
 * @author Arebalo
 */
public enum Categoria { 
    ENTRADA("Entrada"),
    PLATO_PRINCIPAL("Plato Principal"),
    POSTRE("Postre");
    
    private String valor;

    private Categoria(String valor) {
        this.valor = valor;
    }
    
    @Override
    public String toString(){
        return this.valor;
    }
    
}
