/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMPedido;
import interfaces.IControladorAMProductoDelPedido;
import interfaces.IGestorPedidos;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import pedidos.modelos.Estado;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.ModeloComboClientes;
import pedidos.modelos.ModeloComboEstados;
import pedidos.modelos.ModeloTablaProductoDelPedido;
import pedidos.modelos.Pedido;
import pedidos.modelos.ProductoDelPedido;
import pedidos.vistas.VentanaAMPedido;
import pedidos.vistas.VentanaPedidos;
import usuarios.modelos.Cliente;
/**
 *
 * @author MARYPAZ
 */
public class ControladorAMPedido implements IControladorAMPedido {
    private IGestorPedidos gestorPedidos = GestorPedidos.instanciar();
    private VentanaAMPedido ventana;
    private boolean esModificar;
    private Pedido pedidoAModificar;
    private List<ProductoDelPedido> productosDelPedido = new ArrayList();
    private ModeloTablaProductoDelPedido tablaProductos;

    /**
     * Crea una nueva instancia del controlador para el alta o modificación de un pedido,
     * inicializando la ventana modal, los modelos de desplegables de clientes y estados,
     * y la tabla de productos según se trate de un pedido nuevo o existente.
     * @param ventanaPadre la ventana de gestión de pedidos que actúa como ventana padre.
     * @param pedidoAModificar el pedido a modificar o null si se va a crear uno nuevo.
     */
    public ControladorAMPedido(VentanaPedidos ventanaPadre, Pedido pedidoAModificar) {
        this.ventana = new VentanaAMPedido(ventanaPadre,this);
        this.ventana.asignarComboClientes(new ModeloComboClientes());
        this.ventana.asignarComboEstados(new ModeloComboEstados());
        
        if(pedidoAModificar != null){
            this.esModificar=true;
            this.pedidoAModificar=pedidoAModificar;
            if(pedidoAModificar.verProductos()!=null){
                this.productosDelPedido=new ArrayList<>(pedidoAModificar.verProductos());
            }
            this.ventana.llenarVentanaModificar(pedidoAModificar);
            this.ventana.setTitle(TITULO_MODIFICAR);
        }else{
            this.esModificar=false;
            this.ventana.prepararVentanaNuevo();
            this.ventana.setTitle(TITULO_NUEVO);
        }
        this.tablaProductos=new ModeloTablaProductoDelPedido(this.productosDelPedido);
        this.ventana.asignarModeloTabla(this.tablaProductos);
        this.ventana.setLocationRelativeTo(null);
        this.ventana.setVisible(true);
    }
    
    
    
    @Override
    public void btnAgregarClic(ActionEvent evt) {
        IControladorAMProductoDelPedido controladorProd = new ControladorAMProductoDelPedido (this.ventana,this.productosDelPedido,null);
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
        IControladorAMProductoDelPedido controladorProd = new ControladorAMProductoDelPedido(this.ventana, this.productosDelPedido,seleccionado);
        this.tablaProductos.refrescar();
    }

    @Override
    public void btnQuitarClic(ActionEvent evt) {
        int fila = ventana.verFilaSeleccionada();
        if(fila<0){
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un producto del pedido para quitar.", "Quitar producto", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int opcion =JOptionPane.showConfirmDialog(this.ventana, IControladorAMProductoDelPedido.MENSAJE_CONFIRMACION, "Confirmar", JOptionPane.YES_NO_OPTION);
        if(opcion == JOptionPane.YES_OPTION){
            ProductoDelPedido seleccionado = this.tablaProductos.verProductoDelPedidoPorFila(fila);
            this.productosDelPedido.remove(seleccionado);
            this.tablaProductos.refrescar();
        }
    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {
        Cliente cliente = this.ventana.verCliente();
        Estado estado = this.ventana.verEstado();
        String resultado; 
        String titulo;
        
        if(!this.esModificar){
            titulo=TITULO_NUEVO;
            resultado=this.gestorPedidos.crearPedido(LocalDate.now(), LocalTime.now(), this.productosDelPedido, cliente);
        }else{
            titulo=TITULO_MODIFICAR;
            resultado=this.gestorPedidos.modificarPedido(this.pedidoAModificar, this.productosDelPedido, estado);
        }
        
        if(resultado.equals(IGestorPedidos.EXITO)){
            this.ventana.dispose();
        }else{
            JOptionPane.showMessageDialog(this.ventana, resultado, titulo, JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.ventana.dispose();    
    }
    
}
