/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import java.util.List;
import javax.swing.DefaultComboBoxModel;
import usuarios.modelos.Cliente;
import usuarios.modelos.Usuario;

/**
 *
 * @author user
 */
public class ModeloComboClientes extends DefaultComboBoxModel<Cliente> {

    public ModeloComboClientes(List<Usuario> usuarios) {
        if (usuarios != null) {
            for (Usuario u : usuarios) {
                if (u instanceof Cliente) {
                    this.addElement((Cliente) u);
                }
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
