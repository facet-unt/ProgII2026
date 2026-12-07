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
import javax.swing.JOptionPane;
import principal.vistas.VentanaPrincipal;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;
import productos.vistas.VentanaProductos;

/**
 *
 * @author Usuario
 */
public class ControladorProductos implements IControladorProductos {
    private VentanaProductos ventana;
    private ProductosTabla ModeloTabla = new ProductosTabla();
    private final IGestorProductos gestor = GestorProductos.instanciar();

    public ControladorProductos(VentanaPrincipal ventanaPadre) {
        this.ventana = new VentanaProductos(ventanaPadre, this);
        this.ventana.asignarModelo(this.ModeloTabla);
        this.ModeloTabla.verProductos(gestor.menu());
        this.ventana.setLocationRelativeTo(null);
        this.ventana.setVisible(true);
    }
    
    @Override
    public void btnBuscarClic(ActionEvent evt){
        actualizarTabla();
    }
    
    @Override
    public void btnNuevoClic(ActionEvent evt){
        IControladorAMProducto ControlDeAlta = new ControladorAMProducto(this.ventana, null);
        actualizarTabla();
    }
    
    @Override
    public void btnModificarClic(ActionEvent evt){
        Producto seleccionado = ventana.ObtenerProductos();
        if (seleccionado == null){
            JOptionPane.showMessageDialog(null,
            gestor.PRODUCTO_INEXISTENTE,
            "ERROR",
            JOptionPane.ERROR_MESSAGE);
        }
        new ControladorAMProducto(this.ventana, seleccionado);
    }
    
    @Override
    public void btnBorrarClic(ActionEvent evt){
        Producto seleccionado = ventana.ObtenerProductos();
        if (seleccionado == null){
            JOptionPane.showMessageDialog(null,
            gestor.PRODUCTO_INEXISTENTE,
            "ERROR",
            JOptionPane.ERROR_MESSAGE);
        }
        int opcion = JOptionPane.showOptionDialog(null,
        MENSAJE_CONFIRMACION,
        TITULO_VENTANA, JOptionPane.YES_NO_OPTION,
        JOptionPane.QUESTION_MESSAGE, null,
        new Object[] {"Sí", "No"}, "No");
        gestor.borrarProducto(seleccionado);
        actualizarTabla();
    }
    
    @Override
    public void btnVolverClic(ActionEvent evt){
        ventana.dispose();
    }
    
    @Override
    public void txtDescripcionPresionarEnter(KeyEvent evt){
        if(evt.getKeyCode() == KeyEvent.VK_ENTER){
            actualizarTabla();
        }
    }
    
    private void actualizarTabla(){
        String filtro = ventana.verDescripcionBuscada();
        ModeloTabla.verProductos(gestor.buscarProductos(filtro));
    }
}
