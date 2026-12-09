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
    
    //<editor-fold defaultstate="collapsed" desc="Nuevo Clic">
    /**
     * Crea un nuevo Pedido haciendo clic en Nuevo
     * @param evt evento que ocurre al hacer Clic en NUevo
     */
    @Override
    public void btnNuevoClic(ActionEvent evt) {
        IControladorAMPedido campd = new ControladorAMPedido(this.ventana);
        this.ventana.refrescarTabla();
    }
//</editor-fold>

    //<editor-fold defaultstate="collapsed" desc="Modificar Clic">
    /**
     * Modifica un pedido, haciendo clic en MOdificar
     * @param evt evento que se dispara al hacer clic en Modificar
     */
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
//</editor-fold>

    //<editor-fold defaultstate="collapsed" desc="comment">
    /**
     * Cancela un Pedido haciendo clic en Cancelar
     * @param evt evento que se dispara al hacer clic en Cancelar
     */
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
//</editor-fold>

    //<editor-fold defaultstate="collapsed" desc="Volver Clic">
    /**
     * vuelve a la ventana anterior al hacer clic en cancelar
     * @param evt evento que se dispara al hacer clic
     */
    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }
//</editor-fold>
    
}
