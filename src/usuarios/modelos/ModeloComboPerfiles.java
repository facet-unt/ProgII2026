/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.modelos;

import javax.swing.DefaultComboBoxModel;

/**
 *
 * @author LUCRECIA
 */
public class ModeloComboPerfiles extends DefaultComboBoxModel{
    /**
     * Crea una nueva instancia del modelo cargando todos los valores
     * del enumerado perfil.
     */
    public ModeloComboPerfiles() {
        for(Perfil perfil : Perfil.values()) {
            this.addElement(perfil);
        }
    }
    
    /**
     * Devuelve el perfil actualmente seleccionado en el desplegable.
     * @return el perfil seleccionado, o null si no hay selección.
     */
    public Perfil obtenerEstado() {
        return (Perfil)this.getSelectedItem();
    }
}
