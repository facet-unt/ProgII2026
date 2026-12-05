/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.controladores;
import interfaces.IControladorUsuarios;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import interfaces.IGestorUsuarios;
import usuarios.vistas.VentanaUsuarios;
import usuarios.modelos.GestorUsuarios;
import usuarios.modelos.Usuario;

/**
 *
 * @author lourdes
 */
public class ControladorUsuarios implements IControladorUsuarios {
    private VentanaUsuarios ventana;
private IGestorUsuarios gestor;

public ControladorUsuarios(java.awt.Frame parent) {
    this.gestor = GestorUsuarios.instanciar();
    this.ventana = new VentanaUsuarios(parent, true, this);
    this.ventana.setLocationRelativeTo(parent);
    this.ventana.setVisible(true);
}

    @Override
public void btnBuscarClic(ActionEvent evt) {
    String apellido = ventana.obtenerApellidoIngresado();

    if (apellido.isEmpty()) {
        ventana.mostrarUsuarios(gestor.verUsuarios());
    } else {
        ventana.mostrarUsuarios(gestor.buscarUsuarios(apellido));
    }
}

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        new ControladorAMUsuario(ventana, null);
    ventana.mostrarUsuarios(gestor.verUsuarios());
     
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
         String correo = ventana.obtenerCorreoSeleccionado();

    if (correo == null) {
        javax.swing.JOptionPane.showMessageDialog(
                ventana, "Seleccione un usuario.");
        return;
    }

    Usuario usuario = gestor.obtenerUsuario(correo);

    new ControladorAMUsuario(ventana, usuario);

    ventana.mostrarUsuarios(gestor.verUsuarios());

        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void btnBorrarClic(ActionEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        ventana.dispose();
}

    @Override
    public void txtApellidoPresionarEnter(KeyEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
