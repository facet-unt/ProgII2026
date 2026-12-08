/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import javax.swing.DefaultComboBoxModel;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;

/**
 *
 * @author MARYPAZ
 */

public class ModeloComboProductos extends DefaultComboBoxModel {
    /**
     * Crea una nueva instancia del modelo cargando los productos del menú desde el gestor de productos.
     */
    public ModeloComboProductos() {
        for(Producto p : GestorProductos.instanciar().menu()) {
            this.addElement(p);
        }
    }
    
    /**
     * Devuelve el producto actualmente seleccionado en el desplegable.
     * @return el producto seleccionado o null si no hay selección.
     */
    public Producto obtenerProducto() {
        return (Producto)this.getSelectedItem();
    }
}
