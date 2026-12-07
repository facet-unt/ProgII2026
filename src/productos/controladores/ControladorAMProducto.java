/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import interfaces.IControladorAMProducto;
import interfaces.IGestorProductos;
import java.awt.event.ActionEvent;
import productos.modelos.Categoria;
import productos.modelos.Estado;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;
import productos.vistas.VentanaAMProducto;
import productos.vistas.VentanaProducto;

/**
 *
 * @author Home
 */
public class ControladorAMProducto implements IControladorAMProducto {
    private IGestorProductos gestor;
    private VentanaAMProducto vista;
    
    public ControladorAMProducto(VentanaProducto ventana ) {
        this.gestor = GestorProductos.instanciar();
        this.vista = new VentanaAMProducto(ventana, this);

    }

    public void mostrar(){
        vista.setVisible(true);
    }

    public void mostrarMod(Producto p){
        vista.modificarProd(p);
        vista.setVisible(true);
    }    
    
    @Override
    public void btnAceptarClic(ActionEvent evt) {
        int codigo = Integer.parseInt(vista.obtenerCodigo());
        String descripcion = vista.obtenerDescripcion();
        float precio = Float.parseFloat(vista.obtenerPrecio());
        Categoria categoria = vista.obtenerCategoria();
        Estado estado = vista.obtenerEstado();
        String salida = gestor.crearProducto(codigo, descripcion, precio, categoria, estado);
        if (salida.equals(IGestorProductos.PRODUCTOS_DUPLICADOS)){ // Primero se intenta crear, si no se puede, significa que el producto ya existe, entonces se lo modifica
            salida = gestor.modificarProducto(gestor.obtenerProducto(codigo), codigo, descripcion, precio, categoria, estado);
        }
        vista.mostrarMensaje(salida);
        if (salida.equals(IGestorProductos.EXITO)) this.vista.dispose();
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.vista.dispose();
    }
    
}
