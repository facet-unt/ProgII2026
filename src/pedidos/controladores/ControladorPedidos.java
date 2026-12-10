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
import pedidos.modelos.Pedido;
import pedidos.modelos.PedidosTabla;
import pedidos.vistas.VentanaPedidos;
import principal.vistas.VentanaPrincipal;

/**
 *
 * @author Usuario
 */
public class ControladorPedidos implements IControladorPedidos{
    
    private final VentanaPedidos ventana;
    private final PedidosTabla modeloTabla = new PedidosTabla();
    private final IGestorPedidos gestor = GestorPedidos.instanciar();
    
    public ControladorPedidos(VentanaPrincipal ventanaPadre) {
        this.ventana = new VentanaPedidos(ventanaPadre, this);
        this.ventana.asignarModelo(this.modeloTabla);
        this.modeloTabla.verPedidos(gestor.verPedidos());
        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setVisible(true);
    }
    
    @Override
    public void btnNuevoClic(ActionEvent evt){
        IControladorAMPedido controlador = new ControladorAMPedido(this.ventana, null);
        actualizarTabla();
    }
    
    @Override
    public void btnModificarClic(ActionEvent evt){
        Pedido seleccionado = ventana.ObtenerPedido();
        if(seleccionado == null){
            JOptionPane.showMessageDialog(ventana,
            IGestorPedidos.PEDIDO_INEXISTENTE,
            "ERROR",
            JOptionPane.ERROR_MESSAGE);
            return;
        }
        IControladorAMPedido controlador = new ControladorAMPedido(this.ventana, seleccionado);
        actualizarTabla();
    }
    
    @Override
    public void btnCancelarClic(ActionEvent evt){
        Pedido seleccionado = ventana.ObtenerPedido();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(ventana,
            IGestorPedidos.PEDIDO_INEXISTENTE,
            "ERROR",
            JOptionPane.ERROR_MESSAGE);
            return;
        }
        int opcion = JOptionPane.showOptionDialog(ventana,
            MENSAJE_CONFIRMACION,
            TITULO_VENTANA,
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            new Object[]{"Sí", "No"},
            "No");
        if (opcion == 0) {
            String resultado = gestor.cancelarPedido(seleccionado);
            int tipoMensaje = resultado.equals(IGestorPedidos.EXITO)
                ? JOptionPane.INFORMATION_MESSAGE
                : JOptionPane.ERROR_MESSAGE;
                JOptionPane.showMessageDialog(ventana, resultado, TITULO_VENTANA, tipoMensaje);
            actualizarTabla();
        }
    }
    
    @Override
    public void btnVolverClic(ActionEvent evt){
        ventana.dispose();
    }
    
    private void actualizarTabla() {
        modeloTabla.verPedidos(gestor.verPedidos());
    }
}
