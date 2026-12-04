/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import interfaces.IControladorAMProducto;
import java.awt.event.ActionEvent;
import javax.swing.JDialog;
import productos.modelos.ModeloComboCategorias;
import productos.modelos.ModeloComboEstados;
import productos.vistas.VentanaAMProductos;

/**
 *
 * @author tobias150
 */
public class ControladorAMProductos implements IControladorAMProducto{
    private VentanaAMProductos ventana;
    
    public ControladorAMProductos(JDialog ventanaPadre){
        this.ventana = new VentanaAMProductos(ventanaPadre, this);
        this.ventana.setLocationRelativeTo(null);
        this.ventana.asignarModeloComboCategorias(new ModeloComboCategorias());
        this.ventana.asignarModeloComboEstados(new ModeloComboEstados());
        this.ventana.setTitle(TITULO_NUEVO);
        this.ventana.setVisible(true);
    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.ventana.dispose();
    }
}
