/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMProductoDelPedido;
import java.awt.Dialog;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.util.List;
import javax.swing.JOptionPane;
import pedidos.modelos.ProductoDelPedido;
import pedidos.vistas.VentanaAMProductoDelPedido;
import productos.modelos.Estado;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;

public class ControladorAMProductoDelPedido implements IControladorAMProductoDelPedido {

    public static final String PRODUCTO_NO_DISPONIBLE = "El producto no se encuentra disponible";

    private VentanaAMProductoDelPedido ventana;
    private List<ProductoDelPedido> productosDelPedido;
    private ProductoDelPedido productoAModificar;

    public ControladorAMProductoDelPedido(Dialog ventanaPadre, List<ProductoDelPedido> productosDelPedido, ProductoDelPedido productoAModificar) {
        this.productosDelPedido = productosDelPedido;
        this.productoAModificar = productoAModificar;

        this.ventana = new VentanaAMProductoDelPedido(ventanaPadre, true);
        this.ventana.asignarControlador(this);
        this.ventana.setTitle(TITULO_VENTANA);
        this.ventana.cargarProductos(GestorProductos.instanciar().menu());

        if (this.productoAModificar != null) {
            this.ventana.asignarProducto(this.productoAModificar.verProducto());
            this.ventana.asignarCantidad(String.valueOf(this.productoAModificar.verCantidad()));
            this.ventana.habilitarProducto(false);
        } else {
            this.ventana.habilitarProducto(true);
        }

        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setResizable(false);
        this.ventana.setVisible(true);
    }

    public ControladorAMProductoDelPedido(Dialog ventanaPadre, List<ProductoDelPedido> productosDelPedido) {
        this(ventanaPadre, productosDelPedido, null);
    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {
        Producto producto = this.ventana.obtenerProductoSeleccionado();
        if (producto == null) {
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un producto", TITULO_VENTANA, JOptionPane.WARNING_MESSAGE);
            return;
        }

        int cantidad;
        try {
            cantidad = Integer.parseInt(this.ventana.obtenerCantidad().trim());
            if (cantidad <= 0) {
                JOptionPane.showMessageDialog(this.ventana, ERROR_CANTIDAD, TITULO_VENTANA, JOptionPane.WARNING_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this.ventana, ERROR_CANTIDAD, TITULO_VENTANA, JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (producto.verEstado() == Estado.NO_DISPONIBLE) {
            JOptionPane.showMessageDialog(this.ventana, PRODUCTO_NO_DISPONIBLE, TITULO_VENTANA, JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (this.productoAModificar == null) {
            this.productosDelPedido.add(new ProductoDelPedido(producto, cantidad));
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
