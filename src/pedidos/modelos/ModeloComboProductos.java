/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;

/**
 *
 * @author ramir
 */
public class ModeloComboProductos extends DefaultComboBoxModel<Producto>{
    public ModeloComboProductos() {
        for (Producto p : GestorProductos.instanciar().verProductosDisponibles()) {
            this.addElement(p);
        }
    }

    public Producto obtenerProducto() {
        return (Producto) this.getSelectedItem();
    }
}
