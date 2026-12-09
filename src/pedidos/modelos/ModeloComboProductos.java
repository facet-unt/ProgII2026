/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import interfaces.IGestorProductos;
import javax.swing.DefaultComboBoxModel;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;

/**
 *
 * @author Usuario
 */
public class ModeloComboProductos extends DefaultComboBoxModel{
    public ModeloComboProductos() {
        IGestorProductos gp = GestorProductos.instanciar();
        for (Producto p : gp.menu()) {
            if (p.verEstado() == productos.modelos.Estado.DISPONIBLE) {
                this.addElement(p);
            }
        }
    }

    public Producto obtenerProducto() {
        return (Producto) this.getSelectedItem();
    }
    
}
