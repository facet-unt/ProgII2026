/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import java.util.Map;
import javax.swing.JOptionPane;
import interfaces.IControladorAMProducto;
import interfaces.IGestorProductos;
import java.awt.event.ActionEvent;
import productos.modelos.Categoria;
import productos.modelos.Estado;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;
import productos.vistas.VentanaMDProducto;

/**
 *
 * @author tinytuber2
 */
public class ControladorMDProducto implements IControladorAMProducto {

    private VentanaMDProducto vista;
    private Producto producto;
    private final IGestorProductos gp = GestorProductos.instanciar();
    
    public ControladorMDProducto(VentanaMDProducto vista, Producto producto){
            this.vista = vista;
            this.producto = producto;
            this.vista.asignarControlador(this);
            this.iniciarVista(); 

    }
    
    public void iniciarVista() {
        if (this.vista != null) {
            this.vista.setTitle(TITULO_MODIFICAR);
            this.vista.cargarProducto(this.producto);
            this.vista.setLocationRelativeTo(null);
            this.vista.setVisible(true);
        }
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.vista.dispose();
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public void btnAceptarClic(ActionEvent evt) {
        Map<String, Object> datos = this.vista.verDatos();
        try {
            String descripcion = (String) datos.get("descripcion");
            float precio = Float.parseFloat((String) datos.get("precio"));
            Categoria categoria = (Categoria) datos.get("categoria");
            Estado estado = (Estado) datos.get("estado");
            String proceso = this.gp.modificarProducto(this.producto, descripcion, precio, categoria, estado);
            if (proceso.equals(IGestorProductos.EXITO)) {
                this.vista.dispose();
            } else {
                JOptionPane.showMessageDialog(this.vista, proceso, TITULO_MODIFICAR, JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this.vista,
                    "El precio debe ser un número válido.",
                    TITULO_MODIFICAR,
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
