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
    private IGestorProductos gestorProductos = GestorProductos.instanciar();
    private VentanaProductos ventana;
    private ModeloTablaProductos tabla = new ModeloTablaProductos(gestorProductos);

    /**
     * Crea una nueva instancia del controlador de productos, inicializando
     * la ventana modal, asignando el modelo de tabla y haciéndola visible.
     * @param ventanaPadre la ventana principal de la aplicación que actúa como ventana padre.
     */
    public ControladorProductos(VentanaPrincipal ventanaPadre) {
        ventana = new VentanaProductos(ventanaPadre, this);
        ventana.asignarModeloTabla(tabla);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
    
    /**
     * Obtiene el texto ingresado en la barra de búsqueda y actualiza la tabla
     * con los productos cuya descripción coincide. Si el campo está vacío,
     * refresca la tabla mostrando todos los productos disponibles.
     */
    private void mostrarProductosBuscados(){ 
        String texto = ventana.verTextoDescripcion();
        String filtro = (texto !=null)? texto.trim() : "";
        List <Producto> productos = gestorProductos.buscarProductos(filtro);
        tabla.ProductosBuscados(productos);
    }

    @Override
    public void btnBuscarClic(ActionEvent evt) {
        this.mostrarProductosBuscados();
    }

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        IControladorAMProducto controladorAM = new ControladorAMProducto(this.ventana, null);
        this.mostrarProductosBuscados();
    }

    @Override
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
    public void btnBorrarClic(ActionEvent evt) {
        int fila = ventana.verFilaSeleccionada();  
         if (fila<0){
            JOptionPane.showMessageDialog(this.ventana,"Debe seleccionar un producto para borrar.","Borrar producto",JOptionPane.WARNING_MESSAGE);
            return;
        }
        int opcion = JOptionPane.showConfirmDialog(this.ventana, "¿Desea borrar el producto seleccionado?","Confirmar borrado",JOptionPane.YES_NO_OPTION);
        
        if(opcion==JOptionPane.YES_OPTION) {
            Producto productoSeleccionado = tabla.verProductoPorFila(fila);
            String resultado= gestorProductos.borrarProducto(productoSeleccionado);
            if(resultado.equals(IGestorProductos.EXITO_BORRAR)){
                this.mostrarProductosBuscados();
            }else {
                JOptionPane.showMessageDialog(this.ventana, resultado, "Error al borrar producto", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        ventana.dispose();
    }

    @Override
    public void txtDescripcionPresionarEnter(KeyEvent evt) {
        if(evt.getKeyCode() == KeyEvent.VK_ENTER)
        this.mostrarProductosBuscados();
    }
    
}
