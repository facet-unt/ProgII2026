/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMProductoDelPedido;
import java.awt.Dialog;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import pedidos.modelos.ModeloComboProductos;
import pedidos.modelos.ProductoDelPedido;
import pedidos.vistas.VentanaAMProductoDelPedido;
import productos.modelos.Producto;

/**
 *
 * @author tobias150
 */
public class ControladorAMProductoDelPedido implements IControladorAMProductoDelPedido{
    private VentanaAMProductoDelPedido ventana;
    private ProductoDelPedido productoAModificar;
    private List<ProductoDelPedido> lista;

    public ControladorAMProductoDelPedido(Dialog ventanaPadre, List<ProductoDelPedido> listado, ProductoDelPedido pdp) {
        this.ventana = new VentanaAMProductoDelPedido(ventanaPadre, this);
        this.lista = (listado != null) ? listado : new ArrayList<>();
        this.productoAModificar = pdp;

        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.asignarModeloComboProductos(new ModeloComboProductos());

        if (this.productoAModificar != null) {
            this.ventana.cargarProductoDelPedido(this.productoAModificar);
        }
        
        this.ventana.setTitle(TITULO_VENTANA);
        this.ventana.setVisible(true);
    }
       
    
    @Override
    public void btnAceptarClic(ActionEvent evt) {
        Producto productoSeleccionado = this.ventana.obtenerProducto();
        if (productoSeleccionado == null) {
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un producto", this.ventana.getTitle(), JOptionPane.ERROR_MESSAGE);
            return;
        }

        int cantidad;
        
        try {
            cantidad = this.ventana.obtenerCantidad();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this.ventana, "La cantidad debe ser un número entero válido", this.ventana.getTitle(), JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (cantidad <= 0) {
            JOptionPane.showMessageDialog(this.ventana, "La cantidad debe ser mayor a cero", this.ventana.getTitle(), JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (this.productoAModificar == null) {
            boolean encontrado = false;
            for (ProductoDelPedido pdp : this.lista) {
                if (pdp.verProducto().equals(productoSeleccionado)) {
                    pdp.asignarCantidad(pdp.verCantidad() + cantidad);
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado) {
                this.lista.add(new ProductoDelPedido(productoSeleccionado, cantidad));
            }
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
