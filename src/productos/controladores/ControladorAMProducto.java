/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import interfaces.IControladorAMProducto;
import static interfaces.IControladorAMProducto.TITULO_NUEVO;
import interfaces.IGestorProductos;
import java.awt.event.ActionEvent;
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
public class ControladorAMProducto implements IControladorAMProducto {
    private IGestorProductos gp = GestorProductos.instanciar();
    private VentanaAMProducto ventana;
    private boolean esModificar;
    private Producto productoAModificar = null;
    
    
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
    
    @Override
    /**
     * Cancela la creacion del producto y cierra la ventana
     */
    public void btnCancelarClic (java.awt.event.ActionEvent evt){
        this.ventana.dispose();
    }

    @Override
    /**
     * Guarda el producto creado o modificado y lo añade a la lista de productos
     */
    public void btnAceptarClic(ActionEvent evt) {
        String titulo = this.esModificar ? TITULO_MODIFICAR : TITULO_NUEVO;
        try{
            int codigo= this.ventana.leerCodigo();
            String descripcion = this.ventana.leerDescripcion();
            float precio = this.ventana.leerPrecio();
            Categoria categoria = this.ventana.leerCategoria();
            Estado estado = this.ventana.leerEstado();
            
            String resultado;
            if(!this.esModificar){
                resultado = this.gp.crearProducto(codigo, descripcion, precio, categoria, estado);
            } else {
                resultado = this.gp.modificarProducto(this.productoAModificar, descripcion, precio, categoria, estado);
            }
            
            if(resultado.equals(IGestorProductos.EXITO)){
                this.ventana.dispose();
            }else {
                JOptionPane.showMessageDialog(this.ventana, resultado, titulo, JOptionPane.ERROR_MESSAGE);
            }
        }catch (NumberFormatException e){
            JOptionPane.showMessageDialog(this.ventana,"El codigo debe ser un numero entero y el precio un numero valido (use punto para decimales). " , titulo, JOptionPane.ERROR_MESSAGE);
        }
    }
    
}