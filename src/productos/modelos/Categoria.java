/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package productos.modelos;

/**
 *
 * @author lourdes
 */
public enum Categoria {
    ENTRADA("entrada"), PLATO_PRINCIPAL("plato principal"), POSTRE("postre");

    private final String descripcion;

    //====================================
    //      Métodos de Categoria
    //====================================
    @Override
    public String toString() {
        return descripcion;
    }
    //====================================
    //      Constructor de Categoria
    //====================================

    Categoria(String descripcion) {
        this.descripcion = descripcion;

    }

    public static Categoria desdeDescripcion(String descripcion) {
        for (Categoria categoria : Categoria.values()) {
            if (categoria.descripcion.equals(descripcion)) {
                return categoria;
            }
        }
        return null;
    }
}
