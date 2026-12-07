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
 * @author LUCRECIA
 */
public class ControladorProductos implements IControladorProductos{
    private IGestorProductos gp = GestorProductos.instanciar();
    private VentanaProductos ventana;
    private ModeloTablaProductos tabla = new ModeloTablaProductos(gp);

    public ControladorProductos(VentanaPrincipal ventanaPadre) {
        ventana = new VentanaProductos(ventanaPadre, this);
        ventana.asignarModeloTabla(tabla);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
    
    /**
     * Consigue el texto en la barra de busqueda y actualiza la tabla 
     * para mostrar los productos con descripcion coincidente
     * Cuando la barra esta vacía, refresca la tabla para mostrar modificaciones
     */
    private void mostrarProductosBuscados(){ 
        String texto = ventana.verTextoDescripcion();
        String filtro = (texto !=null)? texto.trim() : "";
        List <Producto> productos = gp.buscarProductos(filtro);
        tabla.ProductosBuscados(productos);
    }

    @Override
     /**
     * Consigue el texto en la barra de busqueda y actualiza la tabla 
     * para mostrar los productos con descripcion coincidente
     * Cuando la barra esta vacía, refresca la tabla para mostrar modificaciones
     */
    public void btnBuscarClic(ActionEvent evt) {
        this.mostrarProductosBuscados();
    }

    @Override
    /**
     * Abre una ventana para crear un producto
     */
    public void btnNuevoClic(ActionEvent evt) {
        IControladorAMProducto controladorAM = new ControladorAMProducto(this.ventana, null);
        this.mostrarProductosBuscados();
    }

    @Override
    /**
     * Abre una ventana para modificar el producto seleccionado
     */
    public void btnModificarClic(ActionEvent evt) {
        int fila = ventana.verFilaSeleccionada();  
        if (fila<0){
            JOptionPane.showMessageDialog(this.ventana,"Debe seleccionar un producto para modificar.","Modificar producto",JOptionPane.WARNING_MESSAGE);
            return;
        }
        Producto productoSeleccionado = tabla.verProductoPorFila(fila);
        IControladorAMProducto controladorAM= new ControladorAMProducto (this.ventana, productoSeleccionado);
        this.mostrarProductosBuscados();
    }

    @Override
    /**
     * Elimina el producto seleccionado
     */
    public void btnBorrarClic(ActionEvent evt) {
        int fila = ventana.verFilaSeleccionada();  
         if (fila<0){
            JOptionPane.showMessageDialog(this.ventana,"Debe seleccionar un producto para borrar.","Borrar producto",JOptionPane.WARNING_MESSAGE);
            return;
        }
        int opcion = JOptionPane.showConfirmDialog(this.ventana, "¿Desea borrar el producto seleccionado?","Confirmar borrado",JOptionPane.YES_NO_OPTION);
        
        if(opcion==JOptionPane.YES_OPTION) {
            Producto productoSeleccionado = tabla.verProductoPorFila(fila);
            String resultado= gp.borrarProducto(productoSeleccionado);
            if(resultado.equals(IGestorProductos.EXITO_BORRAR)){
                this.mostrarProductosBuscados();
            }else {
                JOptionPane.showMessageDialog(this.ventana, resultado, "Error al borrar producto", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    @Override
    /**
     * Cierra la ventana
     */
    public void btnVolverClic(ActionEvent evt) {
        ventana.dispose();
    }

    @Override
     /**
     * Si se presiona la tecla enter,
     * Consigue el texto en la barra de busqueda y actualiza la tabla 
     * para mostrar los productos con descripcion coincidente
     * Cuando la barra esta vacía, refresca la tabla para mostrar modificaciones
     */
    public void txtDescripcionPresionarEnter(KeyEvent evt) {
        if(evt.getKeyCode() == KeyEvent.VK_ENTER)
        this.mostrarProductosBuscados();
    }
    
    
    
}
