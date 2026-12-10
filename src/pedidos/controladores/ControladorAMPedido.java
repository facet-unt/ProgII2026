/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMPedido;
import interfaces.IGestorPedidos;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import pedidos.modelos.Estado;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.Pedido;
import pedidos.modelos.ProductoDelPedido;
import pedidos.modelos.ModeloTablaProductoDelPedido;
import pedidos.vistas.VentanaAMPedido;
import usuarios.modelos.Cliente;
import usuarios.modelos.GestorUsuarios;
import usuarios.modelos.Usuario;

public class ControladorAMPedido implements IControladorAMPedido {

    private VentanaAMPedido ventana;
    private IGestorPedidos gestor;
    private Pedido pedidoAModificar;
    private List<ProductoDelPedido> productosDelPedido;
    private ModeloTablaProductoDelPedido modeloProductos;

    public ControladorAMPedido(java.awt.Dialog ventanaPadre, Pedido pedidoAModificar) {
        this.gestor = GestorPedidos.instanciar();
        this.pedidoAModificar = pedidoAModificar;
        this.productosDelPedido = new ArrayList<>();

        this.ventana = new VentanaAMPedido(ventanaPadre, true);
        this.ventana.asignarControlador(this);

        cargarCombos();

        this.modeloProductos = new ModeloTablaProductoDelPedido(this.productosDelPedido);
        this.ventana.asignarModeloTablaProductos(this.modeloProductos);

        if (this.pedidoAModificar == null) {
            this.ventana.setTitle(TITULO_NUEVO);
            this.ventana.asignarNumero("");
            this.ventana.asignarFecha(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            this.ventana.asignarHora(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm")));
            this.ventana.asignarEstado(Estado.CREADO);
            this.ventana.habilitarCliente(true);
            this.ventana.habilitarEstado(false);
        } else {
            this.ventana.setTitle(TITULO_MODIFICAR);
            this.ventana.asignarNumero(String.valueOf(this.pedidoAModificar.verNumero()));
            this.ventana.asignarFecha(this.pedidoAModificar.verFechaFormateada().toString());
            this.ventana.asignarHora(this.pedidoAModificar.verHoraFormateada().toString());
            this.ventana.asignarCliente(this.pedidoAModificar.verUnCliente());
            this.ventana.habilitarCliente(false);
            this.ventana.asignarEstado(this.pedidoAModificar.verEstado());
            this.ventana.habilitarEstado(true);
            this.productosDelPedido.addAll(this.pedidoAModificar.verProductosDelPedido());
        }

        refrescarTablaProductos();
        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setResizable(false);
        this.ventana.setVisible(true);
    }

    public ControladorAMPedido(java.awt.Dialog ventanaPadre) {
        this(ventanaPadre, null);
    }

    private void cargarCombos() {
        List<Cliente> clientes = new ArrayList<>();
        for (Usuario u : GestorUsuarios.instanciar().verUsuarios()) {
            if (u instanceof Cliente cliente) {
                clientes.add(cliente);
            }
        }
        this.ventana.cargarClientes(clientes);
        this.ventana.cargarEstados(Estado.values());
    }

    private void refrescarTablaProductos() {
        this.modeloProductos.actualizarTabla(this.productosDelPedido);
        this.ventana.habilitarAceptar(!this.productosDelPedido.isEmpty());
    }

    @Override
    public void btnAgregarClic(ActionEvent evt) {
        new ControladorAMProductoDelPedido(this.ventana, this.productosDelPedido, null);
        refrescarTablaProductos();
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        ProductoDelPedido seleccionado = this.ventana.obtenerProductoDelPedidoSeleccionado();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un producto del pedido para modificar", this.ventana.getTitle(), JOptionPane.WARNING_MESSAGE);
            return;
        }
        // Abre ventana/controlador AMProductoDelPedido para modificar seleccionado
        new ControladorAMProductoDelPedido(this.ventana, this.productosDelPedido, seleccionado);
        refrescarTablaProductos();
    }

    @Override
    public void btnQuitarClic(ActionEvent evt) {
        ProductoDelPedido seleccionado = this.ventana.obtenerProductoDelPedidoSeleccionado();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un producto del pedido para quitar", this.ventana.getTitle(), JOptionPane.WARNING_MESSAGE);
            return;
        }

        int opc = JOptionPane.showConfirmDialog(this.ventana, "¿Desea quitar el producto seleccionado del pedido?", this.ventana.getTitle(), JOptionPane.YES_NO_OPTION);

        if (opc == JOptionPane.YES_OPTION) {
            this.productosDelPedido.remove(seleccionado);
            refrescarTablaProductos();
        }
    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {
        String resultado;
        if (this.pedidoAModificar == null) {
            Cliente cliente = this.ventana.obtenerClienteSeleccionado();
            resultado = this.gestor.crearPedido(LocalDate.now(), LocalTime.now(), this.productosDelPedido, cliente);
        } else {
            Estado estado = this.ventana.obtenerEstadoSeleccionado();
            resultado = this.gestor.modificarPedido(this.pedidoAModificar, this.productosDelPedido, estado);
        }

        JOptionPane.showMessageDialog(this.ventana, resultado, this.ventana.getTitle(), JOptionPane.INFORMATION_MESSAGE);

        if (IGestorPedidos.EXITO.equals(resultado)) {
            this.ventana.dispose();
        }
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.ventana.dispose();
    }
}
