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
    public ModeloComboPerfiles() {
        for(Perfil perfil : Perfil.values()) {
            this.addElement(perfil);
        }
    }
    
    public Perfil obtenerEstado() {
        return (Perfil)this.getSelectedItem();
    }
}
