/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMPedido;
import interfaces.IControladorAMProducto;
import interfaces.IControladorPedidos;
import interfaces.IGestorPedidos;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.ModeloTablaPedidos;
import pedidos.modelos.Pedido;
import pedidos.vistas.VentanaPedidos;
import productos.controladores.ControladorAMProductos;

/**
 *
 * @author tobias150
 */
public class ControladorPedidos implements IControladorPedidos{
    private VentanaPedidos ventana;
    private IGestorPedidos gestor = GestorPedidos.instanciar();
    
    public ControladorPedidos(Frame ventanaPadre){
        this.ventana = new VentanaPedidos(ventanaPadre, this);
        this.ventana.setLocationRelativeTo(null);
        this.ventana.asignarModeloTablaPedidos(new ModeloTablaPedidos());
        this.ventana.setTitle(TITULO_VENTANA);
        this.ventana.setVisible(true);
    }
    
    @Override
    public void btnNuevoClic(ActionEvent evt) {
        IControladorAMPedido campd = new ControladorAMPedido(this.ventana);
        this.ventana.refrescarTabla();
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        Pedido pedidoAModificar = this.ventana.obtenerPedidoSeleccionado();
        
        if(pedidoAModificar == null){
            JOptionPane.showMessageDialog(ventana, "Debe seleccionar un pedido de la lista.");
            return;
        }
       
        IControladorAMPedido campdos = new ControladorAMPedido(this.ventana, pedidoAModificar);
        this.ventana.refrescarTabla();
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        Pedido pedidoACancelar = this.ventana.obtenerPedidoSeleccionado();
        
        if(pedidoACancelar == null){
            JOptionPane.showMessageDialog(ventana, "Debe seleccionar un pedido de la lista.");
            return;
        }
        else{
            int respuesta = JOptionPane.showConfirmDialog(this.ventana, MENSAJE_CONFIRMACION, TITULO_VENTANA, JOptionPane.YES_NO_OPTION);
            
            if(respuesta == JOptionPane.YES_OPTION){
                String borrarResultado = gestor.cancelarPedido(pedidoACancelar);
                JOptionPane.showMessageDialog(this.ventana, borrarResultado, TITULO_VENTANA, JOptionPane.INFORMATION_MESSAGE);
                this.ventana.refrescarTabla();
            }   
        }
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }
    
}
