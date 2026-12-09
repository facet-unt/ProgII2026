/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import javax.swing.JOptionPane;
import interfaces.IControladorProductos;
import interfaces.IGestorProductos;
import interfaces.IControladorAMProducto;
import javax.swing.JFrame;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;
import productos.modelos.ModeloTablaProductos;
import productos.vistas.VentanaMDProducto;
import productos.vistas.VentanaNWProducto;
import productos.vistas.VentanaProductos;

/**
 *
 * @author tinytuber2
 */
public class ControladorProductos implements IControladorProductos {

    private final VentanaProductos vista;
    private final IGestorProductos gestorProductos = GestorProductos.instanciar();

    public ControladorProductos(JFrame ventanaPadre) {
        this.vista = new VentanaProductos(ventanaPadre, this);
        this.iniciarVista();
    }

    public void iniciarVista() {
        vista.setTitle(TITULO_VENTANA);
        vista.asignarModeloTabla(new ModeloTablaProductos());
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnBuscarClic(ActionEvent evt) {
        filtrarPorDescripcion();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnNuevoClic(ActionEvent evt) {
        VentanaNWProducto vnw = new VentanaNWProducto(vista);
        IControladorAMProducto controlNW = new ControladorNWProducto(vnw);
        this.vista.verModeloTabla().actualizarLista();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnModificarClic(ActionEvent evt) {
        Producto seleccionado = vista.verProductoSeleccionado();
        if (seleccionado == null) {
            this.mostrarAvisoSeleccion("Selecciona un producto para modificar.");
            return;
        }

        VentanaMDProducto vmd = new VentanaMDProducto(vista);
        IControladorAMProducto ctrl = new ControladorMDProducto(vmd, seleccionado);
        this.actualizarTabla();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnBorrarClic(ActionEvent evt) {
        Producto seleccionado = vista.verProductoSeleccionado();
        if (seleccionado == null) {
            mostrarAvisoSeleccion("Selecciona un producto para borrar.");
            return;
        }
        int opcion = JOptionPane.showConfirmDialog(
                this.vista,
                MENSAJE_CONFIRMACION,
                TITULO_VENTANA,
                JOptionPane.YES_NO_OPTION
        );
        if (opcion == JOptionPane.YES_OPTION) {
            String resultado = this.gestorProductos.borrarProducto(seleccionado);
            if (!resultado.equals(IGestorProductos.EXITO_BORRAR)) {
                JOptionPane.showMessageDialog(this.vista, resultado, TITULO_VENTANA, JOptionPane.ERROR_MESSAGE);
            }
            this.actualizarTabla();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnVolverClic(ActionEvent evt) {
        vista.dispose();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void txtDescripcionPresionarEnter(KeyEvent evt) {
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            filtrarPorDescripcion();
        }
    }

    private void filtrarPorDescripcion() {
        String texto = vista.verTextoDescripcion().trim();
        if (texto.isEmpty()) {
            vista.verModeloTabla().actualizarLista(this.gestorProductos.menu());
        } else {
            vista.verModeloTabla().actualizarLista(this.gestorProductos.buscarProductos(texto));
        }
    }

    private void actualizarTabla() {
        vista.verModeloTabla().actualizarLista(this.gestorProductos.menu());
    }

    private void mostrarAvisoSeleccion(String mensaje) {
        JOptionPane.showMessageDialog(vista, mensaje, "Aviso", JOptionPane.WARNING_MESSAGE);
    }
}
