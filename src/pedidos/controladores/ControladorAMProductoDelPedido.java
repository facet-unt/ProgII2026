/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMProductoDelPedido;
import static interfaces.IControladorAMProductoDelPedido.ERROR_CANTIDAD;
import java.awt.event.ActionEvent;
import java.util.List;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import pedidos.modelos.ModeloComboProductos;
import pedidos.modelos.ProductoDelPedido;
import pedidos.vistas.VentanaAMProductoDelPedido;
import productos.modelos.Producto;

/**
 * Controlador encargado de gestionar la {@link VentanaAMProductoDelPedido} para
 * agregar un producto o modificar su cantidad dentro de un pedido.
 *
 * @author foxeen
 */
public class ControladorAMProductoDelPedido implements IControladorAMProductoDelPedido {

    private VentanaAMProductoDelPedido vista;
    private List<ProductoDelPedido> listaProductos;
    private ProductoDelPedido pdpAModificar;

    /**
     * Inicializa la {@link VentanaAMProductoDelPedido} en modo alta (si
     * {@code pdp} es {@code null}) o en modo modificación bloqueando el combo
     * de producto para editar únicamente la cantidad.
     *
     * @param ventanaPadre ventana de alta/modificación de pedido que actúa como
     * padre
     * @param listaProductos lista editable de {@link ProductoDelPedido} del
     * pedido actual
     * @param pdp renglón a modificar, o {@code null} para agregar uno nuevo
     */
    public ControladorAMProductoDelPedido(JDialog ventanaPadre, List<ProductoDelPedido> listaProductos, ProductoDelPedido pdp) {
        this.listaProductos = listaProductos;
        this.pdpAModificar = pdp;
        this.vista = new VentanaAMProductoDelPedido(ventanaPadre, this);
        this.vista.verComboProductos().setModel(new ModeloComboProductos());

        if (pdp != null) {
            // Modo modificación: bloquea el producto para editar únicamente la cantidad
            this.vista.verComboProductos().setSelectedItem(pdp.verProducto());
            this.vista.verComboProductos().setEnabled(false);
            this.vista.verTxtCantidad().setText(String.valueOf(pdp.verCantidad()));
        }

        this.vista.setTitle(TITULO_VENTANA);
        this.vista.setLocationRelativeTo(ventanaPadre);
        this.vista.setVisible(true);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnAceptarClic(ActionEvent evt) {
        ModeloComboProductos mcp = (ModeloComboProductos) this.vista.verComboProductos().getModel();
        Producto producto = mcp.obtenerProducto();
        if (producto == null) {
            JOptionPane.showMessageDialog(this.vista, "No hay productos disponibles.", TITULO_VENTANA, JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            int cantidad = Integer.parseInt(this.vista.verTxtCantidad().getText().trim());
            if (cantidad <= 0) {
                JOptionPane.showMessageDialog(this.vista, ERROR_CANTIDAD, TITULO_VENTANA, JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (this.pdpAModificar == null) {
                ProductoDelPedido nuevo = new ProductoDelPedido(producto, cantidad);
                if (this.listaProductos.contains(nuevo)) {
                    this.listaProductos.set(this.listaProductos.indexOf(nuevo), nuevo);
                } else {
                    this.listaProductos.add(nuevo);
                }
            } else {
                this.pdpAModificar.asignarCantidad(cantidad);
            }
            this.vista.dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this.vista, ERROR_CANTIDAD, TITULO_VENTANA, JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.vista.dispose();
    }
}
