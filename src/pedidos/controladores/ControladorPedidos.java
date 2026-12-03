/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMPedido;
import interfaces.IControladorPedidos;
import interfaces.IGestorPedidos;
import java.awt.event.ActionEvent;
import javax.swing.JFrame;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.ModeloTablaPedidos;
import pedidos.vistas.VentanaPedidos;

/**
 *
 * @author foxeen
 */
public class ControladorPedidos implements IControladorPedidos{
    private final VentanaPedidos vista;
    private final IGestorPedidos gp = (IGestorPedidos) GestorPedidos.instanciar();
    
    public ControladorPedidos(JFrame ventanaPadre) {
        this.vista = new VentanaPedidos(ventanaPadre,this);
        this.iniciarVista();
    }

    
    public void iniciarVista(){
        vista.setTitle(TITULO_VENTANA);
        vista.asignarModeloTabla(new ModeloTablaPedidos());
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }
    @Override
    public void btnNuevoClic(ActionEvent evt) {
        IControladorAMPedido controladorAMPedido = new ControladorAMPedido(this.vista);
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
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
