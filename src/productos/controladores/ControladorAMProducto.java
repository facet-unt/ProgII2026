/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import interfaces.IControladorAMProducto;
import interfaces.IGestorProductos;
import java.awt.event.ActionEvent;
import productos.modelos.Categoria;
import productos.modelos.Estado;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;
import productos.vistas.VentanaAMProducto;
import productos.vistas.VentanaProductos;

/**
 *
 * @author Usuario
 */
public class ControladorAMProducto implements IControladorAMProducto {
    private VentanaAMProducto ventana;
    private final IGestorProductos gestor = GestorProductos.instanciar();
    private final Producto productoAModificar; 
   
    public ControladorAMProducto (VentanaProductos ventanaPadre, Producto productoAModificar) {
        this.productoAModificar = productoAModificar;
//        this.ventana = new VentanaAMProducto(ventanaPadre, this);
    }
    
    public void btnAceptarClic(ActionEvent evt){
        
    }
    
    public void btnCancelarClic(ActionEvent evt){
        
    }
}
