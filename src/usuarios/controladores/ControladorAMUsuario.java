/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.controladores;
import interfaces.IControladorAMUsuario;
import interfaces.IGestorUsuarios;
import java.awt.event.ActionEvent;
import usuarios.modelos.GestorUsuarios;
import usuarios.modelos.Usuario;
import usuarios.vistas.VentanaAMUsuario;


/**
 *
 * @author lourdes
 */
public class ControladorAMUsuario implements IControladorAMUsuario {
    private VentanaAMUsuario ventana;
private IGestorUsuarios gestor;
private Usuario usuario;
public ControladorAMUsuario(java.awt.Dialog parent, Usuario usuario) {
    this.gestor = GestorUsuarios.instanciar();
    this.usuario = usuario;
    this.ventana = new VentanaAMUsuario(parent, true, this);

   if (usuario == null) {
    ventana.setTitle(IControladorAMUsuario.TITULO_NUEVO);
} else {
    ventana.setTitle(IControladorAMUsuario.TITULO_MODIFICAR);
    ventana.cargarUsuario(usuario);
}

this.ventana.setLocationRelativeTo(parent);
this.ventana.setVisible(true);
}
   @Override
public void btnAceptarClic(ActionEvent evt) {
    String mensaje;

    if (usuario == null) {
        mensaje = gestor.crearUsuario(
            ventana.obtenerCorreo(),
            ventana.obtenerApellido(),
            ventana.obtenerNombre(),
            ventana.obtenerPerfil(),
            ventana.obtenerClave(),
            ventana.obtenerClaveRepetida()
        );
    } else {
        mensaje = "Modificación pendiente";
    }

    javax.swing.JOptionPane.showMessageDialog(ventana, mensaje);

    if (mensaje.equals(IGestorUsuarios.EXITO)) {
        ventana.dispose();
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