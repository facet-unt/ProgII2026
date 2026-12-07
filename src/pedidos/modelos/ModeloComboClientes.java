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
 * @author 1
 */
public class ModeloComboClientes extends DefaultComboBoxModel {
    IGestorUsuarios gestor = GestorUsuarios.instanciar();
    
    public ModeloComboClientes() {
        for (Usuario u : gestor.verClientes())
            this.addElement(u.toString());
    }
    
    
    
    public Cliente obtenerCliente() {
        return (Cliente)this.getSelectedItem();
    }
}
