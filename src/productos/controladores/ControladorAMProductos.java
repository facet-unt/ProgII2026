/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import interfaces.IControladorAMProducto;
import interfaces.IGestorProductos;
import java.awt.event.ActionEvent;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import productos.modelos.Categoria;
import productos.modelos.Estado;
import productos.modelos.GestorProductos;
import productos.modelos.ModeloComboCategorias;
import productos.modelos.ModeloComboEstados;
import productos.modelos.Producto;
import productos.vistas.VentanaAMProductos;

/**
 *
 * @author tobias150
 */
public class ControladorAMProductos implements IControladorAMProducto{
    private VentanaAMProductos ventana;
    private IGestorProductos gp = GestorProductos.instanciar();
    private Producto unProducto;
    
    public ControladorAMProductos(JDialog ventanaPadre){
          this(ventanaPadre, null);      
    }
    
    public ControladorAMProductos(JDialog ventanaPadre, Producto p){
        this.unProducto = p;
        this.ventana = new VentanaAMProductos(ventanaPadre, this);
        this.ventana.setLocationRelativeTo(null);
        this.ventana.asignarModeloComboCategorias(new ModeloComboCategorias());
        this.ventana.asignarModeloComboEstados(new ModeloComboEstados());
        
        if(p == null){
            this.ventana.setTitle(TITULO_NUEVO);
        }
        else{
            this.ventana.setTitle(TITULO_MODIFICAR);
            this.ventana.cargarDatosDelProducto(unProducto);
        }
        
        this.ventana.setVisible(true);
    }
    
    @Override
    public void btnAceptarClic(ActionEvent evt) {
        try{
            int codigo = this.ventana.obtenerCodigo();
            String descripcion = this.ventana.obtenerDescripcion();
            Categoria categoria = this.ventana.obtenerCategoria();
            Estado estado = this.ventana.obtenerEstado();
            Float precio = this.ventana.obtenerPrecio();
            
            String respuesta;
            
            if(this.unProducto == null){
                respuesta = gp.crearProducto(codigo, descripcion, precio, categoria, estado);
            }
            else{
                respuesta = gp.modificarProducto(unProducto, codigo, descripcion, precio, categoria, estado);
            }
            
            if(respuesta.equals(IGestorProductos.EXITO)){
                JOptionPane.showMessageDialog(this.ventana, respuesta, "Éxito", JOptionPane.INFORMATION_MESSAGE);
                this.ventana.dispose();
            }
            else{
                JOptionPane.showMessageDialog(this.ventana, respuesta, "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(this.ventana, "El Codigo/Precio tiene un formato invalido", "Error", JOptionPane.ERROR_MESSAGE);
        }       
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.ventana.dispose();
    }
}
