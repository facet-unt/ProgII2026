/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMPedido;
import interfaces.IControladorAMProductoDelPedido;
import interfaces.IGestorPedidos;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.ModeloComboClientes;
import pedidos.modelos.ModeloComboEstados;
import pedidos.modelos.ModeloTablaProductoDelPedido;
import pedidos.modelos.Pedido;
import pedidos.modelos.ProductoDelPedido;
import pedidos.vistas.VentanaAMPedido;
import pedidos.vistas.VentanaPedidos;
/**
 *
 * @author MARYPAZ
 */
public class ControladorAMPedido implements IControladorAMPedido {
    private IGestorPedidos gp = GestorPedidos.instanciar();
    private VentanaAMPedido ventana;
    private boolean esModificar;
    private Pedido pedidoAModificar;
    private List<ProductoDelPedido> productosDelPedido = new ArrayList();
    private ModeloTablaProductoDelPedido tablaProductos;

    public ControladorAMPedido(VentanaPedidos ventanaPadre, Pedido pedidoAModificar) {
        this.ventana = new VentanaAMPedido(ventanaPadre,this);
        this.ventana.asignarComboClientes(new ModeloComboClientes());
        this.ventana.asignarComboEstados(new ModeloComboEstados());
        
        if(pedidoAModificar != null){
            this.esModificar=true;
            this.pedidoAModificar=pedidoAModificar;
        }
        
    }
    
    
    
    @Override
    public void btnAgregarClic(ActionEvent evt) {
        this.tablaProductos.refrescar();
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        int fila = this.ventana.verFilaSeleccionada();
        if(fila<0){
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un producto del pedido para modificar.", "Modificar producto", JOptionPane.WARNING_MESSAGE);
            return;
        }
        ProductoDelPedido seleccionado = this.tablaProductos.verProductoDelPedidoPorFila(fila);
        //IControladorAMProductoDelPedido controladorProd = new ControladorAMProductoDelPedido(this.ventana, this.productosDelPedido,seleccionado);
        this.tablaProductos.refrescar();
    }

    @Override
    public void btnQuitarClic(ActionEvent evt) {
        int fila = ventana.verFilaSeleccionada();
        if(fila<0){
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un producto del pedido para quitar.", "Quitar producto", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int opcion =JOptionPane.showConfirmDialog(this.ventana, "¿Desea quitar el producto seleccionado del pedido?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if(opcion == JOptionPane.YES_OPTION){
            ProductoDelPedido seleccionado = this.tablaProductos.verProductoDelPedidoPorFila(fila);
            this.productosDelPedido.remove(seleccionado);
            this.tablaProductos.refrescar();
        }
    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {
        
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.ventana.dispose();    
    }
    
}
