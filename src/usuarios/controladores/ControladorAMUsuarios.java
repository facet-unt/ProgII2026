/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.controladores;

import interfaces.IControladorAMUsuario;
import java.awt.event.ActionEvent;
import usuarios.modelos.ModeloComboPerfiles;
import usuarios.vistas.VentanaAMUsuarios;
import usuarios.vistas.VentanaUsuarios;

/**
 *
 * @author tobias150
 */
public class ControladorAMUsuarios implements IControladorAMUsuario{
    private VentanaAMUsuarios ventana;
    
    public ControladorAMUsuarios(VentanaUsuarios ventanaPadre){
        this.ventana = new VentanaAMUsuarios(ventanaPadre, this);
        this.ventana.setLocationRelativeTo(null);
        this.ventana.setTitle(TITULO_NUEVO);
        this.ventana.asignarModeloComboPerfil(new ModeloComboPerfiles());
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

    @Override
    public void comboPerfilesSeleccion(ActionEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
