/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMPedido;
import interfaces.IControladorAMProductoDelPedido;
import static interfaces.IControladorAMProductoDelPedido.MENSAJE_CONFIRMACION;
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
import pedidos.modelos.EstadoPedido;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.ModeloComboClientes;
import pedidos.modelos.ModeloComboEstadoPedidos;
import pedidos.modelos.ModeloTablaProductoDelPedido;
import pedidos.modelos.Pedido;
import pedidos.modelos.ProductoDelPedido;
import pedidos.vistas.VentanaAMPedidos;
import usuarios.modelos.Cliente;

/**
 *
 * @author tobias150
 */
public class ControladorAMPedido implements IControladorAMPedido{
    private VentanaAMPedidos ventana;
    private IGestorPedidos gpd = GestorPedidos.instanciar();
    private Pedido unPedido;
    private List<ProductoDelPedido> listado = new ArrayList<>();
    private final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");
    
    public ControladorAMPedido(Dialog ventanaPadre){
        this(ventanaPadre, null);
    }
    
    public ControladorAMPedido(Dialog ventanaPadre, Pedido pedido){
        this.ventana = new VentanaAMPedidos(ventanaPadre, this);
        this.unPedido = pedido;
        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.asignarModeloComboEstado(new ModeloComboEstadoPedidos());
        this.ventana.asignarModeloTablaProductoDelPedido(new ModeloTablaProductoDelPedido());
        this.ventana.asignarModeloComboClientes(new ModeloComboClientes());
        
        if(pedido == null){
            this.ventana.setTitle(TITULO_NUEVO);
            Pedido nuevoPedido = gpd.crearPedido();
            this.ventana.cargarDatosNuevoPedido(nuevoPedido);
        }
        else{
            this.ventana.setTitle(TITULO_MODIFICAR);
            this.ventana.cargarDatosPedido(pedido);
            this.listado = new ArrayList<>(pedido.verListaPedidos());
            this.ventana.refrescarTabla(listado);
        }

        this.ventana.setVisible(true);
    }
    
    @Override
    public void btnAgregarClic(ActionEvent evt) {
        IControladorAMProductoDelPedido campdp = new ControladorAMProductoDelPedido(this.ventana,this.listado, null);
        this.ventana.refrescarTabla(this.listado);
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
//        ProductoDelPedido productoPedido = this.ventana.obtenerProductoPedidoSeleccionado();
//        
//        if(productoPedido != null){
//            IControladorAMProductoDelPedido campdp = new ControladorAMProductoDelPedido(this.ventana, this.listado, productoPedido);     
//            this.ventana.refrescarTabla(listado);
//        }
          ProductoDelPedido productoPedido = this.ventana.obtenerProductoPedidoSeleccionado();
    if (productoPedido == null) {
        JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un producto de la lista", this.ventana.getTitle(), JOptionPane.WARNING_MESSAGE);
        return;
    }
    IControladorAMProductoDelPedido campdp = new ControladorAMProductoDelPedido(this.ventana, this.listado, productoPedido);
    this.ventana.refrescarTabla(this.listado);  
    }

    @Override
    public void btnQuitarClic(ActionEvent evt) {
        ProductoDelPedido seleccionado = this.ventana.obtenerProductoPedidoSeleccionado();
        if (seleccionado != null) {
            int opcion = JOptionPane.showConfirmDialog(
                    this.ventana,
                    MENSAJE_CONFIRMACION,
                    this.ventana.getTitle(),
                    JOptionPane.YES_NO_OPTION
            );
            if (opcion == JOptionPane.YES_OPTION) {
                this.listado.remove(seleccionado);
                this.ventana.refrescarTabla(listado);
            }
        }
    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {
        String resultado;

            if (this.unPedido == null) {
                LocalDate fecha;
                try {
                    fecha = LocalDate.parse(this.ventana.obtenerFecha(), FORMATO_FECHA);
                } catch (DateTimeParseException e) {
                    JOptionPane.showMessageDialog(this.ventana, IGestorPedidos.ERROR_FECHA, this.ventana.getTitle(), JOptionPane.ERROR_MESSAGE);
                    return;
                }

                LocalTime hora;
                try {
                    hora = LocalTime.parse(this.ventana.obtenerHora(), FORMATO_HORA);
                } catch (DateTimeParseException e) {
                    JOptionPane.showMessageDialog(this.ventana, IGestorPedidos.ERROR_HORA, this.ventana.getTitle(), JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Cliente cliente = (Cliente) this.ventana.obtenerCliente();
                resultado = gpd.crearPedido(fecha, hora, this.listado, cliente);
            } 
            else {
                EstadoPedido estado = (EstadoPedido) this.ventana.obtenerEstado();
                resultado = gpd.modificarPedido(this.unPedido, this.listado, estado);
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
