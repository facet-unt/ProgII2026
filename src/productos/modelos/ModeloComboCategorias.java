/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.modelos;

import javax.swing.DefaultComboBoxModel;

/**
 * Modelo de combo que carga las constantes de {@link Categoria} disponibles
 * para los productos.
 *
 * @author homep
 */
public class ModeloComboCategorias extends DefaultComboBoxModel {

    /**
     * Inicializa el combo cargando todos los valores de {@link Categoria}.
     */
    public ModeloComboCategorias() {
        for (Categoria c : Categoria.values()) {
            this.addElement(c);
        }
    }

    /**
     * Devuelve la {@link Categoria} seleccionada actualmente en el combo.
     *
     * @return categoría seleccionada
     */
    public Categoria obtenerCategoria() {
        return (Categoria) this.getSelectedItem();
    }

}
