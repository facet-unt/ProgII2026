/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMProductoDelPedido;
import java.awt.Dialog;
import java.awt.event.ActionEvent;
import java.util.List;
import pedidos.modelos.ProductoDelPedido;

/**
 *
 * @author ramir
 */
public class ControladorAMProductoDelPedido implements IControladorAMProductoDelPedido {
    private List<ProductoDelPedido> productosDelPedido;
    private ProductoDelPedido productoAModificar;

    public ControladorAMProductoDelPedido(Dialog ventanaPadre, List<ProductoDelPedido> productosDelPedido, ProductoDelPedido productoAModificar) {
        this.productosDelPedido = productosDelPedido;
        this.productoAModificar = productoAModificar;
    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
    }
}
