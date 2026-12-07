/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import interfaces.IControladorAMProducto;
import interfaces.IControladorProductos;
import interfaces.IGestorProductos;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.List;
import javax.swing.JOptionPane;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;
import productos.vistas.ModeloTablaProductos;
import productos.vistas.VentanaProductos;

/**
 *
 * @author estudiante
 */
public class ControladorProductos implements IControladorProductos {

    private VentanaProductos ventana;
    private IGestorProductos gestor;
    private List<Producto> listaProductos;
    private ModeloTablaProductos modelo;

    public ControladorProductos(Frame ventanaPadre) {
        gestor = GestorProductos.instanciar();
        ventana = new VentanaProductos(ventanaPadre, true);
        ventana.asignarControlador(this);
        listaProductos = gestor.menu();
        modelo = new ModeloTablaProductos(listaProductos);
        ventana.asignarModeloTablaProducto(modelo);
        this.ventana.setLocationRelativeTo(null);
        this.ventana.setTitle(TITULO_VENTANA);
        this.ventana.setResizable(false);
        this.ventana.setVisible(true);
    }

    @Override
    public void btnBuscarClic(ActionEvent evt) {
        List<Producto> resultadoBusqueda = gestor.buscarProductos(this.ventana.obtenerDescripcion());
        modelo = new ModeloTablaProductos(resultadoBusqueda);
        this.ventana.asignarModeloTablaProducto(modelo);
    }

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        IControladorAMProducto controlador = new ControladorAMProducto(this.ventana, true);
        List<Producto> listaProductos = gestor.menu();
        modelo.actualizarTabla(listaProductos);
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        Producto productoSeleccionado = this.ventana.obtenerProductoSeleccionado();
        List<Producto> listaProductos = gestor.menu();
        
        if (productoSeleccionado == null) {
            JOptionPane.showMessageDialog(this.ventana,"Debe seleccionar un producto para modificar","Productos",JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        IControladorAMProducto controlador = new ControladorAMProducto(this.ventana, productoSeleccionado);
        this.modelo.actualizarTabla(listaProductos);
    }

    @Override
    public void btnBorrarClic(ActionEvent evt) {
        Producto productoSeleccionado = this.ventana.obtenerProductoSeleccionado();
        List<Producto> listaProductos = gestor.menu();
        if (productoSeleccionado == null) {
            JOptionPane.showMessageDialog(this.ventana,"Debe seleccionar un producto para borrar","Productos",JOptionPane.WARNING_MESSAGE);            
            return;
        }
        int opcAceptar = JOptionPane.showConfirmDialog(
                this.ventana,
                MENSAJE_CONFIRMACION,
                TITULO_VENTANA,
                JOptionPane.YES_NO_OPTION);

        if (opcAceptar == JOptionPane.YES_OPTION) {
            String resultado = gestor.borrarProducto(productoSeleccionado);
            if (!IGestorProductos.EXITO.equals(resultado)) {
                JOptionPane.showMessageDialog(this.ventana,resultado,"Productos",JOptionPane.WARNING_MESSAGE);
        }            
            this.modelo.actualizarTabla(listaProductos);
        } 

    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }

    @Override
    public void txtDescripcionPresionarEnter(KeyEvent evt) {
    }
}
