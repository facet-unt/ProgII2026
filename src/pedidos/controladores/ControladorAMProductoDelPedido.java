/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMProductoDelPedido;
import interfaces.IGestorPedidos;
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
    private IGestorPedidos gestorPedidos;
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
        Producto producto=this.ventana.verProducto();
        Integer cantidad=this.ventana.verCantidad();
        
        String resultado;
        if(cantidad<=0) resultado=ERROR_CANTIDAD;
        //Esto está mal implementado. no está guardando ni haciendo nada

    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        int opcion = JOptionPane.showOptionDialog(
                this.ventana,
                IControladorAMProductoDelPedido.MENSAJE_CONFIRMACION,
                this.ventana.getTitle(),
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                new Object[]{"Si", "No"},
                "No");
        if (opcion == 0) {
            this.ventana.dispose();
        }
    }
}
