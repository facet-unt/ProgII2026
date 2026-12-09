/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMProductoDelPedido;
import java.awt.event.ActionEvent;
import java.util.List;
import javax.swing.JOptionPane;
import pedidos.modelos.ProductoDelPedido;
import pedidos.vistas.VentanaAMPedidos;
import pedidos.vistas.VentanaAMProductoDelPedido;
import productos.modelos.Producto;

/**
 *
 * @author Usuario
 */
public class ControladorAMProductoDelPedido implements IControladorAMProductoDelPedido{
    
    private final VentanaAMProductoDelPedido ventana;
    private final List<ProductoDelPedido> productosDelPedido;
    private final ProductoDelPedido pdpAModificar;
    
    public ControladorAMProductoDelPedido(VentanaAMPedidos ventanaPadre, List<ProductoDelPedido> productosDelPedido, ProductoDelPedido pdpAModificar) {
        this.productosDelPedido = productosDelPedido;
        this.pdpAModificar = pdpAModificar;
        this.ventana = new VentanaAMProductoDelPedido(ventanaPadre, this);
        this.ventana.setTitle(TITULO_VENTANA);
        if (this.pdpAModificar != null) {
            this.ventana.cargarDatos(pdpAModificar);
            this.ventana.deshabilitarProducto();
        }
        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setVisible(true);
    }
    
    @Override
    public void btnAceptarClic(ActionEvent evt){
        Producto producto = ventana.verProducto();
        int cantidad = 0;
        if (producto == null){
            JOptionPane.showMessageDialog(ventana, "Debe seleccionar un producto", TITULO_VENTANA, JOptionPane.ERROR_MESSAGE);
            return;
        }
        try{
            cantidad = Integer.parseInt(ventana.verCantidad());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(ventana, ERROR_CANTIDAD, TITULO_VENTANA, JOptionPane.ERROR_MESSAGE);
            return;
        }
        if(cantidad <= 0){
            JOptionPane.showMessageDialog(ventana, ERROR_CANTIDAD, TITULO_VENTANA, JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (pdpAModificar == null){
            ProductoDelPedido nuevo = new ProductoDelPedido(producto, cantidad);
            int idx = productosDelPedido.indexOf(nuevo);
            if (idx != -1) {
                ProductoDelPedido existente = productosDelPedido.get(idx);
                existente.asignarCantidad(existente.verCantidad() + cantidad);
            } else {
                productosDelPedido.add(nuevo);
            }
        } else {
            pdpAModificar.asignarCantidad(cantidad);
        }
        ventana.dispose();
    }
    
    @Override
    public void btnCancelarClic(ActionEvent evt){
        ventana.dispose();
    }
    
}
