/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMPedido;
import java.awt.Dialog;
import java.awt.event.ActionEvent;
import pedidos.modelos.ModeloComboEstadoPedidos;
import pedidos.vistas.VentanaAMPedidos;

/**
 *
 * @author tobias150
 */
public class ControladorAMPedido implements IControladorAMPedido{
    private VentanaAMPedidos ventana;
    
    public ControladorAMPedido(Dialog ventanaPadre){
        this.ventana = new VentanaAMPedidos(ventanaPadre, this);
        this.ventana.setLocationRelativeTo(null);
        this.ventana.asignarModeloComboEstado(new ModeloComboEstadoPedidos());
        this.ventana.setTitle(TITULO_NUEVO);
        this.ventana.setVisible(true);
    }
    
    
    @Override
    public void btnAgregarClic(ActionEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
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
        this.ventana.dispose();
    }
    
}
