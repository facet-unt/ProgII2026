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
 * @author LUCRECIA
 */
public class ControladorPedidos implements IControladorPedidos{
    private IGestorPedidos gestorPedidos = GestorPedidos.instanciar();
    private VentanaPedidos ventana;
    private ModeloTablaPedidos tabla = new ModeloTablaPedidos(gestorPedidos);

    /**
     * Crea una nueva instancia del controlador para la gestión de pedidos,
     * inicializando la ventana modal, asignando el modelo de tabla correspondiente
     * y haciéndola visible en el centro de la pantalla.
     * @param ventanaPadre la ventana principal de la aplicación que actúa como ventana padre.
     */
    public ControladorPedidos(VentanaPrincipal ventanaPadre) {
        ventana = new VentanaPedidos(ventanaPadre, this);
        ventana.asignarModeloTabla(tabla);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
    
    @Override
    public void btnNuevoClic(ActionEvent evt) {
        IControladorAMPedido controladorAM = new ControladorAMPedido(this.ventana,null);
        this.tabla.refrescar();
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        int fila=this.ventana.verFilaSeleccionada();
        if(fila<0){
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un pedido para modificarlo.", "Modificar pedido", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Pedido pedidoSeleccionado= this.tabla.verPedidoPorFila(fila);
        IControladorAMPedido controladorAM = new ControladorAMPedido (this.ventana, pedidoSeleccionado);
        this.tabla.refrescar();
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
       int fila = ventana.verFilaSeleccionada();
        if(fila<0){
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un pedido para cancelar.", "Cancelar pedido", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int opcion =JOptionPane.showConfirmDialog(this.ventana, "¿Desea cancelar el pedido seleccionado?", "Confirmar cancelación", JOptionPane.YES_NO_OPTION);
        if(opcion == JOptionPane.YES_OPTION){
            Pedido pedidoSeleccionado = tabla.verPedidoPorFila(fila);
            String resultado = this.gestorPedidos.cancelarPedido(pedidoSeleccionado);
            if(IGestorPedidos.EXITO.equals(resultado))
                this.tabla.refrescar();
            else
                JOptionPane.showMessageDialog(this.ventana, resultado, "Error al cancelar pedido", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        ventana.dispose();
    }
    
}
