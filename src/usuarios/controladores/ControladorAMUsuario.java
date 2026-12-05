/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.controladores;

import static interfaces.IControladorAMProducto.TITULO_NUEVO;
import interfaces.IGestorUsuarios;
import javax.swing.JOptionPane;
import usuarios.modelos.Cliente;
import usuarios.modelos.Empleado;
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
public class ControladorAMUsuario {
    VentanaAMUsuario ventana;
    boolean esModificar;
    Usuario usuarioAModificar;

    public ControladorAMUsuario(VentanaUsuarios ventanaPadre, Usuario usuarioAModificar) {
        this.ventana = new VentanaAMUsuario(ventanaPadre, this);
        this.ventana.asignarComboPerfil(new ModeloComboPerfiles());
        
        if (usuarioAModificar != null) {
            this.ventana.llenarVentanaModificar(usuarioAModificar);
            esModificar = true;
            this.usuarioAModificar = usuarioAModificar;
        }else esModificar = false;
        
        this.ventana.setLocationRelativeTo(null);
        this.ventana.setVisible(true);
    }
    public void btnGuardarClic (java.awt.event.ActionEvent evt){
        String correo = this.ventana.verCorreo();
        String apellido = this.ventana.verApellido();
        String nombre = this.ventana.verNombre();
        char[] clave  = this.ventana.verClave();
        char[] claveRepetida  = this.ventana.verClaveRepetida();
        Perfil perfil = this.ventana.verPerfil();
        String resultado;
        
        if (esModificar== false) {  
            resultado = GestorUsuarios.instanciar().crearUsuario(correo, apellido, nombre, perfil, new String(clave), new String(claveRepetida));
            } else { //no funciona modificar usuarios jeejjejejeje
            System.out.println(usuarioAModificar);
            resultado = GestorUsuarios.instanciar().modificarUsuario(usuarioAModificar, correo, apellido, nombre, new String(clave), new String(claveRepetida));
            System.out.println(usuarioAModificar);
        }
            if (resultado.equals(IGestorUsuarios.EXITO)) {
                this.ventana.dispose();
            } else {
                JOptionPane.showMessageDialog(this.ventana, resultado, TITULO_NUEVO, JOptionPane.ERROR_MESSAGE);
            }
    }
    
    public void btnBorrarClic (java.awt.event.ActionEvent evt){
        this.ventana.dispose();
    }
    
    public Perfil obtenerPerfil (Usuario usuario){
        if(usuario instanceof Cliente) return Perfil.CLIENTE;
        if(usuario instanceof Encargado) return Perfil.ENCARGADO;
        else return Perfil.ENCARGADO;
    }
}