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
 * @author Arebalo
 */
public class ModeloComboClientes extends DefaultComboBoxModel<Cliente>{
    public ModeloComboClientes() {
        for (Usuario u : GestorUsuarios.instanciar().verUsuarios()) {
            if (u instanceof Cliente) {
                this.addElement((Cliente) u);
            }
        }
    }

    public Cliente obtenerCliente() {
        return (Cliente) this.getSelectedItem();
    }

    public void seleccionarCliente(Cliente cliente) {
        this.setSelectedItem(cliente);
    }
    
}
