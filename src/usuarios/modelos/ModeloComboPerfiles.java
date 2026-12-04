/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.modelos;

import javax.swing.DefaultComboBoxModel;

/**
 *
 * @author Arebalo
 */
public class ModeloComboPerfiles extends DefaultComboBoxModel<Perfil>{
    public ModeloComboPerfiles() {
        for (Perfil p : Perfil.values()) {
            this.addElement(p);
        }
    }

    public Perfil obtenerPerfil() {
        return (Perfil) this.getSelectedItem();
    }

    public void seleccionarPerfil(Perfil perfil) {
        this.setSelectedItem(perfil);
    }
}
