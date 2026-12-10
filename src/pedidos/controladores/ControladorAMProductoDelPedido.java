/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMProductoDelPedido;
import pedidos.vistas.VentanaAMProductoDelPedido;
import java.awt.Dialog;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import productos.modelos.Producto;

/**
 *
 * @author lourdes
 */
public class ControladorAMProductoDelPedido implements IControladorAMProductoDelPedido {
    private ArrayList<Producto> productos;

    private VentanaAMProductoDelPedido ventana;

    public ControladorAMProductoDelPedido(Dialog parent,
            ArrayList<Producto> productos) {

        this.ventana = new VentanaAMProductoDelPedido(parent, true, this);
        this.ventana.cargarProductos(productos);
        this.ventana.setLocationRelativeTo(parent);
        this.ventana.setVisible(true);
        this.productos = productos;
    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {

    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        ventana.dispose();
    }
}
