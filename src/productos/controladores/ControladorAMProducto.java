/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import interfaces.IControladorAMProducto;
import interfaces.IGestorProductos;
import java.awt.Dialog;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;
import productos.modelos.Categoria;
import productos.modelos.Estado;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;
import productos.vistas.VentanaAMProducto;

/**
 *
 * @author ramayo
 */
public class ControladorAMProducto implements IControladorAMProducto{
    private VentanaAMProducto ventana;
    private IGestorProductos gestorProductos;
    private Producto productoAModificar;
    
    public ControladorAMProducto(Dialog ventanaPadre, Producto productoAModificar){
        this.gestorProductos = GestorProductos.instanciar();
        this.productoAModificar = productoAModificar;
        this.ventana = new VentanaAMProducto(ventanaPadre, this, productoAModificar);
//        if (productoAModificar == null) {
//            comboPerfilesSeleccion(null);
//        }
        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setVisible(true);
    }
    
    @Override
    public void btnAceptarClic(ActionEvent evt) {
        int codigo=this.ventana.verCodigo();
        String descripcion=this.ventana.verDescripcion();
        float precio=this.ventana.verPrecio();
        Categoria categoria=this.ventana.verCategoria();
        Estado estado=this.ventana.verEstado();
        
        String resultado;
        if (this.productoAModificar == null) {
            resultado = this.gestorProductos.crearProducto(codigo, descripcion, precio, categoria, estado);
        } else {
            resultado = this.gestorProductos.modificarProducto(this.productoAModificar, descripcion, precio, categoria, estado);
        }

        JOptionPane.showMessageDialog(this.ventana, resultado, this.ventana.getTitle(), JOptionPane.INFORMATION_MESSAGE);
        if (resultado.equals(IGestorProductos.EXITO)) {
            this.ventana.dispose();
        }
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.ventana.dispose();
    }
    
}
