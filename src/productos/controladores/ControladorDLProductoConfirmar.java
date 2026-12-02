/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import productos.interfaces.IControladorDLProductoConfirmar;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;
import productos.vistas.VentanaDLProductoConfirmar;

/**
 *
 * @author tinytuber2
 */
public class ControladorDLProductoConfirmar implements IControladorDLProductoConfirmar{
    private VentanaDLProductoConfirmar vista;
    private Producto prod;
    
    public ControladorDLProductoConfirmar (VentanaDLProductoConfirmar vista, Producto prod){
        this.vista = vista;
        this.prod = prod;
    }
    
    public void iniciarVista(){
          if (this.vista != null){
            this.vista.setLocationRelativeTo(null);
            this.vista.setVisible(true);
        }
    }
    
    public void btnCancelarClic(){
        this.vista.dispose();
    }
    
    public void btnAceptarClic(){
        GestorProductos.instanciar().borrarProducto(this.prod);
        this.vista.dispose();
    }
}
