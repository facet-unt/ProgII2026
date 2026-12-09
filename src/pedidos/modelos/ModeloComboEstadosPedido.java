/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import javax.swing.DefaultComboBoxModel;

/**
 * Modelo de combo que carga las constantes de {@link Estado} posibles de un
 * {@link Pedido}.
 *
 * @author foxeen
 */
public class ModeloComboEstadosPedido extends DefaultComboBoxModel {

    /**
     * Inicializa el combo cargando todos los valores de {@link Estado} de
     * pedido.
     */
    public ModeloComboEstadosPedido() {
        for (Estado e : Estado.values()) {
            this.addElement(e);
        }
    }

    /**
     * Devuelve el {@link Estado} de pedido seleccionado actualmente en el
     * combo.
     *
     * @return estado de pedido seleccionado
     */
    public Estado obtenerEstado() {
        return (Estado) this.getSelectedItem();
    }
}
