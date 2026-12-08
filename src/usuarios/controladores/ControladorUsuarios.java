/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.controladores;

import interfaces.IControladorUsuarios;
import interfaces.IGestorUsuarios;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import principal.vistas.VentanaPrincipal;
import usuarios.modelos.GestorUsuarios;
import usuarios.modelos.Usuario;
import usuarios.vistas.VentanaUsuarios;

/**
 *
 * @author Home
 */
public class ControladorUsuarios implements IControladorUsuarios {

    private IGestorUsuarios gestor;
    private VentanaUsuarios vista;
    
    public ControladorUsuarios(VentanaPrincipal ventana) {
        this.gestor = GestorUsuarios.instanciar();
        this.vista = new VentanaUsuarios(ventana, this);
    }

    public void mostrar(){
        vista.cargarTabla(gestor.verUsuarios());
        vista.setVisible(true);
    }

    @Override
    public void btnBuscarClic(ActionEvent evt) {
        String apellido = vista.obtenerApellido();
        if(apellido.isEmpty() || apellido.isBlank()){
            vista.cargarTabla(gestor.verUsuarios());            
        }
        else vista.cargarTabla(gestor.buscarUsuarios(apellido));
    }

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        ControladorAMUsuario controlAMUsuario = new ControladorAMUsuario(vista);
        controlAMUsuario.mostrar();
        vista.cargarTabla(gestor.verUsuarios());
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        ControladorAMUsuario controlAMUsuario = new ControladorAMUsuario(vista);
        Usuario u = vista.obtenerUsuarioSeleccionado();
        if (u == null) vista.mostrarMensaje("Seleccionar un producto");
        controlAMUsuario.mostrarMod(gestor.obtenerUsuario(u.verCorreo()));
        vista.cargarTabla(gestor.verUsuarios());    }

    @Override
    public void btnBorrarClic(ActionEvent evt) {
        Usuario u = vista.obtenerUsuarioSeleccionado();
        if (vista.confirmar("Eliminar el usuario " + u.verApellido() + " ?")){
            vista.mostrarMensaje(gestor.borrarUsuario(gestor.obtenerUsuario(u.verCorreo())));
            vista.cargarTabla(gestor.verUsuarios());
        }    
        else vista.cargarTabla(gestor.verUsuarios());
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        vista.dispose();
    }

    @Override
    public void txtApellidoPresionarEnter(KeyEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
