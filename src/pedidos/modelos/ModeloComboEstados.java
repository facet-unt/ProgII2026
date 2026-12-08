/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import javax.swing.DefaultComboBoxModel;

/**
 *
 * @author MARYPAZ
 */
public class ModeloComboEstados extends DefaultComboBoxModel {
    /**
     * Crea una nueva instancia del modelo cargando todos los valores de la enumeración Estado.
     */
    public ModeloComboEstados() {
        for(Estado e : Estado.values()) {
            this.addElement(e);
        }
    }
    
    /**
     * Devuelve el estado actualmente seleccionado en el desplegable.
     * @return el estado seleccionado o null si no hay selección.
     */
    public Estado obtenerEstado() {
        return (Estado)this.getSelectedItem();
    }
}
