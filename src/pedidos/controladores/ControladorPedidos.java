/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMPedido;
import interfaces.IControladorPedidos;
import interfaces.IGestorPedidos;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.ModeloTablaPedidos;
import pedidos.modelos.Pedido;
import pedidos.vistas.VentanaPedidos;

/**
 *
 * @author Arebalo
 */
public class ControladorPedidos implements IControladorPedidos{
    private VentanaPedidos ventana;
    private ModeloTablaPedidos modeloTabla;

    public ControladorPedidos(Frame ventanaPadre) {
        this.ventana = new VentanaPedidos(ventanaPadre, this);
        this.ventana.setTitle(TITULO_VENTANA);

        IGestorPedidos gp = GestorPedidos.instanciar();
        this.modeloTabla = new ModeloTablaPedidos(gp.verPedidos());
        this.ventana.verTablaPedidos().setModel(this.modeloTabla);
        this.ventana.verTablaPedidos().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setVisible(true);
    }

    private void refrescarTabla() {
        IGestorPedidos gp = GestorPedidos.instanciar();
        this.modeloTabla.actualizar(gp.verPedidos());
    }

    private Pedido obtenerPedidoSeleccionado() {
        int fila = this.ventana.verTablaPedidos().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un pedido", TITULO_VENTANA, JOptionPane.WARNING_MESSAGE);
            return null;
        }
        return this.modeloTabla.verPedido(fila);
    }

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        IControladorAMPedido camp = new ControladorAMPedido(this.ventana, null);
        this.refrescarTabla();
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        Pedido seleccionado = this.obtenerPedidoSeleccionado();
        if (seleccionado != null) {
            IControladorAMPedido camp = new ControladorAMPedido(this.ventana, seleccionado);
            this.refrescarTabla();
        }
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        Pedido seleccionado = this.obtenerPedidoSeleccionado();
        if (seleccionado != null) {
            int opcion = JOptionPane.showConfirmDialog(
                    this.ventana,
                    MENSAJE_CONFIRMACION,
                    TITULO_VENTANA,
                    JOptionPane.YES_NO_OPTION
            );
            if (opcion == JOptionPane.YES_OPTION) {
                IGestorPedidos gp = GestorPedidos.instanciar();
                String resultado = gp.cancelarPedido(seleccionado);
                JOptionPane.showMessageDialog(this.ventana, resultado, TITULO_VENTANA, JOptionPane.INFORMATION_MESSAGE);
                this.refrescarTabla();
            }
        }
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }
    
}
