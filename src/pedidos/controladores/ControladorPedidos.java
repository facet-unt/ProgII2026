/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorPedidos;
import java.awt.event.ActionEvent;
import pedidos.vistas.VentanaPedidos;

/**
 *
 * @author lourdes
 */

public class ControladorPedidos implements IControladorPedidos {

    private VentanaPedidos ventana;

    public ControladorPedidos(java.awt.Frame parent) {
        this.ventana = new VentanaPedidos(parent, true, this);
        this.ventana.setLocationRelativeTo(parent);
        this.ventana.setVisible(true);

    }

    @Override
    public void btnNuevoClic(ActionEvent evt) {

        new ControladorAMPedido(ventana);

    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
    }
}
