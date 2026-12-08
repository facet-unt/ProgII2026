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
import usuarios.vistas.VentanaAMUsuario;
import usuarios.vistas.VentanaUsuarios;

/**
 *
 * @author LUCRECIA
 */
public class ControladorAMUsuario implements IControladorAMUsuario {
    private IGestorUsuarios gestorUsuarios = GestorUsuarios.instanciar();
    private VentanaAMUsuario ventana;
    private boolean esModificar;
    private Usuario usuarioAModificar;

    /**
     * Crea una nueva instancia del controlador para el alta o modificación de un usuario,
     * inicializando la ventana modal y el desplegable de perfiles según se trate de un
     * usuario nuevo o existente.
     * @param ventanaPadre la ventana de gestión de usuarios que actúa como ventana padre.
     * @param usuarioAModificar el usuario a modificar, o null si se va a crear uno nuevo.
     */
    public ControladorAMUsuario(VentanaUsuarios ventanaPadre, Usuario usuarioAModificar) {
        this.ventana = new VentanaAMUsuario(ventanaPadre, this);
        this.ventana.asignarComboPerfil(new ModeloComboPerfiles());
        
        if (usuarioAModificar != null) {
            this.ventana.llenarVentanaModificar(usuarioAModificar);
            this.ventana.setTitle(TITULO_MODIFICAR);
            esModificar = true;
            this.usuarioAModificar = usuarioAModificar;
        }else{ 
            esModificar = false;
            this.ventana.setTitle(TITULO_NUEVO+ ":"+ this.ventana.verPerfil());
        }
        this.ventana.setLocationRelativeTo(null);
        this.ventana.setVisible(true);
    }
    
    @Override
    public void btnAceptarClic (ActionEvent evt){
        String correo = this.ventana.verCorreo();
        String apellido = this.ventana.verApellido();
        String nombre = this.ventana.verNombre();
        char[] claveChars  = this.ventana.verClave();
        char[] claveRepetidaChars  = this.ventana.verClaveRepetida();
        String clave = (claveChars != null)? new String (claveChars) : "";
        String claveRepetida = (claveRepetidaChars != null)? new String (claveRepetidaChars) : "";
        Perfil perfil = this.ventana.verPerfil();
        
        String resultado;
        String titulo;
        
        if(!this.esModificar){
            titulo = TITULO_NUEVO;
            resultado = this.gestorUsuarios.crearUsuario(correo, apellido, nombre, perfil, clave, claveRepetida);
        } else {
            titulo = TITULO_MODIFICAR;
            resultado = this.gestorUsuarios.modificarUsuario(usuarioAModificar, correo, apellido, nombre, clave, claveRepetida);
        }
        
        if(resultado.equals(IGestorUsuarios.EXITO))
            this.ventana.dispose();
        else
            JOptionPane.showMessageDialog(this.ventana, resultado,titulo,JOptionPane.ERROR_MESSAGE);
    }
    
    @Override
    public void btnCancelarClic (java.awt.event.ActionEvent evt){
        this.ventana.dispose();
    }
    
    @Override
    public void comboPerfilesSeleccion (ActionEvent evt){
        if(!this.esModificar && this.ventana.verPerfil()!=null)
            this.ventana.setTitle(TITULO_NUEVO+":"+this.ventana.verPerfil());
    }
}