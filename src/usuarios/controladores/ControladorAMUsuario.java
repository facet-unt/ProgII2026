/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.controladores;

import interfaces.IControladorAMUsuario;
import interfaces.IGestorUsuarios;
import java.awt.event.ActionEvent;
import usuarios.modelos.GestorUsuarios;
import usuarios.modelos.Perfil;
import usuarios.modelos.Usuario;
import usuarios.vistas.VentanaAMUsuario;
import usuarios.vistas.VentanaUsuarios;

/**
 *
 * @author Home
 */
public class ControladorAMUsuario implements IControladorAMUsuario {

    private IGestorUsuarios gestor;
    private VentanaAMUsuario vista;
    private Usuario uEditado;
    
    public ControladorAMUsuario(VentanaUsuarios ventana) {
        this.gestor = GestorUsuarios.instanciar();
        this.vista = new VentanaAMUsuario(ventana, this);
    }

    public void mostrar(){
        uEditado = null;
        vista.setVisible(true);
    }
    
    public void mostrarMod(Usuario u){
        uEditado = u;
        vista.modificarUsuario(u);
        vista.setVisible(true);
    }
    
    @Override
    public void btnAceptarClic(ActionEvent evt) {
       String correo = vista.obtenerCorreo();
       String apellido = vista.obtenerApellido();
       String nombre = vista.obtenerNombre();
       String clave = vista.obtenerClave();
       String claveRep = vista.obtenerClaveRep();
       Perfil perfil = vista.obtenerPerfil();
       String salida;
       if (uEditado == null){
            salida = gestor.crearUsuario(correo, apellido, nombre, perfil, clave, claveRep);
            if (salida.equals(IGestorUsuarios.EXITO)) this.vista.dispose();
        } else{
            salida = gestor.modificarUsuario(uEditado, correo, apellido, nombre, clave, claveRep);
            if (salida.equals(IGestorUsuarios.EXITO)) this.vista.dispose();
        }
        vista.mostrarMensaje(salida);
    }

    @Override
    public void btnCancelarClic(ActionEvent evt) {
        vista.dispose();
    }

    @Override
    public void comboPerfilesSeleccion(ActionEvent evt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
