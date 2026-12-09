package productos.modelos;

/**
 * Representa las categorías disponibles para los productos del menú.
 *
 * @author foxeen
 */
public enum Categoria {

    /**
     * Categoría correspondiente a la entrada.
     */
    ENTRADA("Entrada"),
    /**
     * Categoría correspondiente al plato principal.
     */
    PLATO_PRINCIPAL("Plato principal"),
    /**
     * Categoría correspondiente al postre.
     */
    POSTRE("Postre");

    /**
     * Descripcion de la categoría.
     */
    private final String descripcion;

    /**
     * Constructor de Categoria
     * <p>
     * Inicializa la constante del enum con su descripción asociada.
     *
     * @param descripcion nombre legible de la categoría (ej. "entrada", "plato
     * principal", "postre")
     */
    Categoria(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Busca la constante de {@link Categoria} cuya descripción coincide con el
     * texto indicado, ignorando mayúsculas, minúsculas y espacios en los
     * extremos.
     *
     * @param s texto que representa una categoría
     * @return constante de {@link Categoria} correspondiente, o {@code null} si
     * no existe coincidencia
     */
    public static Categoria esValido(String s) {
        if (s == null) {
            return null;
        }
        for (Categoria c : Categoria.values()) {
            if (c.toString().equalsIgnoreCase(s.trim())) {
                return c;
            }
        }
        return null;
    }

    /**
     * Obtiene la descripción de la categoría.
     *
     * @return texto asociado a la categoría
     */
    @Override
    public String toString() {
        return descripcion;
    }

}
