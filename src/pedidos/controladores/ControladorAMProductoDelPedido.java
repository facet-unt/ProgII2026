/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.controladores;

import interfaces.IControladorAMProductoDelPedido;
import interfaces.IGestorPedidos;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;
import pedidos.modelos.GestorPedidos;
import pedidos.modelos.ProductoDelPedido;
import pedidos.vistas.VentanaAMPedido;
import pedidos.vistas.VentanaAMProductoDelPedido;

/**
 *
 * @author 1
 */
public class ControladorAMProductoDelPedido implements IControladorAMProductoDelPedido {
   
    
    private final IGestorPedidos gestor;
    private final VentanaAMProductoDelPedido vista;
    private final List<ProductoDelPedido> pdpLista; 

    
    public ControladorAMProductoDelPedido(VentanaAMPedido ventana, List<ProductoDelPedido> pdp) {
        this.gestor = GestorPedidos.instanciar();
        this.pdpLista = pdp;
        this.vista = new VentanaAMProductoDelPedido(ventana, this);
    }

    public void mostrar(){
        vista.setVisible(true);
    }
    public void mostrarMod(ProductoDelPedido p){
        vista.modificarProductoDelPedido(p);
        vista.setVisible(true);
    }    
    
    @Override
    public void btnAceptarClic(ActionEvent evt) {
        int cantidad = Integer.parseInt(vista.obtenerCantidad());
        if(cantidad <= 0){
            vista.mostrarMensaje("Debe haber una cantidad positiva de productos");
            return;
        }
        ProductoDelPedido pdp = new ProductoDelPedido(vista.obtenerProducto(), cantidad); 
        for (ProductoDelPedido p : pdpLista)
            if (p.equals(pdp)) p.asignarCantidad(pdp.verCantidad());        
        if(!pdpLista.contains(pdp)) pdpLista.add(pdp);
        vista.dispose();
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        vista.dispose();
    }
    
}
