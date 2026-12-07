/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMProductoDelPedido;
import interfaces.IGestorPedidos;
import java.awt.event.ActionEvent;
import pedidos.modelos.GestorPedidos;
import pedidos.vistas.VentanaAMPedido;
import pedidos.vistas.VentanaAMProductoDelPedido;

/**
 *
 * @author 1
 */
public class ControladorAMProductoDelPedido implements IControladorAMProductoDelPedido {
   
    
    private IGestorPedidos gestor;
    private VentanaAMProductoDelPedido vista;
    
    public ControladorAMProductoDelPedido(VentanaAMPedido ventana) {
        this.gestor = GestorPedidos.instanciar();
        this.vista = new VentanaAMProductoDelPedido(ventana, this);
    }

    public void mostrar(){
        vista.setVisible(true);
    }
    @Override
    public void btnAceptarClic(ActionEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        
    }
    
}
