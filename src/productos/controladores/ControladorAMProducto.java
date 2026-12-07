/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import interfaces.IControladorAMProducto;
import interfaces.IGestorProductos;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;
import productos.modelos.Categoria;
import productos.modelos.Estado;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;
import productos.vistas.VentanaAMProducto;
import productos.vistas.VentanaProductos;

/**
 *
 * @author Usuario
 */
public class ControladorAMProducto implements IControladorAMProducto {
    private VentanaAMProducto ventana;
    private final IGestorProductos gestor = GestorProductos.instanciar();
    private final Producto productoAModificar; 
   
    public ControladorAMProducto (VentanaProductos ventanaPadre, Producto productoAModificar) {
        this.productoAModificar = productoAModificar;
        this.ventana = new VentanaAMProducto(ventanaPadre, this);
        if(this.productoAModificar == null){
            this.ventana.setTitle(TITULO_NUEVO);
        }
        else{
            this.ventana.setTitle(TITULO_MODIFICAR);
            this.ventana.cargarDatos(productoAModificar);
            this.ventana.deshabilitarCodigo();
        }
        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setVisible(true);
    }
    
    public void btnAceptarClic(ActionEvent evt){
        String descripcion = ventana.verDescripcion();
        Categoria categoria = ventana.verCategoria();
        Estado estado = ventana.verEstado();
        float precio;
        try{
            precio = Float.parseFloat(ventana.verPrecio());
        }
        catch(NumberFormatException e){
            JOptionPane.showMessageDialog(ventana, IGestorProductos.ERROR_PRECIO, ventana.getTitle(), JOptionPane.ERROR_MESSAGE);
            return;
        }
        String resultado;
        if (productoAModificar == null) {
            int codigo;
            try {
                codigo = Integer.parseInt(ventana.verCodigo());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(ventana, IGestorProductos.ERROR_CODIGO, ventana.getTitle(), JOptionPane.ERROR_MESSAGE);
                return;
            }
        resultado = gestor.crearProducto(codigo, descripcion, precio, categoria, estado);
        } 
        else {
            resultado = gestor.modificarProducto(productoAModificar, descripcion, precio, categoria, estado);
        }

        if (resultado.equals(IGestorProductos.EXITO)) {
            JOptionPane.showMessageDialog(ventana, resultado, ventana.getTitle(), JOptionPane.INFORMATION_MESSAGE);
            ventana.dispose();
            } 
        else {
            JOptionPane.showMessageDialog(ventana, resultado, ventana.getTitle(), JOptionPane.ERROR_MESSAGE);
            }
    }
    
    public void btnCancelarClic(ActionEvent evt){
        ventana.dispose();
    }
}
