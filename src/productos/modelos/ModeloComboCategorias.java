/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.modelos;

import javax.swing.DefaultComboBoxModel;

/**
 *
 * @author luis
 */
public class ModeloComboCategorias extends DefaultComboBoxModel {
    /**
     * Crea una nueva instancia del modelo cargando todos los valores del enumerado Categoría.
     */
    public ModeloComboCategorias() {
        for(Categoria c : Categoria.values()) {
            this.addElement(c);
        }
    }
    
    /**
     * Devuelve la categoría actualmente seleccionada en el desplegable.
     * @return la categoría seleccionada o null si no hay selección.
     */
    public Categoria obtenerCategoria() {
        return (Categoria)this.getSelectedItem();
    }
    
}
