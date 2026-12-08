/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.modelos;

import javax.swing.DefaultComboBoxModel;

/**
 *
 * @author MARYPAZ
 */
public class ModeloComboEstados extends DefaultComboBoxModel {
    /**
     * Crea una nueva instancia del modelo cargando todos los valores del enumerado Estado.
     */
    public ModeloComboEstados() {
        for(Estado e : Estado.values()) {
            this.addElement(e);
        }
    }
    
    /**
     * Devuelve el estado actualemente seleccionado en el desplegable.
     * @return el destado seleccionado o null si no hay selección.
     */
    public Estado obtenerEstado() {
        return (Estado)this.getSelectedItem();
    }
}
