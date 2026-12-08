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
    public ModeloComboProductos() {
        for(Producto p : GestorProductos.instanciar().menu()) {
            this.addElement(p);
        }
    }
    
    public Producto obtenerProducto() {
        return (Producto)this.getSelectedItem();
    }
}
