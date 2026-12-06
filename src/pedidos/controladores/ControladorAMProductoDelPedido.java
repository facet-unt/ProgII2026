/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import static interfaces.IControladorAMProducto.TITULO_MODIFICAR;
import static interfaces.IControladorAMProducto.TITULO_NUEVO;
import interfaces.IControladorAMProductoDelPedido;
import java.awt.Dialog;
import java.awt.event.ActionEvent;
import java.util.List;
import javax.swing.JOptionPane;
import pedidos.modelos.ModeloComboProductos;
import pedidos.modelos.ProductoDelPedido;
import pedidos.vistas.VentanaAMProductoDelPedido;
import productos.modelos.Producto;

/**
 *
 * @author Arebalo
 */
public class ControladorAMProductoDelPedido implements IControladorAMProductoDelPedido{
    private VentanaAMProductoDelPedido ventana;
    private List<ProductoDelPedido> itemsTemporales;
    private ProductoDelPedido itemAModificar;

    public ControladorAMProductoDelPedido(Dialog ventanaPadre, List<ProductoDelPedido> itemsTemporales, ProductoDelPedido itemAModificar) {
        this.itemsTemporales = itemsTemporales;
        this.itemAModificar = itemAModificar;
        this.ventana = new VentanaAMProductoDelPedido(ventanaPadre, this);

        this.ventana.verComboProducto().setModel(new ModeloComboProductos());

        if (this.itemAModificar == null) {
            this.ventana.setTitle(TITULO_NUEVO);
        } else {
            this.ventana.setTitle(TITULO_MODIFICAR);
            this.ventana.verComboProducto().setSelectedItem(this.itemAModificar.verProducto());
            this.ventana.verComboProducto().setEnabled(false);
            this.ventana.verTxtCantidad().setText(String.valueOf(this.itemAModificar.verCantidad()));
        }

        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setVisible(true);
    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {
        Producto productoSeleccionado = (Producto) this.ventana.verComboProducto().getSelectedItem();
        if (productoSeleccionado == null) {
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un producto", this.ventana.getTitle(), JOptionPane.ERROR_MESSAGE);
            return;
        }

        int cantidad;
        try {
            cantidad = Integer.parseInt(this.ventana.verTxtCantidad().getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this.ventana, "La cantidad debe ser un número entero válido", this.ventana.getTitle(), JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (cantidad <= 0) {
            JOptionPane.showMessageDialog(this.ventana, "La cantidad debe ser mayor a cero", this.ventana.getTitle(), JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (this.itemAModificar == null) {
            boolean encontrado = false;
            for (ProductoDelPedido pdp : this.itemsTemporales) {
                if (pdp.verProducto().equals(productoSeleccionado)) {
                    pdp.asignarCantidad(pdp.verCantidad() + cantidad);
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado) {
                this.itemsTemporales.add(new ProductoDelPedido(productoSeleccionado, cantidad));
            }
        } else {
            this.itemAModificar.asignarCantidad(cantidad);
        }

        this.ventana.dispose();
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.ventana.dispose();
    }
}
