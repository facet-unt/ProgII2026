/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMPedido;
import interfaces.IControladorAMProductoDelPedido;
import static interfaces.IControladorPedidos.MENSAJE_CONFIRMACION;
import interfaces.IGestorPedidos;
import java.awt.Dialog;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import pedidos.modelos.Estado;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.ModeloComboClientes;
import pedidos.modelos.ModeloComboEstadosPedido;
import pedidos.modelos.ModeloTablaProductosDelPedido;
import pedidos.modelos.Pedido;
import pedidos.modelos.ProductoDelPedido;
import pedidos.vistas.VentanaAMPedido;
import usuarios.modelos.Cliente;

/**
 *
 * @author Arebalo
 */
public class ControladorAMPedido implements IControladorAMPedido {
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

    private VentanaAMPedido ventana;
    private Pedido pedidoAModificar;
    private List<ProductoDelPedido> itemsTemporales;
    private ModeloTablaProductosDelPedido modeloTabla;

    public ControladorAMPedido(Dialog ventanaPadre, Pedido pedidoAModificar) {
        this.pedidoAModificar = pedidoAModificar;
        this.ventana = new VentanaAMPedido(ventanaPadre, this);

        this.ventana.verComboCliente().setModel(new ModeloComboClientes());
        this.ventana.verComboEstado().setModel(new ModeloComboEstadosPedido());

        IGestorPedidos gp = GestorPedidos.instanciar();

        if (this.pedidoAModificar == null) {
            this.ventana.setTitle(TITULO_NUEVO);
            Pedido borrador = gp.crearPedido();
            this.itemsTemporales = new ArrayList<>();

            this.ventana.verTxtNumero().setText(String.valueOf(borrador.verNumero()));
            this.ventana.verTxtNumero().setEnabled(false);

            this.ventana.verTxtFecha().setText(borrador.verFecha().format(FORMATO_FECHA));
            this.ventana.verTxtHora().setText(borrador.verHora().format(FORMATO_HORA));

            this.ventana.verComboEstado().setSelectedItem(Estado.CREADO);
            this.ventana.verComboEstado().setEnabled(false);
        } else {
            this.ventana.setTitle(TITULO_MODIFICAR);
            this.itemsTemporales = new ArrayList<>();
            for (ProductoDelPedido pdp : this.pedidoAModificar.verProductosDelPedido()) {
                this.itemsTemporales.add(new ProductoDelPedido(pdp.verProducto(), pdp.verCantidad()));
            }

            this.ventana.verTxtNumero().setText(String.valueOf(this.pedidoAModificar.verNumero()));
            this.ventana.verTxtNumero().setEnabled(false);

            this.ventana.verTxtFecha().setText(this.pedidoAModificar.verFecha().format(FORMATO_FECHA));
            this.ventana.verTxtFecha().setEnabled(false);

            this.ventana.verTxtHora().setText(this.pedidoAModificar.verHora().format(FORMATO_HORA));
            this.ventana.verTxtHora().setEnabled(false);

            this.ventana.verComboCliente().setSelectedItem(this.pedidoAModificar.verCliente());
            this.ventana.verComboCliente().setEnabled(false);

            this.ventana.verComboEstado().setSelectedItem(this.pedidoAModificar.verEstado());
            this.ventana.verComboEstado().setEnabled(true);
        }

        this.modeloTabla = new ModeloTablaProductosDelPedido(this.itemsTemporales);
        this.ventana.verTablaProductosDelPedido().setModel(this.modeloTabla);
        this.ventana.verTablaProductosDelPedido().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setVisible(true);
    }

    private void refrescarTabla() {
        this.modeloTabla.actualizar(this.itemsTemporales);
    }

    private ProductoDelPedido obtenerItemSeleccionado() {
        int fila = this.ventana.verTablaProductosDelPedido().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un producto del pedido", this.ventana.getTitle(), JOptionPane.WARNING_MESSAGE);
            return null;
        }
        return this.modeloTabla.verProductoDelPedido(fila);
    }

    @Override
    public void btnAgregarClic(ActionEvent evt) {
        IControladorAMProductoDelPedido campdp = new ControladorAMProductoDelPedido(this.ventana, this.itemsTemporales, null);
        this.refrescarTabla();
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        ProductoDelPedido seleccionado = this.obtenerItemSeleccionado();
        if (seleccionado != null) {
            IControladorAMProductoDelPedido campdp = new ControladorAMProductoDelPedido(this.ventana, this.itemsTemporales, seleccionado);
            this.refrescarTabla();
        }
    }

    @Override
    public void btnQuitarClic(ActionEvent evt) {
        ProductoDelPedido seleccionado = this.obtenerItemSeleccionado();
        if (seleccionado != null) {
            int opcion = JOptionPane.showConfirmDialog(
                    this.ventana,
                    MENSAJE_CONFIRMACION,
                    this.ventana.getTitle(),
                    JOptionPane.YES_NO_OPTION
            );
            if (opcion == JOptionPane.YES_OPTION) {
                this.itemsTemporales.remove(seleccionado);
                this.refrescarTabla();
            }
        }
    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {
        IGestorPedidos gp = GestorPedidos.instanciar();
        String resultado;

        if (this.pedidoAModificar == null) {
            LocalDate fecha;
            try {
                fecha = LocalDate.parse(this.ventana.verTxtFecha().getText().trim(), FORMATO_FECHA);
            } catch (DateTimeParseException e) {
                JOptionPane.showMessageDialog(this.ventana, IGestorPedidos.ERROR_FECHA, this.ventana.getTitle(), JOptionPane.ERROR_MESSAGE);
                return;
            }

            LocalTime hora;
            try {
                hora = LocalTime.parse(this.ventana.verTxtHora().getText().trim(), FORMATO_HORA);
            } catch (DateTimeParseException e) {
                JOptionPane.showMessageDialog(this.ventana, IGestorPedidos.ERROR_HORA, this.ventana.getTitle(), JOptionPane.ERROR_MESSAGE);
                return;
            }

            Cliente cliente = (Cliente) this.ventana.verComboCliente().getSelectedItem();
            resultado = gp.crearPedido(fecha, hora, this.itemsTemporales, cliente);
        } else {
            Estado estado = (Estado) this.ventana.verComboEstado().getSelectedItem();
            resultado = gp.modificarPedido(this.pedidoAModificar, this.itemsTemporales, estado);
        }

        if (resultado.equals(IGestorPedidos.EXITO)) {
            JOptionPane.showMessageDialog(this.ventana, resultado, this.ventana.getTitle(), JOptionPane.INFORMATION_MESSAGE);
            this.ventana.dispose();
        } else {
            JOptionPane.showMessageDialog(this.ventana, resultado, this.ventana.getTitle(), JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.ventana.dispose();
    }
    
}
