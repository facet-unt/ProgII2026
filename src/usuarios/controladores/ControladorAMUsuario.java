/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.controladores;

import interfaces.IControladorAMUsuario;
import interfaces.IGestorUsuarios;
import java.awt.event.ActionEvent;
import usuarios.modelos.GestorUsuarios;
import usuarios.vistas.VentanaAMUsuario;
import usuarios.vistas.VentanaUsuarios;

/**
 *
 * @author Home
 */
public class ControladorAMUsuario implements IControladorAMUsuario {

    private IGestorUsuarios gestor;
    private VentanaAMUsuario vista;
    
    public ControladorAMUsuario(VentanaUsuarios ventana) {
        this.gestor = GestorUsuarios.instanciar();
        this.vista = new VentanaAMUsuario(ventana, this);
    }

    public void mostrar(){
        vista.setVisible(true);
    }
    
    @Override
    public void btnAceptarClic(ActionEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        vista.dispose();
    }

    @Override
    public void comboPerfilesSeleccion(ActionEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
