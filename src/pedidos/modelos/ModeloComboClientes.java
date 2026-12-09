/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import interfaces.IGestorUsuarios;
import javax.swing.DefaultComboBoxModel;
import usuarios.modelos.Cliente;
import usuarios.modelos.GestorUsuarios;
import usuarios.modelos.Usuario;

/**
 *
 * @author Usuario
 */
public class ModeloComboClientes extends DefaultComboBoxModel{
    public ModeloComboClientes() {
        IGestorUsuarios gu = GestorUsuarios.instanciar();
        for (Usuario u : gu.verUsuarios()) {
            if (u instanceof Cliente cliente) {
                this.addElement(cliente);
            }
        }
    }
    
    public Cliente obtenerCliente() {
        return (Cliente) this.getSelectedItem();
    }
    
}
