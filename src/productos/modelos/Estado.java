package productos.modelos;

/**
 * Representa los estados de un producto en el sistema.
 *
 * @author foxeen
 */
public enum Estado {

    /**
     * Indica que el producto se encuentra en stock y apto para la venta.
     */
    DISPONIBLE("Disponible"),
    /**
     * Indica que el producto no puede ser solicitado temporal o
     * definitivamente.
     */
    NO_DISPONIBLE("No disponible");

    /**
     * Descripción del estado.
     */
    private final String descripcion;

    //=========================================
    //    Constructor de Estado del Producto
    //=========================================
    /**
     * Constructor de Estado
     * <p>
     * Inicializa la constante del enum con su descripción asociada.
     *
     * @param descripcion nombre legible del estado (ej. "disponible", "no
     * disponible")
     */
    Estado(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Obtiene la descripción del estado.
     *
     * @return texto asociado al estado del Producto
     */
    @Override
    public String toString() {
        return descripcion;
    }

    /**
     * Busca la constante de {@link Estado} cuya descripción coincide con el
     * texto indicado, ignorando mayúsculas, minúsculas y espacios en los
     * extremos.
     *
     * @param s texto que representa un estado de producto
     * @return constante de {@link Estado} correspondiente, o {@code null} si no
     * existe coincidencia
     */
    public static Estado esValido(String s) {
        if (s == null) {
            return null;
        }
        for (Estado e : Estado.values()) {
            if (e.toString().equalsIgnoreCase(s.trim())) {
                return e;
            }
        }
        return null;
    }
}
