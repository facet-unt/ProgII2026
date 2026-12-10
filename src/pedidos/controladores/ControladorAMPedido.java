/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMPedido;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import pedidos.modelos.ProductoDelPedido;
import pedidos.vistas.VentanaAMPedido;
import interfaces.IGestorProductos;
import productos.modelos.Producto;
import productos.modelos.GestorProductos;

/**
 *
 * @author lourdes
 */
public class ControladorAMPedido implements IControladorAMPedido {

    private ArrayList<ProductoDelPedido> productos;
    private VentanaAMPedido ventana;
    private IGestorProductos gestorProductos;

    public ControladorAMPedido(java.awt.Dialog parent) {
        this.productos = new ArrayList<>();
        this.gestorProductos = GestorProductos.instanciar();
        this.ventana = new VentanaAMPedido(parent, true, this);
        this.ventana.setLocationRelativeTo(parent);
        this.ventana.setVisible(true);
    }

    private void cargarProductos() {
        ArrayList<Producto> lista = new ArrayList<>(gestorProductos.menu());
    }

    @Override
    public void btnAgregarClic(ActionEvent evt) {
        ArrayList<Producto> disponibles
                = new ArrayList<>(gestorProductos.menu());

        new ControladorAMProductoDelPedido(ventana, disponibles);
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {

    }

    @Override
    public void btnQuitarClic(ActionEvent evt) {

    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {

    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {

    }
}
