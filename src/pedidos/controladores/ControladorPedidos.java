/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMPedido;
import interfaces.IControladorPedidos;
import interfaces.IGestorPedidos;
import java.awt.event.ActionEvent;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.ModeloTablaPedidos;
import pedidos.modelos.Pedido;
import pedidos.vistas.VentanaPedidos;

/**
 * Controlador encargado de gestionar la {@link VentanaPedidos} y coordinar el
 * alta, la modificación y la cancelación de pedidos.
 *
 * @author foxeen
 */
public class ControladorPedidos implements IControladorPedidos {

    private final VentanaPedidos vista;
    private final IGestorPedidos gp = GestorPedidos.instanciar();

    /**
     * Inicializa la {@link VentanaPedidos} asociada a este controlador y la
     * muestra en pantalla.
     *
     * @param ventanaPadre ventana principal desde la cual se abre el diálogo
     */
    public ControladorPedidos(JFrame ventanaPadre) {
        this.vista = new VentanaPedidos(ventanaPadre, this);
        this.iniciarVista();
    }

    /**
     * Configura el título, asigna el {@link ModeloTablaPedidos} y muestra la
     * ventana centrada.
     */
    public void iniciarVista() {
        vista.setTitle(TITULO_VENTANA);
        vista.asignarModeloTabla(new ModeloTablaPedidos());
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnNuevoClic(ActionEvent evt) {
        IControladorAMPedido controladorAMPedido = new ControladorAMPedido(this.vista, null);
        this.vista.verModeloTabla().actualizarLista();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnModificarClic(ActionEvent evt) {
        Pedido seleccionado = this.vista.verPedidoSeleccionado();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(this.vista, "Seleccioná un pedido para modificar.", TITULO_VENTANA, JOptionPane.WARNING_MESSAGE);
            return;
        }
        IControladorAMPedido controladorAMPedido = new ControladorAMPedido(this.vista, seleccionado);
        this.vista.verModeloTabla().actualizarLista();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnCancelarClic(ActionEvent evt) {
        Pedido seleccionado = this.vista.verPedidoSeleccionado();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(this.vista, "Seleccioná un pedido para cancelar.", TITULO_VENTANA, JOptionPane.WARNING_MESSAGE);
            return;
        }
        int opcion = JOptionPane.showConfirmDialog(
                this.vista,
                MENSAJE_CONFIRMACION,
                TITULO_VENTANA,
                JOptionPane.YES_NO_OPTION
        );
        if (opcion == JOptionPane.YES_OPTION) {
            String resultado = this.gp.cancelarPedido(seleccionado);
            if (!resultado.equals(IGestorPedidos.EXITO)) {
                JOptionPane.showMessageDialog(this.vista, resultado, TITULO_VENTANA, JOptionPane.ERROR_MESSAGE);
            }
            this.vista.verModeloTabla().actualizarLista();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.vista.dispose();
    }
}
