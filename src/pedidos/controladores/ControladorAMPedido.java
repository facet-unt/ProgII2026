/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMPedido;
import interfaces.IControladorAMProducto;
import interfaces.IControladorAMProductoDelPedido;
import interfaces.IGestorPedidos;
import interfaces.IGestorProductos;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import pedidos.modelos.Estado;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.ModeloComboEstadosPedido;
import pedidos.modelos.ModeloComboPedido;
import pedidos.modelos.ModeloTablaProductoDelPedido;
import pedidos.modelos.Pedido;
import pedidos.modelos.ProductoDelPedido;
import pedidos.vistas.VentanaAMPedido;
import pedidos.vistas.VentanaPedidos;
import productos.controladores.ControladorNWProducto;
import productos.modelos.GestorProductos;
import productos.vistas.VentanaNWProducto;
import usuarios.modelos.Cliente;

/**
 * Controlador encargado de gestionar la {@link VentanaAMPedido} para el alta y
 * la modificación de un {@link Pedido}, incluyendo la administración de sus
 * productos.
 *
 * @author tinytuber2
 */
public class ControladorAMPedido implements IControladorAMPedido {

    private VentanaAMPedido vista;
    private final IGestorProductos gestorProductos = GestorProductos.instanciar();
    private final IGestorPedidos gestorPedidos = GestorPedidos.instanciar();
    private Pedido pedidoAModificar;
    private Pedido pedidoActual;
    private List<ProductoDelPedido> listaProductos = new ArrayList<>();
    private ModeloTablaProductoDelPedido modeloTabla = new ModeloTablaProductoDelPedido();

    /**
     * Inicializa la {@link VentanaAMPedido} en modo alta (si
     * {@code pedidoAModificar} es {@code null}) o en modo modificación
     * precargando los datos y productos del pedido indicado.
     *
     * @param ventanaPadre ventana de pedidos que actúa como padre del diálogo
     * @param pedidoAModificar {@link Pedido} a modificar, o {@code null} para
     * crear uno nuevo
     */
    public ControladorAMPedido(VentanaPedidos ventanaPadre, Pedido pedidoAModificar) {
        this.pedidoAModificar = pedidoAModificar;
        this.vista = new VentanaAMPedido(ventanaPadre, this);
        this.iniciarVista();
    }

    /**
     * Configura los modelos de tabla y combos, precarga los datos según el modo
     * (alta o modificación) y muestra la ventana centrada en pantalla.
     */
    public void iniciarVista() {
        this.vista.asignarModeloTabla(this.modeloTabla);
        this.vista.asignarComboClientes(new ModeloComboPedido());
        this.vista.asignarComboEstado(new ModeloComboEstadosPedido());

        if (this.pedidoAModificar == null) {
            // Modo alta: crea un pedido temporal con estado Creado bloqueado
            this.pedidoActual = this.gestorPedidos.crearPedido();
            this.vista.setTitle(TITULO_NUEVO);
            this.vista.asignarEstado(Estado.CREADO);
            this.vista.verComboEstado().setEnabled(false);
        } else {
            // Modo modificación: precarga productos y estado, bloqueando número, fecha, hora y cliente
            this.pedidoActual = this.pedidoAModificar;
            this.listaProductos = new ArrayList<>(this.pedidoAModificar.verProductoDelPedido());
            this.modeloTabla.actualizarLista(this.listaProductos);
            this.vista.setTitle(TITULO_MODIFICAR);
            this.vista.verComboClientes().setSelectedItem(this.pedidoActual.verCliente());
            this.vista.verComboClientes().setEnabled(false);
            this.vista.asignarEstado(this.pedidoActual.verEstado());
            this.vista.verComboEstado().setEnabled(true);
        }

        this.vista.asignarTxtNumero(this.pedidoActual.verNumero());
        this.vista.asignarFecha(this.pedidoActual.verFecha());
        this.vista.asignarHora(this.pedidoActual.verHora());
        this.vista.setLocationRelativeTo(null);
        this.vista.setVisible(true);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnAgregarClic(ActionEvent evt) {
        if (!((GestorProductos) this.gestorProductos).verProductosPorEstado(productos.modelos.Estado.DISPONIBLE).isEmpty()) {
            IControladorAMProductoDelPedido ctrl = new ControladorAMProductoDelPedido(this.vista, this.listaProductos, null);
            this.modeloTabla.actualizarLista(this.listaProductos);
        } else {
            int opcion = JOptionPane.showConfirmDialog(this.vista, "No hay Productos Disponibles, Desea Cargar un Producto?", "Sin Productos Disponibles", JOptionPane.YES_NO_OPTION);
            if (opcion == JOptionPane.YES_OPTION) {
                VentanaNWProducto vnw = new VentanaNWProducto(vista);
                IControladorAMProducto controlNW = new ControladorNWProducto(vnw);
            }
            this.modeloTabla.actualizarLista(this.listaProductos);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnModificarClic(ActionEvent evt) {
        ProductoDelPedido seleccionado = this.vista.verProductoSeleccionado();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(this.vista, "Seleccioná un producto para modificar.", TITULO_MODIFICAR, JOptionPane.WARNING_MESSAGE);
            return;
        }
        IControladorAMProductoDelPedido ctrl = new ControladorAMProductoDelPedido(this.vista, this.listaProductos, seleccionado);
        this.modeloTabla.actualizarLista(this.listaProductos);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnQuitarClic(ActionEvent evt) {
        ProductoDelPedido seleccionado = this.vista.verProductoSeleccionado();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(this.vista, "Seleccioná un producto para quitar.", TITULO_MODIFICAR, JOptionPane.WARNING_MESSAGE);
            return;
        }
        int opcion = JOptionPane.showConfirmDialog(
                this.vista,
                IControladorAMProductoDelPedido.MENSAJE_CONFIRMACION,
                IControladorAMProductoDelPedido.TITULO_VENTANA,
                JOptionPane.YES_NO_OPTION
        );
        if (opcion == JOptionPane.YES_OPTION) {
            this.listaProductos.remove(seleccionado);
            this.modeloTabla.actualizarLista(this.listaProductos);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnAceptarClic(ActionEvent evt) {
        if (this.pedidoAModificar == null) {
            ModeloComboPedido mcp = (ModeloComboPedido) this.vista.verComboClientes().getModel();
            Cliente cliente = mcp.obtenerCliente();
            String resultado = this.gestorPedidos.crearPedido(this.pedidoActual.verFecha(), this.pedidoActual.verHora(), this.listaProductos, cliente);
            if (resultado.equals(IGestorPedidos.EXITO)) {
                this.vista.dispose();
            } else {
                JOptionPane.showMessageDialog(this.vista, resultado, TITULO_NUEVO, JOptionPane.ERROR_MESSAGE);
            }
        } else {
            ModeloComboEstadosPedido mce = (ModeloComboEstadosPedido) this.vista.verComboEstado().getModel();
            Estado estado = mce.obtenerEstado();
            String resultado = this.gestorPedidos.modificarPedido(this.pedidoAModificar, this.listaProductos, estado);
            if (resultado.equals(IGestorPedidos.EXITO)) {
                this.vista.dispose();
            } else {
                JOptionPane.showMessageDialog(this.vista, resultado, TITULO_MODIFICAR, JOptionPane.ERROR_MESSAGE);
            }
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
