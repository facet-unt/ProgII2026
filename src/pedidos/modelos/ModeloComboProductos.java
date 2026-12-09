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
 * Modelo de combo que carga los {@link productos.modelos.Producto productos}
 * disponibles del menú para agregar a un pedido.
 *
 * @author foxeen
 */
public class ModeloComboProductos extends DefaultComboBoxModel {

    /**
     * Inicializa el combo cargando los {@link Producto productos} disponibles
     * del menú.
     */
    public ModeloComboProductos() {
        IGestorProductos gp = GestorProductos.instanciar();
        for (Producto p : gp.menu()) {
            if (p.verEstado() == productos.modelos.Estado.DISPONIBLE) {
                this.addElement(p);
            }
        }
    }

    /**
     * Devuelve el {@link Producto} seleccionado actualmente en el combo.
     *
     * @return producto seleccionado
     */
    public Producto obtenerProducto() {
        return (Producto) this.getSelectedItem();
    }
}
