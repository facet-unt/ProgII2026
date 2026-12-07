/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMPedido;
import interfaces.IGestorPedidos;
import interfaces.IGestorUsuarios;
import java.awt.event.ActionEvent;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.Pedido;
import pedidos.vistas.VentanaAMPedido;
import pedidos.vistas.VentanaPedidos;
import usuarios.modelos.GestorUsuarios;

/**
 *
 * @author 1
 */
public class ControladorAMPedido implements IControladorAMPedido {

    private IGestorPedidos gestor;
    private IGestorUsuarios gu;
    private VentanaAMPedido vista;
    
    public ControladorAMPedido(VentanaPedidos ventana) {
        this.gestor = GestorPedidos.instanciar();
        this.gu = GestorUsuarios.instanciar();
        this.vista = new VentanaAMPedido(ventana, this);
    }

    public void mostrar(){
        vista.cargarClientes(gu.verClientes());
        vista.setVisible(true);
    }
    
    public void mostrarMod(Pedido p){
        vista.modificarPedido(p);
        vista.cargarClientes(gu.verClientes());
        vista.setVisible(true);
    } 
    
    @Override
    public void btnAgregarClic(ActionEvent evt) {
        ControladorAMProductoDelPedido controladorAMProductoDelPedido = new ControladorAMProductoDelPedido(vista);
        controladorAMProductoDelPedido.mostrar();
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void btnQuitarClic(ActionEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        vista.dispose();
    }
    
}
