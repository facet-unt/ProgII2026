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
import java.util.List;
import javax.swing.JOptionPane;
import principal.vistas.VentanaPrincipal;
import productos.modelos.GestorProductos;
import productos.modelos.ModeloTablaProductos;
import productos.modelos.Producto;
import productos.vistas.VentanaProductos;

/**
 *
 * @author ramayo
 */
public class ControladorProductos implements IControladorProductos{
    private VentanaProductos ventana;
     private IGestorProductos gestorProductos;

    public ControladorProductos(VentanaPrincipal ventanaPadre) {
        this.gestorProductos = GestorProductos.instanciar();
        this.ventana = new VentanaProductos(ventanaPadre, this);
        this.ventana.cargarTabla(this.gestorProductos.menu());
        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setVisible(true);
    }
    
    @Override
    public void btnBuscarClic(ActionEvent evt) {
        String descripcion = this.ventana.verTextoBusqueda();
        List<Producto> resultado = this.gestorProductos.buscarProductos(descripcion);
        this.ventana.cargarTabla(resultado);
    }

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        IControladorAMProducto controladorAM = new ControladorAMProducto(this.ventana, null);
        this.ventana.cargarTabla(this.gestorProductos.menu());
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        int fila = this.ventana.verTablaProductos().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un producto para modificar", TITULO_VENTANA, JOptionPane.WARNING_MESSAGE);
            return;
        }
        ModeloTablaProductos modelo = (ModeloTablaProductos) this.ventana.verTablaProductos().getModel();
        Producto productoSeleccionado = modelo.verProducto(fila);
        IControladorAMProducto controladorAM = new ControladorAMProducto(this.ventana, productoSeleccionado);
        this.ventana.cargarTabla(this.gestorProductos.buscarProductos(productoSeleccionado.verDescripcion()));
    }

    @Override
    public void btnBorrarClic(ActionEvent evt) {
        int fila = this.ventana.verTablaProductos().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un producto para borrar", TITULO_VENTANA, JOptionPane.WARNING_MESSAGE);
            return;
        }
        int opcion = JOptionPane.showOptionDialog(
                this.ventana,
                MENSAJE_CONFIRMACION,
                TITULO_VENTANA,
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                new Object[]{"Si", "No"},
                "No");
        if (opcion == 0) {
            ModeloTablaProductos modelo = (ModeloTablaProductos) this.ventana.verTablaProductos().getModel();
            Producto usuarioSeleccionado = modelo.verProducto(fila);
            String resultado = this.gestorProductos.borrarProducto(usuarioSeleccionado);
            JOptionPane.showMessageDialog(this.ventana, resultado, TITULO_VENTANA, JOptionPane.INFORMATION_MESSAGE);
            this.ventana.cargarTabla(this.gestorProductos.menu());
        }
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }

    @Override
    public void txtDescripcionPresionarEnter(KeyEvent evt) {
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            btnBuscarClic(null);
        }
    }
    
}
