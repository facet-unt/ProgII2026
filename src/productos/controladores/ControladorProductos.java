/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.List;
import javax.swing.JOptionPane;
import interfaces.IControladorProductos;
import interfaces.IGestorProductos;
import javax.swing.JFrame;
import productos.interfaces.IControladorDLProductoConfirmar;
import productos.interfaces.IControladorMDProducto;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;
import productos.modelos.ModeloTablaProductos;
import productos.vistas.VentanaDLProductoConfirmar;
import productos.vistas.VentanaMDProducto;
import productos.vistas.VentanaNWProducto;
import productos.vistas.VentanaProductos;

/**
 *
 * @author tinytuber2
 */
public class ControladorProductos implements IControladorProductos{
    private  VentanaProductos vista;
    private final IGestorProductos gprod = GestorProductos.instanciar();    
    
    public ControladorProductos(JFrame ventanaPadre) {
        this.vista = new VentanaProductos(ventanaPadre,this);
        this.iniciarVista();
    }
    
    public void iniciarVista() {
        vista.setTitle(TITULO_VENTANA);
        vista.asignarModeloTabla(new ModeloTablaProductos(gprod.menu()));
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }
    
    
    @Override
    public void btnBuscarClic(ActionEvent evt) {
        filtrarPorDescripcion();
    }

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        VentanaNWProducto vnw  = new VentanaNWProducto(vista);
        ControladorNWProducto controlNW = new ControladorNWProducto(vnw);
        vnw.asignarControlador(controlNW);
        controlNW.iniciarVista();
        this.vista.verModeloTabla().actualizarLista();
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        Producto seleccionado = vista.verProductoSeleccionado();
        if (seleccionado == null) {
            this.mostrarAvisoSeleccion("Selecciona un producto para modificar.");
            return;
        }

        VentanaMDProducto vmd = new VentanaMDProducto(vista);
        IControladorMDProducto ctrl = (IControladorMDProducto) new ControladorMDProducto(vmd, seleccionado);
        vmd.asignarControlador(ctrl);
        ctrl.iniciarVista();
        this.actualizarTabla();
    }

    @Override
    public void btnBorrarClic(ActionEvent evt) {
        Producto seleccionado = vista.verProductoSeleccionado();
        if (seleccionado == null) {
            mostrarAvisoSeleccion("Selecciona un producto para borrar.");
            return;
        }
        VentanaDLProductoConfirmar vdl = new VentanaDLProductoConfirmar(this.vista);
        IControladorDLProductoConfirmar ctrl = new ControladorDLProductoConfirmar(vdl, seleccionado);
        vdl.asignarControlador(ctrl);
        ctrl.iniciarVista();
        this.actualizarTabla();
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        vista.dispose();
    }

    @Override
    public void txtDescripcionPresionarEnter(KeyEvent evt) {
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            filtrarPorDescripcion();
        }
    }
    
    private void filtrarPorDescripcion() {
        String texto = vista.verTextoDescripcion().trim().toLowerCase();
        List<Producto> todos = gprod.menu();

        if (texto.isEmpty()) {
            vista.verModeloTabla().actualizarLista(todos);
            return;
        }
    
        //Esto lo hizo la Ia, hay que comprenderlo aun
        List<Producto> filtrados = todos.stream()
            .filter(p -> p.verDescripcion() != null
                    && p.verDescripcion().toLowerCase().contains(texto))
            .toList();

        vista.verModeloTabla().actualizarLista(filtrados);
    }

    private void actualizarTabla() {
        vista.verModeloTabla().actualizarLista(this.gprod.menu());
    }

    private void mostrarAvisoSeleccion(String mensaje) {
        JOptionPane.showMessageDialog(vista, mensaje, "Aviso", JOptionPane.WARNING_MESSAGE);
    }
}

