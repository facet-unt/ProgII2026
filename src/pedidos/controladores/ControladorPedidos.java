/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorPedidos;
import interfaces.IGestorPedidos;
import java.awt.event.ActionEvent;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.ModeloTablaPedidos;
import pedidos.vistas.VentanaPedidos;
import principal.vistas.VentanaPrincipal;

/**
 *
 * @author LUCRECIA
 */
public class ControladorPedidos implements IControladorPedidos{
    IGestorPedidos gp = GestorPedidos.instanciar();
    VentanaPedidos ventana;
    ModeloTablaPedidos tabla = new ModeloTablaPedidos(gp);

    public ControladorPedidos(VentanaPrincipal ventanaPadre) {
        ventana = new VentanaPedidos(ventanaPadre, this);
        ventana.asignarModeloTabla(tabla);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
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
        ventana.dispose();
    }
    
    
    
}
