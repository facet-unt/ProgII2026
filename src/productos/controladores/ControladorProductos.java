/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import interfaces.IControladorAMProducto;
import interfaces.IControladorProductos;
import interfaces.IGestorProductos;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import principal.vistas.VentanaPrincipal;
import productos.modelos.GestorProductos;
import productos.modelos.ModeloTablaProductos;
import productos.modelos.Producto;
import productos.vistas.VentanaProductos;

/**
 *
 * @author tobias150
 */
public class ControladorProductos implements IControladorProductos{
    private VentanaProductos ventana;
    private IGestorProductos gp = GestorProductos.instanciar();
    
    
    public ControladorProductos(VentanaPrincipal ventanaPadre){
        this.ventana = new VentanaProductos(ventanaPadre, this);
        this.ventana.setLocationRelativeTo(null);
        this.ventana.asignarModeloTablaProductos(new ModeloTablaProductos());
        this.ventana.setTitle(TITULO_VENTANA);
        this.ventana.refrescarTabla();
        this.ventana.setVisible(true);
    }

    @Override
    public void btnBuscarClic(ActionEvent evt) {       
        String descripcion = this.ventana.obtenerDescripcion();
        List<Producto> productosBuscados = new ArrayList<>();
        
        if(!descripcion.isEmpty()){
            productosBuscados = gp.buscarProductos(descripcion);
        }
        
        this.ventana.refrescarTablaPorDescripcion(productosBuscados);
    }

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        IControladorAMProducto cpam = new ControladorAMProductos(this.ventana);
        this.ventana.refrescarTabla();
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        Producto productoAModificar = this.ventana.obtenerProductoSeleccionado();
        
        if(productoAModificar == null){
            JOptionPane.showMessageDialog(ventana, "Debe seleccionar un producto de la lista.");
            return;
        }
       
        IControladorAMProducto camp = new ControladorAMProductos(this.ventana, productoAModificar);
        this.ventana.refrescarTabla();
    }

    @Override
    public void btnBorrarClic(ActionEvent evt) {
        
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }

    @Override
    public void txtDescripcionPresionarEnter(KeyEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
