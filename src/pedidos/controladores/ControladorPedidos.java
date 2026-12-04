/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorPedidos;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import pedidos.modelos.ModeloTablaPedidos;
import pedidos.vistas.VentanaPedidos;

/**
 *
 * @author tobias150
 */
public class ControladorPedidos implements IControladorPedidos{
    private VentanaPedidos ventana;
    
    public ControladorPedidos(Frame ventanaPadre){
        this.ventana = new VentanaPedidos(ventanaPadre, this);
        this.ventana.setLocationRelativeTo(null);
        this.ventana.asignarModeloTablaPedidos(new ModeloTablaPedidos());
        this.ventana.setTitle(TITULO_VENTANA);
        this.ventana.setVisible(true);
    }
    
    @Override
    public void btnNuevoClic(ActionEvent evt) {
        new ControladorAMPedido(this.ventana);
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }
    
}
