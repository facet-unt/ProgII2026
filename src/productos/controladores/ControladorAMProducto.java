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
    private Producto pEditado;
    
    public ControladorAMProducto(VentanaProducto ventana ) {
        this.gestor = GestorProductos.instanciar();
        this.vista = new VentanaAMProducto(ventana, this);

    }

    public void mostrar(){
        pEditado = null;
        vista.setVisible(true);
    }

    public void mostrarMod(Producto p){
        vista.modificarProd(p);
        pEditado = p;
        vista.setVisible(true);
    }    
    
    @Override
    public void btnAceptarClic(ActionEvent evt) {
        int codigo = Integer.parseInt(vista.obtenerCodigo());
        String descripcion = vista.obtenerDescripcion();
        float precio = Float.parseFloat(vista.obtenerPrecio());
        Categoria categoria = vista.obtenerCategoria();
        Estado estado = vista.obtenerEstado();
        String salida;
        if (pEditado == null){
            salida = gestor.crearProducto(codigo, descripcion, precio, categoria, estado);
            if (salida.equals(IGestorProductos.EXITO)) this.vista.dispose();
        } else{
            salida = gestor.modificarProducto(pEditado, codigo, descripcion, precio, categoria, estado);
            if (salida.equals(IGestorProductos.EXITO)) this.vista.dispose();
        }
        vista.mostrarMensaje(salida);
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.vista.dispose();
    }
    
}
