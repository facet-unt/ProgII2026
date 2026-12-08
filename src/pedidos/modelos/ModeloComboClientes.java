/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import javax.swing.DefaultComboBoxModel;
import usuarios.modelos.Cliente;
import usuarios.modelos.GestorUsuarios;
import usuarios.modelos.Usuario;

/**
 *
 * @author MARYPAZ
 */
public class ModeloComboClientes extends DefaultComboBoxModel {
    public ModeloComboClientes() {
        for(Usuario u : GestorUsuarios.instanciar().verUsuarios()) {
            if(u instanceof Cliente){
                this.addElement((Cliente)u);
            }
        }
    }
    
    public Cliente obtenerCliente() {
        return (Cliente)this.getSelectedItem();
    }
}
