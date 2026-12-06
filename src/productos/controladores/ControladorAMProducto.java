/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import interfaces.IControladorAMProducto;
import interfaces.IGestorProductos;
import java.awt.Dialog;
import java.awt.event.ActionEvent;
import java.util.List;
import productos.modelos.Categoria;
import productos.modelos.Estado;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;
import productos.vistas.VentanaAMProducto;

/**
 *
 * @author Usuario
 */
public class ControladorAMProducto implements IControladorAMProducto{
    private List<Producto> listaProductos;
    private VentanaAMProducto ventana;
    private IGestorProductos gestor;
    
    public ControladorAMProducto(Dialog ventanaPadre, boolean clicEnAgregar) {
        gestor = GestorProductos.instanciar();
        ventana = new VentanaAMProducto(ventanaPadre, true);
        ventana.asignarControlador(this);
        ventana.asignarNombreVentana(clicEnAgregar);
        this.ventana.setLocationRelativeTo(null);
        this.ventana.setResizable(false);
        this.ventana.setVisible(true);
    }
    
    @Override
    public void btnAceptarClic(ActionEvent evt) {
        Categoria categoria = null;
        Estado estado = null;
        
       int codigo = Integer.parseInt(ventana.obtenerCodigo());
       String descripcion = ventana.obtenerDescripcion();
       float precio = Float.parseFloat(ventana.obtenerPrecio());
       
        for (Categoria c : Categoria.values()) {
            if (c.toString().equals(ventana.obtenerCategoria())) {
                categoria = c;
                break;
            }
        }
        
        for (Estado e : Estado.values()) {
            if (e.toString().equals(ventana.obtenerEstado())) {
                estado = e;
                break;
            }
        }
        
        String resultado = gestor.crearProducto(codigo, descripcion, precio, categoria, estado);
        System.out.println(resultado);
        if (resultado.equals(IGestorProductos.EXITO)) {
            this.ventana.dispose();
        }
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.ventana.dispose();
    }
    
}
