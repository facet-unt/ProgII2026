/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMProductoDelPedido;
import java.awt.Dialog;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;
import pedidos.modelos.ModeloComboProductos;
import pedidos.modelos.ProductoDelPedido;
import pedidos.vistas.VentanaAMProductoDelPedido;

/**
 *
 * @author tobias150
 */
public class ControladorAMProductoDelPedido implements IControladorAMProductoDelPedido{
    private VentanaAMProductoDelPedido ventana;
    private ProductoDelPedido productoAModificar;
    private List<ProductoDelPedido> lista = new ArrayList<>();

    public ControladorAMProductoDelPedido(Dialog ventanaPadre) {
        this.ventana = new VentanaAMProductoDelPedido(ventanaPadre, this);
        this.ventana.setLocationRelativeTo(null);
        this.ventana.asignarModeloComboProductos(new ModeloComboProductos());
        this.ventana.setTitle(TITULO_VENTANA);
        this.ventana.setVisible(true);
    }
    
    
    
    @Override
    public void btnAceptarClic(ActionEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.ventana.dispose();
    }
    
}
