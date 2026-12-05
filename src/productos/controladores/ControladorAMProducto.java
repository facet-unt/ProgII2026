/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import static interfaces.IControladorAMProducto.TITULO_NUEVO;
import interfaces.IGestorProductos;
import javax.swing.JOptionPane;
import productos.modelos.Categoria;
import productos.modelos.Estado;
import productos.modelos.GestorProductos;
import productos.modelos.ModeloComboCategorias;
import productos.modelos.ModeloComboEstados;
import productos.modelos.Producto;
import productos.vistas.VentanaAMProducto;
import productos.vistas.VentanaProductos;

/**
 *
 * @author LUCRECIA
 */
public class ControladorAMProducto {
    VentanaAMProducto ventana;
    boolean esModificar;
    Producto productoAModificar = null;
    
    
    public ControladorAMProducto(VentanaProductos ventanaPadre, Producto productoAModificar) {
        this.ventana = new VentanaAMProducto(ventanaPadre, this);
        this.ventana.asignarComboCategorias(new ModeloComboCategorias());
        this.ventana.asignarComboEstado(new ModeloComboEstados());
        
        if (productoAModificar != null) {
            this.ventana.llenarVentanaModificar(productoAModificar);
            esModificar = true;
            this.productoAModificar = productoAModificar;
        }else esModificar = false;
        
        this.ventana.setLocationRelativeTo(null);
        this.ventana.setVisible(true);
    }
    
    public void btnGuardarClic(java.awt.event.ActionEvent evt){
        Categoria categoria = ventana.leerCategoria();
        int codigo = ventana.leerCodigo();
        String descripcion= ventana.leerDescripcion();
        Estado estado= ventana.leerEstado();
        float precio = ventana.leerPrecio();
        String resultado;
        
        if (esModificar== false) {
            resultado = GestorProductos.instanciar().crearProducto(codigo, descripcion, precio, categoria, estado);
            } else {
            resultado = GestorProductos.instanciar().modificarProducto(productoAModificar, descripcion, precio, categoria, estado);
        }
            if (resultado.equals(IGestorProductos.EXITO)) {
                this.ventana.dispose();
            } else {
                JOptionPane.showMessageDialog(this.ventana, resultado, TITULO_NUEVO, JOptionPane.ERROR_MESSAGE);
            }
        
    }
    
    public void btnCancelarClic (java.awt.event.ActionEvent evt){
        this.ventana.dispose();
    }
    
}