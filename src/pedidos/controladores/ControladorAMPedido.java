/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMPedido;
import interfaces.IControladorAMProductoDelPedido;
import interfaces.IGestorPedidos;
import java.awt.Dialog;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import javax.swing.JOptionPane;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.ModeloComboClientes;
import pedidos.modelos.ModeloComboEstadoPedidos;
import pedidos.modelos.ModeloTablaProductoDelPedido;
import pedidos.modelos.Pedido;
import pedidos.vistas.VentanaAMPedidos;

/**
 *
 * @author tobias150
 */
public class ControladorAMPedido implements IControladorAMPedido{
    private VentanaAMPedidos ventana;
    private IGestorPedidos gpd = GestorPedidos.instanciar();
    private Pedido unPedido;
    private final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("hh:mm");
    
    public ControladorAMPedido(Dialog ventanaPadre){
        this(ventanaPadre, null);
    }
    
    public ControladorAMPedido(Dialog ventanaPadre, Pedido pedido){
        this.ventana = new VentanaAMPedidos(ventanaPadre, this);
        this.unPedido = pedido;
        this.ventana.setLocationRelativeTo(null);
        this.ventana.asignarModeloComboEstado(new ModeloComboEstadoPedidos());
        this.ventana.asignarModeloTablaProductoDelPedido(new ModeloTablaProductoDelPedido());
        this.ventana.asignarModeloComboClientes(new ModeloComboClientes());
        
        if(pedido == null){
            this.ventana.setTitle(TITULO_NUEVO);
            this.ventana.bloquearEstadoPedido();
        }
        else{
            this.ventana.setTitle(TITULO_MODIFICAR);
            this.ventana.cargarDatosPedido(pedido);
        }

        this.ventana.setVisible(true);
    }
    
    @Override
    public void btnAgregarClic(ActionEvent evt) {
        IControladorAMProductoDelPedido campdp = new ControladorAMProductoDelPedido(this.ventana);
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void btnQuitarClic(ActionEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {
        String respuesta;
        
        try{
            LocalDate fecha = LocalDate.parse(this.ventana.obtenerFecha(), FORMATO_FECHA);
        }
        catch(DateTimeParseException e){
            JOptionPane.showMessageDialog(this.ventana, IGestorPedidos.ERROR_FECHA, "ERROR", JOptionPane.ERROR_MESSAGE);            
        }
        
        try{
            LocalTime hora = LocalTime.parse(this.ventana.obtenerHora(), FORMATO_HORA);           
        }
        catch(DateTimeParseException e){
                JOptionPane.showMessageDialog(this.ventana, IGestorPedidos.ERROR_HORA, "ERROR", JOptionPane.ERROR_MESSAGE);            
        }
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.ventana.dispose();
    }
    
}
