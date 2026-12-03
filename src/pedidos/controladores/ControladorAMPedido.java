/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMPedido;
import interfaces.IGestorPedidos;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.LocalTime;
import pedidos.modelos.Estado;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.ModeloComboPedido;
import pedidos.modelos.ModeloTablaProductoDelPedido;
import pedidos.vistas.VentanaAMPedido;
import pedidos.vistas.VentanaPedidos;

/**
 *
 * @author tinytuber2
 */
public class ControladorAMPedido implements IControladorAMPedido{
    private VentanaAMPedido vista;
    private final IGestorPedidos gp = GestorPedidos.instanciar();
    
    public ControladorAMPedido(VentanaPedidos vista){
        this.vista = new VentanaAMPedido(vista, this);
        this.iniciarVista();
    }
    
    public void iniciarVista(){
          if (this.vista != null){
            this.vista.setTitle(TITULO_NUEVO);
            this.vista.asignarModeloTabla(new ModeloTablaProductoDelPedido());
            this.vista.asignarComboClientes(new ModeloComboPedido());
            this.vista.asignarEstado(Estado.CREADO);
            this.vista.asignarFecha(LocalDate.now());
            this.vista.asignarHora(LocalTime.now());
            this.vista.asignarTxtNumero(gp.verPedidos().size() +1 );
            this.vista.setLocationRelativeTo(null);
            this.vista.setVisible(true);
        }
    }
    
    @Override
    public void btnAgregarClic(ActionEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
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
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
