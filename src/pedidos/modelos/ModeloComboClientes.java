/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import javax.swing.DefaultComboBoxModel;
import usuarios.modelos.Cliente;

/**
 *
 * @author 1
 */
public class ModeloComboClientes extends DefaultComboBoxModel {
    
    
    public ModeloComboClientes() {
    }
    
    
    
    public Cliente obtenerCliente() {
        return (Cliente)this.getSelectedItem();
    }
}
