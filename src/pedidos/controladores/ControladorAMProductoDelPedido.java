/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMProductoDelPedido;
import java.awt.Dialog;
import java.awt.event.ActionEvent;
import java.util.List;
import javax.swing.JOptionPane;
import pedidos.modelos.ProductoDelPedido;
import pedidos.vistas.VentanaAMProductoDelPedido;
import productos.modelos.Producto;

/**
 *
 * @author ramir
 */
public class ControladorAMProductoDelPedido implements IControladorAMProductoDelPedido {
    private VentanaAMProductoDelPedido ventana;
    private List<ProductoDelPedido> productosDelPedido;
    private ProductoDelPedido productoAModificar;

    public ControladorAMProductoDelPedido(Dialog ventanaPadre, List<ProductoDelPedido> productosDelPedido, ProductoDelPedido productoAModificar) {
        this.productosDelPedido = productosDelPedido;
        this.productoAModificar = productoAModificar;
        this.ventana = new VentanaAMProductoDelPedido(ventanaPadre, this, productoAModificar);
        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setVisible(true);
    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {
        Producto producto = this.ventana.verProducto();
        Integer cantidad = this.ventana.verCantidad();

        if (producto == null) {
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un producto", this.ventana.getTitle(), JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (cantidad == null || cantidad <= 0) {
            JOptionPane.showMessageDialog(this.ventana, ERROR_CANTIDAD, this.ventana.getTitle(), JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (this.productoAModificar == null) {
            ProductoDelPedido nuevo = new ProductoDelPedido(producto, cantidad);
            if (this.productosDelPedido.contains(nuevo)) {
                JOptionPane.showMessageDialog(this.ventana, "El producto ya se encuentra en el pedido", this.ventana.getTitle(), JOptionPane.WARNING_MESSAGE);
                return;
            }
            this.productosDelPedido.add(nuevo);
        } else {
            this.productoAModificar.asignarCantidad(cantidad);
        }

        this.ventana.dispose();
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.ventana.dispose();
    }
}
