/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import interfaces.IControladorProductos;
import interfaces.IGestorProductos;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import javax.swing.JOptionPane;
import principal.vistas.VentanaPrincipal;
import productos.modelos.GestorProductos;
import productos.modelos.Producto;
import productos.vistas.VentanaAMProducto;
import productos.vistas.VentanaProductos;

/**
 *
 * @author Usuario
 */
public class ControladorProductos implements IControladorProductos {
    private VentanaProductos ventana;
    private ProductosTabla pt = new ProductosTabla();
    private final IGestorProductos gestor = GestorProductos.instanciar();

    public ControladorProductos(VentanaPrincipal ventanaPadre) {
        this.ventana = new VentanaProductos(ventanaPadre, this);
        this.pt = pt;
        this.ventana.asignarModelo(this.pt);
        this.pt.verProductos(gestor.menu());
        this.ventana.setLocationRelativeTo(null);
        this.ventana.setVisible(true);
    }
    
    public void btnBuscarClic(ActionEvent evt){
    }
    
    public void btnNuevoClic(ActionEvent evt){
        new VentanaAMProducto(this.ventana, null);
        pt.verProductos(gestor.menu());
    }
    
    public void btnModificarClic(ActionEvent evt){
        
    }
    
    public void btnBorrarClic(ActionEvent evt){
        
    }
    
    public void btnVolverClic(ActionEvent evt){
        ventana.dispose();
    }
    
    public void txtDescripcionPresionarEnter(KeyEvent evt){
        this.gestor.buscarProductos(MENSAJE_CONFIRMACION);
    }
}
