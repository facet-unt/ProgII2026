/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import interfaces.IControladorProductos;
import interfaces.IGestorProductos;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import productos.modelos.GestorProductos;
import productos.vistas.VentanaProductos;

/**
 *
 * @author estudiante
 */
public class ControladorProductos implements IControladorProductos{
    private VentanaProductos ventana;
    private IGestorProductos gestorProductos;
    
    public ControladorProductos(Frame ventanaPadre) {
        gestorProductos = GestorProductos.instanciar();
        ventana = new VentanaProductos(ventanaPadre, true);
        ventana.asignarControlador(this);
        this.ventana.setLocationRelativeTo(null);
        this.ventana.setVisible(true);
        this.ventana.setResizable(false);
    }

    @Override
    public void btnBuscarClic(ActionEvent evt) {
        
    }

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        
    }

    @Override
    public void btnBorrarClic(ActionEvent evt) {
        
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }

    @Override
    public void txtDescripcionPresionarEnter(KeyEvent evt) {
    }
}
