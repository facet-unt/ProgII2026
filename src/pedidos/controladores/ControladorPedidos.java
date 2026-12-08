/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMPedido;
import interfaces.IControladorPedidos;
import interfaces.IGestorPedidos;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.ModeloTablaPedidos;
import pedidos.modelos.Pedido;
import pedidos.vistas.VentanaPedidos;
import principal.vistas.VentanaPrincipal;

/**
 *
 * @author ramir
 */
public class ControladorPedidos implements IControladorPedidos {
    private VentanaPedidos ventana;
    private IGestorPedidos gestorPedidos;

    public ControladorPedidos(VentanaPrincipal ventanaPadre) {
        this.gestorPedidos = GestorPedidos.instanciar();
        this.ventana = new VentanaPedidos(ventanaPadre, this);
        this.ventana.cargarTabla(this.gestorPedidos.verPedidos());
        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setVisible(true);
    }

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        IControladorAMPedido controladorAM = new ControladorAMPedido(this.ventana, null);
        this.ventana.cargarTabla(this.gestorPedidos.verPedidos());
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        int fila = this.ventana.verTablaPedidos().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un pedido para modificar", TITULO_VENTANA, JOptionPane.WARNING_MESSAGE);
            return;
        }
        ModeloTablaPedidos modelo = (ModeloTablaPedidos) this.ventana.verTablaPedidos().getModel();
        Pedido pedidoSeleccionado = modelo.verPedido(fila);
        IControladorAMPedido controladorAM = new ControladorAMPedido(this.ventana, pedidoSeleccionado);
        this.ventana.cargarTabla(this.gestorPedidos.verPedidos());
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        int fila = this.ventana.verTablaPedidos().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un pedido para cancelar", TITULO_VENTANA, JOptionPane.WARNING_MESSAGE);
            return;
        }
        int opcion = JOptionPane.showOptionDialog(
                this.ventana,
                MENSAJE_CONFIRMACION,
                TITULO_VENTANA,
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                new Object[]{"Si", "No"},
                "No");
        if (opcion == 0) {
            ModeloTablaPedidos modelo = (ModeloTablaPedidos) this.ventana.verTablaPedidos().getModel();
            Pedido pedidoSeleccionado = modelo.verPedido(fila);
            String resultado = this.gestorPedidos.cancelarPedido(pedidoSeleccionado);
            JOptionPane.showMessageDialog(this.ventana, resultado, TITULO_VENTANA, JOptionPane.INFORMATION_MESSAGE);
            this.ventana.cargarTabla(this.gestorPedidos.verPedidos());
        }
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }
}
