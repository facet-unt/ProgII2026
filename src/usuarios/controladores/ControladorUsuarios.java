/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.controladores;

import interfaces.IControladorAMUsuario;
import interfaces.IControladorUsuarios;
import interfaces.IGestorUsuarios;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import principal.vistas.VentanaPrincipal;
import usuarios.modelos.GestorUsuarios;
import usuarios.modelos.ModeloTablaUsuarios;
import usuarios.modelos.Usuario;
import usuarios.vistas.VentanaUsuarios;

/**
 *
 * @author tobias150
 */
public class ControladorUsuarios implements IControladorUsuarios{
    private VentanaUsuarios ventana;
    private IGestorUsuarios gu = GestorUsuarios.instanciar();
        
    public ControladorUsuarios(VentanaPrincipal ventanaPadre){
        this.ventana = new VentanaUsuarios(ventanaPadre, this);
        this.ventana.setLocationRelativeTo(null);
        this.ventana.asignarModeloTablaUsuarios(new ModeloTablaUsuarios());
        this.ventana.setTitle(TITULO_VENTANA);
        this.ventana.setVisible(true);       
    }

    @Override
    public void btnBuscarClic(ActionEvent evt) {
        String apellido = this.ventana.obtenerApellido();
        
        List<Usuario> usuariosBuscados = new ArrayList<>();
        
        if(apellido.isBlank() || apellido.isEmpty()){
            this.ventana.refrescarTablaUsuarios();
        }
        else{
            usuariosBuscados = gu.buscarUsuarios(apellido);
            this.ventana.refrescarTablaPorApellido(usuariosBuscados);
        }
    }

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        IControladorAMUsuario cams = new ControladorAMUsuarios(this.ventana);
        this.ventana.refrescarTablaUsuarios();
    }
    

    @Override
    public void btnModificarClic(ActionEvent evt) {
        Usuario unUsuario = this.ventana.obtenerUsuarioSeleccionado();
        
        if(unUsuario == null){
            JOptionPane.showMessageDialog(ventana, "Debe seleccionar un Usuario de la lista.");
            return;
        }
        
        IControladorAMUsuario cmu = new ControladorAMUsuarios(this.ventana, unUsuario);
        this.ventana.refrescarTablaUsuarios();
    }

    @Override
    public void btnBorrarClic(ActionEvent evt) {
        Usuario usuarioABorrar = this.ventana.obtenerUsuarioSeleccionado();
        
        if(usuarioABorrar == null){
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un usuario para borrar.", "Borrar usuario", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int opcion =JOptionPane.showConfirmDialog(this.ventana, "¿Desea borrar el usuario seleccionado?", "Confirmar borrado", JOptionPane.YES_NO_OPTION);
        
        if(opcion == JOptionPane.YES_OPTION){
            String resultado = gu.borrarUsuario(usuarioABorrar);
            if(resultado.equals("Usuario borrado exitosamente")){
               JOptionPane.showMessageDialog(this.ventana, resultado, "EXITO", JOptionPane.INFORMATION_MESSAGE);
                this.ventana.refrescarTablaUsuarios();
            }
            else{
                JOptionPane.showMessageDialog(this.ventana, resultado, TITULO_VENTANA, JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }

    @Override
    public void txtApellidoPresionarEnter(KeyEvent evt) {
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            mostrarUsuariosBuscados();
        }
    }
    
    public void mostrarUsuariosBuscados(){
        String texto = this.ventana.obtenerApellido();
        String filtro = (texto != null)? texto.trim() : "";
        List<Usuario> usuarios = gu.buscarUsuarios(filtro);
        this.ventana.refrescarTablaPorApellido(usuarios);
    }
}
