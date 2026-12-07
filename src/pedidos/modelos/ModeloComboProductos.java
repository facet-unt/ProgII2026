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
 * @author 1
 */
public class ModeloComboProductos extends DefaultComboBoxModel{
    IGestorProductos gestor = GestorProductos.instanciar();
    
    public ModeloComboProductos() {
        for (Producto p: gestor.menu())
            this.addElement(p.verDescripcion());
    }
    
    
    
    public Producto obtenerProducto() {
        return (Producto)this.getSelectedItem();
    }
}
