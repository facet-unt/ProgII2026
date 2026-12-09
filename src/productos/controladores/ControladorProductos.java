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
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import principal.vistas.VentanaPrincipal;
import productos.modelos.GestorProductos;
import productos.modelos.ModeloTablaProductos;
import productos.modelos.Producto;
import productos.vistas.VentanaProductos;

/**
 *
 * @author tobias150
 */
public class ControladorProductos implements IControladorProductos{
    private VentanaProductos ventana;
    private IGestorProductos gp = GestorProductos.instanciar();
    
    
    public ControladorProductos(VentanaPrincipal ventanaPadre){
        this.ventana = new VentanaProductos(ventanaPadre, this);
        this.ventana.setLocationRelativeTo(null);
        this.ventana.asignarModeloTablaProductos(new ModeloTablaProductos());
        this.ventana.setTitle(TITULO_VENTANA);
        this.ventana.refrescarTabla();
        this.ventana.setVisible(true);
    }

    //<editor-fold defaultstate="collapsed" desc="Buscar Clic">
    /**
     * Busca un producto por descripcion luego de hacer clic en buscar
     * @param evt evento que se dispara al hacer clic
     */
    @Override
    public void btnBuscarClic(ActionEvent evt) {
        String descripcion = this.ventana.obtenerDescripcion();
        List<Producto> productosBuscados = new ArrayList<>();
        
        if(!descripcion.isEmpty()){
            productosBuscados = gp.buscarProductos(descripcion);
        }
        
        this.ventana.refrescarTablaPorDescripcion(productosBuscados);
    }
//</editor-fold>
//<editor-fold defaultstate="collapsed" desc="Nuevo Clic">
    
    /**
     * Crea un nuevo Producto haciendo clic en nuevo
     * @param evt evento que se dispara al hacer clic
     */
    @Override
    public void btnNuevoClic(ActionEvent evt) {
        IControladorAMProducto cpam = new ControladorAMProductos(this.ventana);
        this.ventana.refrescarTabla();
    }
//</editor-fold>

    //<editor-fold defaultstate="collapsed" desc="Modificar Clic">
    /**
     * Modifica un producto haciendo clic en modificar
     * @param evt evento que se dispara al hacer clic
     */
    @Override
    public void btnModificarClic(ActionEvent evt) {
        Producto productoAModificar = this.ventana.obtenerProductoSeleccionado();
        
        if(productoAModificar == null){
            JOptionPane.showMessageDialog(ventana, "Debe seleccionar un producto de la lista.");
            return;
        }
        
        IControladorAMProducto camp = new ControladorAMProductos(this.ventana, productoAModificar);
        this.ventana.refrescarTabla();
    }
//</editor-fold>

    //<editor-fold defaultstate="collapsed" desc="Borrar Clic">
    /**
     * borra un producto haciendo clic en borrar
     * @param evt evento que se dispara
     */
    @Override
    public void btnBorrarClic(ActionEvent evt) {
        Producto productoABorrar = this.ventana.obtenerProductoSeleccionado();
        
        if(productoABorrar == null){
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un Producto para borrar.", "Borrar Producto", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int opcion =JOptionPane.showConfirmDialog(this.ventana, "¿Desea borrar el Producto seleccionado?", "Confirmar borrado", JOptionPane.YES_NO_OPTION);
        
        if(opcion == JOptionPane.YES_OPTION){
            String resultado = gp.borrarProducto(productoABorrar);
            if(resultado.equals(GestorProductos.EXITO_BORRAR)){
                JOptionPane.showMessageDialog(this.ventana, resultado, "EXITO", JOptionPane.INFORMATION_MESSAGE);
                this.ventana.refrescarTabla();
            }
            else{
                JOptionPane.showMessageDialog(this.ventana, resultado, TITULO_VENTANA, JOptionPane.ERROR_MESSAGE);
            }
        }
    }
//</editor-fold>

    //<editor-fold defaultstate="collapsed" desc="Volver Clic">
    /**
     * vuelve a la ventana anterior
     * @param evt evento que se dispara al hacer clic
     */
    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }
//</editor-fold>

    @Override
    public void txtDescripcionPresionarEnter(KeyEvent evt) {
        if(evt.getKeyCode() == KeyEvent.VK_ENTER){
            mostrarProductosBuscados();
        }
    }
    
    private void mostrarProductosBuscados(){ 
        String texto = ventana.obtenerDescripcion();
        String filtro = (texto !=null)? texto.trim() : "";
        List <Producto> productos = gp.buscarProductos(filtro);
        this.ventana.refrescarTablaPorDescripcion(productos);
    }
}
