/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMPedido;
import interfaces.IControladorAMProductoDelPedido;
import interfaces.IGestorPedidos;
import java.awt.Dialog;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import pedidos.modelos.Estado;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.ModeloTablaProductosDelPedido;
import pedidos.modelos.Pedido;
import pedidos.modelos.ProductoDelPedido;
import pedidos.vistas.VentanaAMPedidos;
import usuarios.modelos.Cliente;
/**
 *
 * @author ramir
 */
public class ControladorAMPedido implements IControladorAMPedido {
    private VentanaAMPedidos ventana;
    private IGestorPedidos gestorPedidos;
    private Pedido pedidoAModificar;
    private Pedido pedidoBorrador;
    private List<ProductoDelPedido> productosDelPedido;

    public ControladorAMPedido(Dialog ventanaPadre, Pedido pedidoAModificar) {
        this.gestorPedidos = GestorPedidos.instanciar();
        this.pedidoAModificar = pedidoAModificar;
        this.productosDelPedido = new ArrayList<>();

        if (pedidoAModificar == null) {
            this.pedidoBorrador = this.gestorPedidos.crearPedido();
        } else {
            for (ProductoDelPedido pdp : pedidoAModificar.verListaProductos()) {
                this.productosDelPedido.add(new ProductoDelPedido(pdp.verProducto(), pdp.verCantidad()));
            }
        }

        this.ventana = new VentanaAMPedidos(ventanaPadre, this, pedidoAModificar);
        if (pedidoAModificar == null) {
            this.ventana.mostrarDatosPedido(this.pedidoBorrador);
        }
        this.ventana.cargarTabla(this.productosDelPedido);
        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setVisible(true);
    }

    @Override
    public void btnAgregarClic(ActionEvent evt) {
        IControladorAMProductoDelPedido controladorProducto = new ControladorAMProductoDelPedido(this.ventana, this.productosDelPedido, null);
        this.ventana.cargarTabla(this.productosDelPedido);
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        int fila = this.ventana.verTablaProductos().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un producto del pedido para modificar", this.ventana.getTitle(), JOptionPane.WARNING_MESSAGE);
            return;
        }
        ModeloTablaProductosDelPedido modelo = (ModeloTablaProductosDelPedido) this.ventana.verTablaProductos().getModel();
        ProductoDelPedido seleccionado = modelo.verProductoDelPedido(fila);
        IControladorAMProductoDelPedido controladorProducto = new ControladorAMProductoDelPedido(this.ventana, this.productosDelPedido, seleccionado);
        this.ventana.cargarTabla(this.productosDelPedido);
    }

    @Override
    public void btnQuitarClic(ActionEvent evt) {
        int fila = this.ventana.verTablaProductos().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un producto del pedido para quitar", this.ventana.getTitle(), JOptionPane.WARNING_MESSAGE);
            return;
        }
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
            ModeloTablaProductosDelPedido modelo = (ModeloTablaProductosDelPedido) this.ventana.verTablaProductos().getModel();
            ProductoDelPedido seleccionado = modelo.verProductoDelPedido(fila);
            this.productosDelPedido.remove(seleccionado);
            this.ventana.cargarTabla(this.productosDelPedido);
        }
    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {
        String resultado;
        if (this.pedidoAModificar == null) {
            Cliente cliente = this.ventana.verCliente();
            resultado = this.gestorPedidos.crearPedido(
                    this.pedidoBorrador.verFecha(),
                    this.pedidoBorrador.verHora(),
                    this.productosDelPedido,
                    cliente);
        } else {
            Estado estado = this.ventana.verEstado();
            resultado = this.gestorPedidos.modificarPedido(this.pedidoAModificar, this.productosDelPedido, estado);
        }

        JOptionPane.showMessageDialog(this.ventana, resultado, this.ventana.getTitle(), JOptionPane.INFORMATION_MESSAGE);
        if (resultado.equals(IGestorPedidos.EXITO)) {
            this.ventana.dispose();
        }
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.ventana.dispose();
    }
}
