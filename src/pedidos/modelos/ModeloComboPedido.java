/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import javax.swing.DefaultComboBoxModel;
import usuarios.modelos.Cliente;

/**
 *
 * @author tinytuber2
 */
public class ModeloComboPedido extends DefaultComboBoxModel{
        
    public ModeloComboPedido() {
        for(Pedido p: GestorPedidos.instanciar().verPedidos()) {
            this.addElement(p.verCliente());
        }
    }
    
    public Cliente obtenerCategoria() {
        return (Cliente)this.getSelectedItem();
    }
    
}
