/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import java.awt.event.ActionEvent;
import java.util.Map;
import javax.swing.JOptionPane;
import principal.controladores.interfaces.IControladorAMProducto;
import principal.controladores.interfaces.IGestorProductos;
import productos.modelos.Categoria;
import productos.modelos.Estado;
import productos.modelos.GestorProductos;
import productos.modelos.ModeloComboCategorias;
import productos.modelos.ModeloComboEstados;
import productos.vistas.VentanaNWProducto;

/**
 *
 * @author tinytuber2
 */
public class ControladorNWProducto implements IControladorAMProducto {
    private VentanaNWProducto vista;
    private final IGestorProductos gp = (IGestorProductos) GestorProductos.instanciar();
    
    public ControladorNWProducto(VentanaNWProducto vista){
        this.vista = vista;       
    }
    
    public void iniciarVista(){
          if (this.vista != null){
            this.vista.setLocationRelativeTo(null);
            this.vista.setVisible(true);
        }
    }
    //Revisar los casteos y el formato de la excepcion
    @Override
    public void btnAceptarClic(ActionEvent evt) {
       Map<String, Object> datos = this.vista.verDatos();
       try{
           //Se comprueban los datos que nos envia la lista
           int codigo = Integer.parseInt( (String) datos.get("codigo"));
           String descripcion = (String) datos.get("descripcion");
           float precio = Float.parseFloat((String)datos.get("precio"));
           Categoria categoria = (Categoria) datos.get("categoria");
           Estado estado = (Estado) datos.get("Estado");
           String proceso = gp.crearProducto(codigo, descripcion, precio, categoria, estado);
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

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.vista.dispose();
    }
    
}
