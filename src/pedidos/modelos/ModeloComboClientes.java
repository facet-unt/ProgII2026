/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import interfaces.IGestorPedidos;
import javax.swing.DefaultComboBoxModel;

/**
 *
 * @author tobias150
 */
public class ModeloComboClientes extends DefaultComboBoxModel{
    private IGestorPedidos gp = GestorPedidos.instanciar();
    
    public ModeloComboClientes(){
        for(Pedido p : gp.verPedidos()){
            this.addElement(p.verCliente());
        }
    }
}
