/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import java.awt.event.ActionEvent;
import java.util.Map;
import javax.swing.JOptionPane;
import interfaces.IControladorAMProducto;
import interfaces.IGestorProductos;
import productos.modelos.Categoria;
import productos.modelos.Estado;
import productos.modelos.GestorProductos;
import productos.vistas.VentanaNWProducto;

/**
 *
 * @author tinytuber2
 */
public class ControladorNWProducto implements IControladorAMProducto {
    private VentanaNWProducto vista;
    private final IGestorProductos gp = GestorProductos.instanciar();
    
    public ControladorNWProducto(VentanaNWProducto vista){
        this.vista = vista;
        this.vista.asignarControlador(this);
        this.iniciarVista();
    }
    
    public void iniciarVista(){
          if (this.vista != null){
            this.vista.setTitle(TITULO_NUEVO);
            this.vista.setLocationRelativeTo(null);
            this.vista.setVisible(true);
        }
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public void btnAceptarClic(ActionEvent evt) {
        Map<String, Object> datos = this.vista.verDatos();
        try {
            int codigo = Integer.parseInt((String) datos.get("codigo"));
            String descripcion = (String) datos.get("descripcion");
            float precio = Float.parseFloat((String) datos.get("precio"));
            Categoria categoria = (Categoria) datos.get("categoria");
            Estado estado = (Estado) datos.get("estado");
            String proceso = gp.crearProducto(codigo, descripcion, precio, categoria, estado);
            if (proceso.equals(IGestorProductos.EXITO)) {
                this.vista.dispose();
            } else {
                JOptionPane.showMessageDialog(this.vista, proceso, TITULO_NUEVO, JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    vista,
                    "Código y precio deben ser números válidos.",
                    "Error de formato",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.vista.dispose();
    }
    
}
