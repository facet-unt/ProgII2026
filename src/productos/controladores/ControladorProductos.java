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
import javax.swing.ListSelectionModel;
import productos.modelos.GestorProductos;
import productos.modelos.ModeloTablaProductos;
import productos.modelos.Producto;
import productos.vistas.VentanaProductos;

/**
 *
 * @author Arebalo
 */
public class ControladorProductos implements IControladorProductos{
    private VentanaProductos ventana;
    private ModeloTablaProductos modeloTabla;

    public ControladorProductos(Frame ventanaPadre) {
        this.ventana = new VentanaProductos(ventanaPadre, this);
        this.ventana.setTitle(TITULO_VENTANA);

        IGestorProductos gp = GestorProductos.instanciar();
        this.modeloTabla = new ModeloTablaProductos(gp.menu());
        this.ventana.verTablaProductos().setModel(this.modeloTabla);
        this.ventana.verTablaProductos().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setVisible(true);
    }

    private void refrescarTabla() {
        IGestorProductos gp = GestorProductos.instanciar();
        String filtro = this.ventana.verTxtDescripcion().getText();
        List<Producto> lista = gp.buscarProductos(filtro);
        this.modeloTabla.actualizar(lista);
    }

    private Producto obtenerProductoSeleccionado() {
        int fila = this.ventana.verTablaProductos().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un producto", TITULO_VENTANA, JOptionPane.WARNING_MESSAGE);
            return null;
        }
        return this.modeloTabla.verProducto(fila);
    }

    @Override
    public void btnBuscarClic(ActionEvent evt) {
        this.refrescarTabla();
    }

    @Override
    public void txtDescripcionPresionarEnter(KeyEvent evt) {
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            this.refrescarTabla();
        }
    }

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        IControladorAMProducto camp = new ControladorAMProducto(this.ventana, null);
        this.refrescarTabla();
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        Producto seleccionado = this.obtenerProductoSeleccionado();
        if (seleccionado != null) {
            IControladorAMProducto camp = new ControladorAMProducto(this.ventana, seleccionado);
            this.refrescarTabla();
        }
    }

    @Override
    public void btnBorrarClic(ActionEvent evt) {
        Producto seleccionado = this.obtenerProductoSeleccionado();
        if (seleccionado != null) {
            int opcion = JOptionPane.showConfirmDialog(
                    this.ventana,
                    MENSAJE_CONFIRMACION,
                    TITULO_VENTANA,
                    JOptionPane.YES_NO_OPTION
            );
            if (opcion == JOptionPane.YES_OPTION) {
                IGestorProductos gp = GestorProductos.instanciar();
                String resultado = gp.borrarProducto(seleccionado);
                JOptionPane.showMessageDialog(this.ventana, resultado, TITULO_VENTANA, JOptionPane.INFORMATION_MESSAGE);
                this.refrescarTabla();
            }
        }
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }
}
