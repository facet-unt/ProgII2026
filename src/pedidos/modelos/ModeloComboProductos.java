/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import javax.swing.DefaultComboBoxModel;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;
import productos.modelos.Estado;

/**
 *
 * @author Arebalo
 */
public class ModeloComboProductos extends DefaultComboBoxModel<Producto> {
    public ModeloComboProductos() {
        for (Producto p : GestorProductos.instanciar().menu()) {
            if (p.verEstado() == Estado.DISPONIBLE) {
                this.addElement(p);
            }
        }
    }

    public Producto obtenerProducto() {
        return (Producto) this.getSelectedItem();
    }

    public void seleccionarProducto(Producto producto) {
        this.setSelectedItem(producto);
    }
    
}
