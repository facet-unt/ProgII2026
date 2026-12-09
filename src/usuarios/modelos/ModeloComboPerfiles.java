/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.modelos;

import javax.swing.DefaultComboBoxModel;

/**
 * Modelo de combo que carga los valores de {@link Perfil} disponibles para la
 * creación de usuarios.
 *
 * @author foxeen
 */
public class ModeloComboPerfiles extends DefaultComboBoxModel {

    /**
     * Inicializa el combo cargando todos los valores de {@link Perfil}.
     */
    public ModeloComboPerfiles() {
        for (Perfil p : Perfil.values()) {
            this.addElement(p);
        }
    }

    /**
     * Devuelve el {@link Perfil} seleccionado actualmente en el combo.
     *
     * @return perfil seleccionado
     */
    public Perfil obtenerPerfil() {
        return (Perfil) this.getSelectedItem();
    }
}
