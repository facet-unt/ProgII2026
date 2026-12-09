/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.modelos;

import javax.swing.DefaultComboBoxModel;

/**
 * Modelo de combo que carga las constantes de {@link Estado} disponibles para
 * los productos.
 *
 * @author homep
 */
public class ModeloComboEstados extends DefaultComboBoxModel {

    /**
     * Inicializa el combo cargando todos los valores de {@link Estado}.
     */
    public ModeloComboEstados() {
        for (Estado e : Estado.values()) {
            this.addElement(e);
        }
    }

    /**
     * Devuelve el {@link Estado} seleccionado actualmente en el combo.
     *
     * @return estado seleccionado
     */
    public Estado obtenerEstado() {
        return (Estado) this.getSelectedItem();
    }
}
