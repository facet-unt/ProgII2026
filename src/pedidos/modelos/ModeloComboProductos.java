/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import interfaces.IGestorProductos;
import javax.swing.DefaultComboBoxModel;
import productos.modelos.Estado;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;

/**
 *
 * @author tobias150
 */
public class ModeloComboProductos extends DefaultComboBoxModel{
    private IGestorProductos gp = GestorProductos.instanciar();
    
    //Constructor de clase, cargara en el JComboBox de ventanaAMPRoductoDelPedido para cargar productos Disponibles
    public ModeloComboProductos(){
        for(Producto p : gp.menu()){
            if(p.verEstado() == Estado.DISPONIBLE){
                this.addElement(p);
            }
        }
    }
}
