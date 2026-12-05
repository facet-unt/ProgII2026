/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorPedidos;
import interfaces.IGestorPedidos;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import pedidos.modelos.GestorPedidos;
import pedidos.vistas.VentanaPedidos;

/**
 *
 * @author estudiante
 */
public class ControladorPedidos implements IControladorPedidos{
    private VentanaPedidos ventana;
    private IGestorPedidos gestor;

    public ControladorPedidos(Frame ventanaPadre) {
        IGestorPedidos gestor = GestorPedidos.instanciar();
        ventana = new VentanaPedidos(ventanaPadre, true);
        ventana.asignarControlador(this);
        this.ventana.setLocationRelativeTo(null);
        this.ventana.setVisible(true);
        this.ventana.setResizable(false);
    }

    @Override
    public void btnNuevoClic(ActionEvent evt) {
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }
    
    
}
