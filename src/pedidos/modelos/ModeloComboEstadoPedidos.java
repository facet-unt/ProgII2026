/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import javax.swing.DefaultComboBoxModel;

/**
 *
 * @author tobias150
 */
public class ModeloComboEstadoPedidos extends DefaultComboBoxModel{
    public ModeloComboEstadoPedidos(){
        for(EstadoPedido e : EstadoPedido.values()){
            this.addElement(e);
        }
    }
}
