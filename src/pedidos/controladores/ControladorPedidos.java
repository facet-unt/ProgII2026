/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorPedidos;
import interfaces.IGestorPedidos;
import java.awt.event.ActionEvent;
import pedidos.modelos.GestorPedidos;
import pedidos.vistas.VentanaPedidos;
import principal.vistas.VentanaPrincipal;

/**
 *
 * @author 1
 */
public class ControladorPedidos implements IControladorPedidos {

    private IGestorPedidos gestor;
    private VentanaPedidos vista;
    
    public ControladorPedidos(VentanaPrincipal ventana) {
        this.gestor = GestorPedidos.instanciar();
        this.vista = new VentanaPedidos(ventana, this);
    }

    public void mostrar(){
        vista.setVisible(true);
    }
    @Override
    public void btnNuevoClic(ActionEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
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
