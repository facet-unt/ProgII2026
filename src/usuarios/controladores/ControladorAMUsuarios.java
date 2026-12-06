/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.controladores;

import interfaces.IControladorAMUsuario;
import interfaces.IGestorUsuarios;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;
import usuarios.modelos.GestorUsuarios;
import usuarios.modelos.ModeloComboPerfiles;
import usuarios.modelos.Perfil;
import usuarios.modelos.Usuario;
import usuarios.vistas.VentanaAMUsuarios;
import usuarios.vistas.VentanaUsuarios;

/**
 *
 * @author tobias150
 */
public class ControladorAMUsuarios implements IControladorAMUsuario{
    private VentanaAMUsuarios ventana;
    private IGestorUsuarios gu = GestorUsuarios.instanciar();
    private Usuario unUsuario;
    
    public ControladorAMUsuarios(VentanaUsuarios ventanaPadre){
        this(ventanaPadre, null);
    }
    
    public ControladorAMUsuarios(VentanaUsuarios ventanaPadre, Usuario u){
        this.unUsuario = u;
        this.ventana = new VentanaAMUsuarios(ventanaPadre, this);
        this.ventana.setLocationRelativeTo(null);
        this.ventana.setTitle(TITULO_NUEVO);
        this.ventana.asignarModeloComboPerfil(new ModeloComboPerfiles());
        
        if(u == null){
            this.ventana.setTitle(TITULO_NUEVO);
        }
        else{
            this.ventana.setTitle(TITULO_MODIFICAR);
            this.ventana.cargarDatosUsuario(u);
        }
        
        this.ventana.setVisible(true);
    }
    
    @Override
    public void btnAceptarClic(ActionEvent evt) {
        try{
            String correo = this.ventana.verCorreo();
            String apellido = this.ventana.verApellido();
            String nombre = this.ventana.verNombre();
            String clave = this.ventana.verClave();
            String claveRepetida = this.ventana.verClaveRepetida();
            Perfil perfil = this.ventana.verPerfil();
            
            String respuesta;
            
            if(unUsuario == null){
                respuesta = gu.crearUsuario(correo, apellido, nombre, perfil, clave, claveRepetida);
            }
            else{
                respuesta = gu.modificarUsuario(unUsuario, correo, apellido, nombre, clave, claveRepetida);
            }
            
            if (respuesta.equals(IGestorUsuarios.EXITO)) {
                JOptionPane.showMessageDialog(this.ventana, respuesta, "Exito", JOptionPane.INFORMATION_MESSAGE);
                this.ventana.dispose();
            } 
            else{
                JOptionPane.showMessageDialog(this.ventana, respuesta, "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        catch(IllegalArgumentException ex){
            System.out.println(ex);
        }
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
