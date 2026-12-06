/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.controladores;

import interfaces.IControladorAMUsuario;
import interfaces.IGestorUsuarios;
import java.awt.Dialog;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;
import usuarios.modelos.GestorUsuarios;
import usuarios.modelos.Perfil;
import usuarios.modelos.Usuario;
import usuarios.vistas.VentanaAMUsuario;
/**
 *
 * @author ramayo
 */
public class ControladorAMUsuario implements IControladorAMUsuario {
    private VentanaAMUsuario ventana;
    private IGestorUsuarios gestorUsuarios;
    private Usuario usuarioAModificar;

    public ControladorAMUsuario(Dialog ventanaPadre, Usuario usuarioAModificar) {
        this.gestorUsuarios = GestorUsuarios.instanciar();
        this.usuarioAModificar = usuarioAModificar;
        this.ventana = new VentanaAMUsuario(ventanaPadre, this, usuarioAModificar);
        if (usuarioAModificar == null) {
            comboPerfilesSeleccion(null);
        }
        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setVisible(true);
    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {
        String correo = this.ventana.verCorreo();
        String apellido = this.ventana.verApellido();
        String nombre = this.ventana.verNombre();
        Perfil perfil = this.ventana.verPerfil();
        String clave = this.ventana.verClave();
        String claveRepetida = this.ventana.verClaveRepetida();

        String resultado;
        if (this.usuarioAModificar == null) {
            resultado = this.gestorUsuarios.crearUsuario(correo, apellido, nombre, perfil, clave, claveRepetida);
        } else {
            resultado = this.gestorUsuarios.modificarUsuario(this.usuarioAModificar, correo, apellido, nombre, clave, claveRepetida);
        }

        JOptionPane.showMessageDialog(this.ventana, resultado, this.ventana.getTitle(), JOptionPane.INFORMATION_MESSAGE);
        if (resultado.equals(IGestorUsuarios.EXITO)) {
            this.ventana.dispose();
        }
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.ventana.dispose();
    }

    @Override
    public void comboPerfilesSeleccion(ActionEvent evt) {
        if (this.usuarioAModificar == null && this.ventana != null) {
            Perfil perfilSeleccionado = this.ventana.verPerfil();
            if (perfilSeleccionado != null) {
                this.ventana.setTitle(TITULO_NUEVO + ": " + perfilSeleccionado.name());
            }
        }
    }
}