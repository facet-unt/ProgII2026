/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.controladores;

import interfaces.IControladorAMUsuario;
import interfaces.IGestorUsuarios;
import java.awt.Dialog;
import java.awt.event.ActionEvent;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import usuarios.modelos.Empleado;
import usuarios.modelos.Encargado;
import usuarios.modelos.GestorUsuarios;
import usuarios.modelos.Perfil;
import usuarios.modelos.Usuario;
import usuarios.vistas.VentanaAMUsuario;

public class ControladorAMUsuario implements IControladorAMUsuario {

    private VentanaAMUsuario ventana;
    private IGestorUsuarios gestorUsuarios;
    private Usuario usuarioAModificar;

    // Constructor para NUEVO usuario
    public ControladorAMUsuario(Dialog ventanaPadre) {
        this(ventanaPadre, null);
    }

    // Constructor para MODIFICAR usuario
    public ControladorAMUsuario(Dialog ventanaPadre, Usuario usuarioAModificar) {
        this.gestorUsuarios = GestorUsuarios.instanciar();
        this.usuarioAModificar = usuarioAModificar;

        this.ventana = new VentanaAMUsuario(ventanaPadre, true);
        this.ventana.asignarControlador(this);
        this.ventana.setResizable(false);

        this.ventana.verComboPerfiles().setModel(new DefaultComboBoxModel<>(Perfil.values()));

        if (this.usuarioAModificar == null) {
            this.ventana.verComboPerfiles().setSelectedItem(Perfil.CLIENTE);
            actualizarTituloNuevo();
        } else {
            this.ventana.setTitle(TITULO_MODIFICAR);
            cargarDatosUsuario();
        }

        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setVisible(true);
    }

    private void cargarDatosUsuario() {
        this.ventana.asignarCorreo(this.usuarioAModificar.verCorreo());
        this.ventana.habilitarCorreo(false);

        this.ventana.asignarApellido(this.usuarioAModificar.verApellido());
        this.ventana.asignarNombre(this.usuarioAModificar.verNombre());

        Perfil perfilActual = obtenerPerfil(this.usuarioAModificar);
        this.ventana.verComboPerfiles().setSelectedItem(perfilActual);
        this.ventana.verComboPerfiles().setEnabled(false);

        this.ventana.asignarClave(this.usuarioAModificar.verClave());
        this.ventana.asignarRepetirClave(this.usuarioAModificar.verClave());
    }

    private Perfil obtenerPerfil(Usuario u) {
        if (u instanceof Empleado) {
            return Perfil.EMPLEADO;
        } else if (u instanceof Encargado) {
            return Perfil.ENCARGADO;
        }
        return Perfil.CLIENTE;
    }

    private void actualizarTituloNuevo() {
        Perfil seleccionado = (Perfil) this.ventana.verComboPerfiles().getSelectedItem();
        if (seleccionado != null) {
            this.ventana.setTitle(TITULO_NUEVO + ": " + seleccionado.toString());
        } else {
            this.ventana.setTitle(TITULO_NUEVO);
        }
    }

    @Override
    public void btnAceptarClic(ActionEvent evt) {
        String correo = this.ventana.verCorreo();
        String apellido = this.ventana.verApellido();
        String nombre = this.ventana.verNombre();
        Perfil perfil = (Perfil) this.ventana.verComboPerfiles().getSelectedItem();
        String clave = this.ventana.verClave();
        String repetirClave = this.ventana.verRepetirClave();

        String resultado;
        if (this.usuarioAModificar == null) {
            resultado = this.gestorUsuarios.crearUsuario(correo, apellido, nombre, perfil, clave, repetirClave);
        } else {
            resultado = this.gestorUsuarios.modificarUsuario(this.usuarioAModificar, correo, apellido, nombre, clave, repetirClave);
        }

        //para mostrar una advertencia 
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
        if (this.usuarioAModificar == null) {
            actualizarTituloNuevo();
        }
    }
}
