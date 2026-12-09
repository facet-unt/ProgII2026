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
import usuarios.modelos.Perfil;
import usuarios.modelos.Usuario;
import usuarios.vistas.VentanaAMUsuario;
import usuarios.vistas.VentanaUsuarios;

/**
 *
 * @author Usuario
 */
public class ControladorAMUsuario implements IControladorAMUsuario{
    private final VentanaAMUsuario ventana;
    private final IGestorUsuarios gestor = GestorUsuarios.instanciar();
    private final Usuario usuarioAModificar;

    public ControladorAMUsuario(VentanaUsuarios ventanaPadre, Usuario usuarioAModificar) {
        this.usuarioAModificar = usuarioAModificar;
        this.ventana = new VentanaAMUsuario(ventanaPadre, this);
        if (this.usuarioAModificar == null) {
            this.ventana.setTitle(TITULO_NUEVO);
        } else {
            this.ventana.setTitle(TITULO_MODIFICAR);
            this.ventana.cargarDatos(usuarioAModificar);
            this.ventana.deshabilitarParaModificar();
        }
        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setVisible(true);
    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {
        String correo = ventana.verCorreo();
        String apellido = ventana.verApellido();
        String nombre = ventana.verNombre();
        Perfil perfil = ventana.verPerfil();
        String clave = ventana.verClave();
        String claveRepetida = ventana.verClaveRepetida();

        String resultado;
        if (usuarioAModificar == null) {
            resultado = gestor.crearUsuario(correo, apellido, nombre, perfil, clave, claveRepetida);
        } else {
            resultado = gestor.modificarUsuario(usuarioAModificar, correo, apellido, nombre, clave, claveRepetida);
        }

        if (resultado.equals(IGestorUsuarios.EXITO)) {
            JOptionPane.showMessageDialog(ventana, resultado, ventana.getTitle(), JOptionPane.INFORMATION_MESSAGE);
            ventana.dispose();
        } else {
            JOptionPane.showMessageDialog(ventana, resultado, ventana.getTitle(), JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        ventana.dispose();
    }

    @Override
    public void comboPerfilesSeleccion(ActionEvent evt) {
    }
}
