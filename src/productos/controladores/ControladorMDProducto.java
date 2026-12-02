/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import java.util.Map;
import javax.swing.JOptionPane;
import productos.interfaces.IControladorMDProducto;
import productos.modelos.Categoria;
import productos.modelos.Estado;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;
import productos.vistas.VentanaMDProducto;

/**
 *
 * @author tinytuber2
 */
public class ControladorMDProducto implements IControladorMDProducto {
    private VentanaMDProducto vista;
    private Producto producto;
    
    public ControladorMDProducto(VentanaMDProducto vista, Producto producto){
            this.vista = vista;
            this.producto = producto; 

    }
    
    public void iniciarVista(){
        if (this.vista != null){
            this.vista.setLocationRelativeTo(null);
            this.vista.setVisible(true);
        }
    }
    
    public void btnCancelarClic(){
        this.vista.dispose();
    }
    
    public void btnAceptarClic(){
        Map<String, Object> datos = this.vista.verDatos();
        try{
           //Se comprueban los datos que nos envia la lista
           String descripcion = (String) datos.get("descripcion");
           float precio = Float.parseFloat((String)datos.get("precio"));
           Categoria categoria = (Categoria) datos.get("categoria");
           Estado estado = (Estado) datos.get("Estado");
           String proceso = GestorProductos.instanciar().modificarProducto(this.producto, descripcion, precio, categoria, estado);
           //Intentamos crear un producto, si no se hace se vera en la terminal
           System.out.println(proceso);
           
           if (proceso.equals(GestorProductos.EXITO))
               this.vista.dispose();
       } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
            vista,
            "Código y precio deben ser números válidos.",
            "Error de formato",
            JOptionPane.ERROR_MESSAGE
        );
       }
       
    }
}
