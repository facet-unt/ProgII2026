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
import usuarios.modelos.ModeloComboPerfiles;
import usuarios.modelos.Perfil;
import usuarios.modelos.Usuario;
import usuarios.vistas.VentanaAMUsuario;

/**
 *
 * @author foxeen
 */
  
    /**
    * Controlador encargado de gestionar la {@link VentanaAMUsuario} para el alta
    * y la modificación de un {@link Usuario}.
    *
    * @author foxeen
    */
    public class ControladorAMUsuario implements IControladorAMUsuario {

        private VentanaAMUsuario ventanaAMUsuario;
        private IGestorUsuarios gu = GestorUsuarios.instanciar();
        private Usuario usuarioAModificar;
        
        /**
         * Inicializa la {@link VentanaAMUsuario} en modo alta (si {@code u} es
         * {@code null}) o en modo modificación precargando los datos del
         * usuario indicado con correo y perfil bloqueados.
         *
         * @param ventanaUsuarios ventana de usuarios que actúa como padre del
         * diálogo
         * @param u {@link Usuario} a modificar, o {@code null} para crear uno
         * nuevo
         */
        public ControladorAMUsuario(Dialog ventanaUsuarios,Usuario u) {
            this.usuarioAModificar = u;
            this.ventanaAMUsuario = new VentanaAMUsuario(ventanaUsuarios, this);
            this.ventanaAMUsuario.verComboPerfiles().setModel(new ModeloComboPerfiles());
            if(u==null){
                ventanaAMUsuario.setTitle(TITULO_NUEVO);
            }else{
                this.ventanaAMUsuario.setTitle("Modificacion del Usuario " + u.verCorreo() );
                this.ventanaAMUsuario.verTxtCorreo().setText(u.verCorreo());
                this.ventanaAMUsuario.verTxtCorreo().setEditable(false);
                this.ventanaAMUsuario.verTxtApellido().setText(u.verApellido());
                this.ventanaAMUsuario.verTxtNombre().setText(u.verNombre());
                this.ventanaAMUsuario.verComboPerfiles().setSelectedItem(u.verPerfil());
                this.ventanaAMUsuario.verComboPerfiles().setEnabled(false);
                this.ventanaAMUsuario.verTxtClave().setText(u.verClave());
                this.ventanaAMUsuario.verTxtRepetirClave().setText(u.verClave());
            }
            
            ventanaAMUsuario.setLocationRelativeTo(ventanaUsuarios);
            ventanaAMUsuario.setVisible(true);

        }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnAceptarClic(ActionEvent evt) {
        
        String correo = this.ventanaAMUsuario.verTxtCorreo().getText().trim();
        String apellido = this.ventanaAMUsuario.verTxtApellido().getText().trim();
        String nombre = this.ventanaAMUsuario.verTxtNombre().getText().trim();
        ModeloComboPerfiles mcp = (ModeloComboPerfiles)this.ventanaAMUsuario.verComboPerfiles().getModel();
        Perfil perfil = mcp.obtenerPerfil();
        String clave = new String(this.ventanaAMUsuario.verTxtClave().getText().trim());
        String repetirClave = new String(this.ventanaAMUsuario.verTxtRepetirClave().getText().trim());
        
        if(this.usuarioAModificar == null){
            String resultado = this.gu.crearUsuario(correo, apellido, nombre, perfil, clave, repetirClave);
            if (resultado.equals(IGestorUsuarios.EXITO)) {
                this.ventanaAMUsuario.dispose();
            } else {
                JOptionPane.showMessageDialog(this.ventanaAMUsuario, resultado, TITULO_NUEVO, JOptionPane.ERROR_MESSAGE);
            }
        }else{
            String resultado = this.gu.modificarUsuario(this.usuarioAModificar, correo, apellido, nombre, clave, repetirClave);
            if (resultado.equals(IGestorUsuarios.EXITO)) {
                this.ventanaAMUsuario.dispose();
            } else {
                JOptionPane.showMessageDialog(this.ventanaAMUsuario, resultado, TITULO_MODIFICAR, JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnCancelarClic(ActionEvent evt) {
        this.ventanaAMUsuario.dispose();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void comboPerfilesSeleccion(ActionEvent evt) {
        ModeloComboPerfiles mcp = (ModeloComboPerfiles)this.ventanaAMUsuario.verComboPerfiles().getModel();
        Perfil perfil = mcp.obtenerPerfil();
        if(this.usuarioAModificar == null && perfil != null){
            this.ventanaAMUsuario.setTitle(TITULO_NUEVO + ":"  + perfil);
        }
        
    }
}
