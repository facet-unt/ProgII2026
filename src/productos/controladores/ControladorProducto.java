/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import interfaces.IControladorProductos;
import interfaces.IGestorProductos;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import principal.vistas.VentanaPrincipal;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;
import productos.vistas.VentanaProducto;

/**
 *
 * @author Home
 */
public class ControladorProducto implements IControladorProductos {

    private IGestorProductos gestor;
    private final VentanaProducto vista;
    
    public ControladorProducto(VentanaPrincipal ventana) {
        this.gestor = GestorProductos.instanciar();
        this.vista = new VentanaProducto(ventana, this);
    }

    public void mostrar(){
        vista.cargarTabla(gestor.menu());
        vista.setVisible(true);
    }
    
    @Override
    public void btnBuscarClic(ActionEvent evt) {
        String descripcion = vista.obtenerDescripcion();
        if(descripcion.isEmpty() || descripcion.isBlank()){
            vista.cargarTabla(gestor.menu());            
        }
        else vista.cargarTabla(gestor.buscarProductos(descripcion));
    }

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        ControladorAMProducto controlAMProd = new ControladorAMProducto(vista);
        controlAMProd.mostrar();
        vista.cargarTabla(gestor.menu());
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        ControladorAMProducto controlAMProd = new ControladorAMProducto(vista);
        Producto p = vista.obtenerProductoSeleccionado();
        if (p == null) vista.mostrarMensaje("Seleccionar un producto");
        controlAMProd.mostrarMod(gestor.obtenerProducto(p.verCodigo()));
        vista.cargarTabla(gestor.menu());
        
    }

    @Override
    public void btnBorrarClic(ActionEvent evt) {
        Producto p = vista.obtenerProductoSeleccionado();
        if (vista.confirmar("Eliminar el producto " + p.verCodigo() + " ?")){
            gestor.borrarProducto(gestor.obtenerProducto(p.verCodigo()));
            vista.cargarTabla(gestor.menu());
        }    
        else vista.cargarTabla(gestor.menu());
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.vista.dispose();
    }

    @Override
    public void txtDescripcionPresionarEnter(KeyEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
