/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.controladores;

import interfaces.IControladorAMUsuario;
import interfaces.IGestorUsuarios;
import java.awt.Color;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;
import usuarios.modelos.Cliente;
import usuarios.modelos.Encargado;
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
    private IGestorUsuarios gu = GestorUsuarios.instanciar();
    private VentanaAMUsuario ventana;
    private boolean esModificar;
    private Usuario usuarioAModificar;

    public ControladorAMUsuario(VentanaUsuarios ventanaPadre, Usuario usuarioAModificar) {
        this.ventana = new VentanaAMUsuario(ventanaPadre, this);
        this.ventana.asignarComboPerfil(new ModeloComboPerfiles());
        
        if (usuarioAModificar != null) {
            this.ventana.llenarVentanaModificar(usuarioAModificar);
            this.ventana.setTitle(TITULO_MODIFICAR);
            esModificar = true;
            this.usuarioAModificar = usuarioAModificar;
        }else{ 
            this.ventana.verTxtCorreo().setText(usuarioAModificar.verCorreo());
            this.ventana.verTxtCorreo().setEditable(false);
            this.ventana.verTxtApellido().setText(usuarioAModificar.verApellido());
            this.ventana.verTxtNombre().setText(usuarioAModificar.verNombre());
            this.ventana.verComboPerfiles().setSelectedItem(this.obtenerPerfil(usuarioAModificar));
            this.ventana.verComboPerfiles().setEnabled(false);
            this.ventana.verTxtClave().setText(usuarioAModificar.verClave());
            this.ventana.verTxtRepetirClave().setText(usuarioAModificar.verClave());
            
            esModificar = false;
            this.ventana.setTitle(TITULO_NUEVO+ ":"+ this.ventana.verPerfil());
        }
        this.ventana.setLocationRelativeTo(null);
        this.ventana.setVisible(true);
    }
    
    /**
     * Lee los datos ingresados y crea o modifica el usuario. 
     * @param evt 
     */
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
            resultado = this.gu.crearUsuario(correo, apellido, nombre, perfil, clave, claveRepetida);
        } else {
            titulo = TITULO_MODIFICAR;
            resultado = this.gu.modificarUsuario(usuarioAModificar, correo, apellido, nombre, clave, claveRepetida);
        }
        
        if(resultado.equals(IGestorUsuarios.EXITO))
            this.ventana.dispose();
        else
            JOptionPane.showMessageDialog(this.ventana, resultado,titulo,JOptionPane.ERROR_MESSAGE);
    }
    
    /**
     * Cierra la ventana descartando los datos ingresados
     * @param evt 
     */
    @Override
    public void btnCancelarClic (java.awt.event.ActionEvent evt){
        this.ventana.dispose();
    }
    
    @Override
    public void comboPerfilesSeleccion (ActionEvent evt){
        if(!this.esModificar && this.ventana.verPerfil()!=null)
            this.ventana.setTitle(TITULO_NUEVO+":"+this.ventana.verPerfil());
    }
    
    public Perfil obtenerPerfil (Usuario usuario){
        if(usuario instanceof Cliente) 
            return Perfil.CLIENTE;
        if(usuario instanceof Encargado) 
            return Perfil.ENCARGADO;
        return Perfil.ENCARGADO;
    }
}