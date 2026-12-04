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
import usuarios.modelos.Cliente;
import usuarios.modelos.Empleado;
import usuarios.modelos.Encargado;
import usuarios.modelos.GestorUsuarios;
import usuarios.modelos.ModeloComboPerfiles;
import usuarios.modelos.Perfil;
import usuarios.modelos.Usuario;
import usuarios.vistas.VentanaAMUsuario;

/**
 *
 * @author Arebalo
 */
public class ControladorAMUsuario implements IControladorAMUsuario {
    private VentanaAMUsuario ventana;
    private Usuario usuarioAModificar;

    public ControladorAMUsuario(Dialog ventanaPadre, Usuario usuarioAModificar) {
        this.usuarioAModificar = usuarioAModificar;
        this.ventana = new VentanaAMUsuario(ventanaPadre, this);
        this.ventana.verComboPerfil().setModel(new ModeloComboPerfiles());

        if (this.usuarioAModificar == null) {
            this.ventana.verComboPerfil().setSelectedIndex(0);
            this.actualizarTituloNuevo();
        } else {
            this.ventana.setTitle(TITULO_MODIFICAR);
            this.ventana.verTxtCorreo().setText(usuarioAModificar.verCorreo());
            this.ventana.verTxtCorreo().setEnabled(false);

            this.ventana.verTxtApellido().setText(usuarioAModificar.verApellido());
            this.ventana.verTxtNombre().setText(usuarioAModificar.verNombre());

            Perfil perfilActual = obtenerPerfil(usuarioAModificar);
            this.ventana.verComboPerfil().setSelectedItem(perfilActual);
            this.ventana.verComboPerfil().setEnabled(false);

            this.ventana.verTxtClave().setText(usuarioAModificar.verClave());
            this.ventana.verTxtRepetirClave().setText(usuarioAModificar.verClave());
        }

        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setVisible(true);
    }

    private void actualizarTituloNuevo() {
        Perfil seleccionado = (Perfil) this.ventana.verComboPerfil().getSelectedItem();
        if (seleccionado != null) {
            this.ventana.setTitle(TITULO_NUEVO + ": " + seleccionado.toString());
        } else {
            this.ventana.setTitle(TITULO_NUEVO);
        }
    }

    private Perfil obtenerPerfil(Usuario u) {
        if (u instanceof Cliente) return Perfil.CLIENTE;
        if (u instanceof Empleado) return Perfil.EMPLEADO;
        if (u instanceof Encargado) return Perfil.ENCARGADO;
        return null;
    }

    @Override
    public void comboPerfilesSeleccion(ActionEvent evt) {
        if (this.usuarioAModificar == null) {
            this.actualizarTituloNuevo();
        }
    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {
        String correo = this.ventana.verTxtCorreo().getText();
        String apellido = this.ventana.verTxtApellido().getText();
        String nombre = this.ventana.verTxtNombre().getText();
        Perfil perfil = (Perfil) this.ventana.verComboPerfil().getSelectedItem();
        String clave = new String(this.ventana.verTxtClave().getPassword());
        String claveRepetida = new String(this.ventana.verTxtRepetirClave().getPassword());

        IGestorUsuarios gu = GestorUsuarios.instanciar();
        String resultado;

        if (this.usuarioAModificar == null) {
            resultado = gu.crearUsuario(correo, apellido, nombre, perfil, clave, claveRepetida);
        } else {
            resultado = gu.modificarUsuario(this.usuarioAModificar, correo, apellido, nombre, clave, claveRepetida);
        }

        if (resultado.equals(IGestorUsuarios.EXITO)) {
            JOptionPane.showMessageDialog(this.ventana, resultado, this.ventana.getTitle(), JOptionPane.INFORMATION_MESSAGE);
            this.ventana.dispose();
        } else {
            JOptionPane.showMessageDialog(this.ventana, resultado, this.ventana.getTitle(), JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.ventana.dispose();
    }
    
}
