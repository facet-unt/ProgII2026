/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import interfaces.IControladorProductos;
import interfaces.IGestorProductos;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.List;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;
import productos.vistas.ModeloTablaProductos;
import productos.vistas.VentanaProductos;

/**
 *
 * @author estudiante
 */
public class ControladorProductos implements IControladorProductos{
    private VentanaProductos ventana;
    private IGestorProductos gestor;
    private List<Producto> listaProductos;
    
    public ControladorProductos(Frame ventanaPadre) {
        gestor = GestorProductos.instanciar();
        ventana = new VentanaProductos(ventanaPadre, true);
        ventana.asignarControlador(this);
        listaProductos = gestor.menu();
        ModeloTablaProductos modelo = new ModeloTablaProductos(listaProductos);
        ventana.asignarModeloTablaProducto(modelo);
        this.ventana.setLocationRelativeTo(null);
        this.ventana.setResizable(false);
        this.ventana.setVisible(true);
    }

    @Override
    public void btnBuscarClic(ActionEvent evt) {
        List<Producto> resultadoBusqueda = 
                gestor.buscarProductos(this.ventana.obtenerDescripcion());
        ModeloTablaProductos modelo = new ModeloTablaProductos(resultadoBusqueda);
        this.ventana.asignarModeloTablaProducto(modelo);
    }

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        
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
    }
}
