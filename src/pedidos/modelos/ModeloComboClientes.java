/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import interfaces.IGestorPedidos;
import interfaces.IGestorUsuarios;
import javax.swing.DefaultComboBoxModel;
import usuarios.modelos.Cliente;
import usuarios.modelos.GestorUsuarios;
import usuarios.modelos.Usuario;

/**
 *
 * @author tobias150
 */
public class ModeloComboClientes extends DefaultComboBoxModel{
    private IGestorUsuarios gu = GestorUsuarios.instanciar();
    
    //Constructo de clase, que cargara los elementos de usuarios dentro del JComboBox en ventanaAMPedidos
    public ModeloComboClientes(){
        for(Usuario u : gu.verUsuarios()){
            if(u instanceof Cliente){
                this.addElement(u);
            }
        }
    }
}
