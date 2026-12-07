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
import java.util.List;
import javax.swing.JOptionPane;
import principal.vistas.VentanaPrincipal;
import usuarios.modelos.GestorUsuarios;
import usuarios.modelos.ModeloTablaUsuarios;
import usuarios.modelos.Usuario;
import usuarios.vistas.VentanaUsuarios;

/**
 *
 * @author LUCRECIA
 */
public class ControladorUsuarios implements IControladorUsuarios {
    private IGestorUsuarios gu = GestorUsuarios.instanciar();
    private VentanaUsuarios ventana;
    private ModeloTablaUsuarios tabla = new ModeloTablaUsuarios(gu);

    public ControladorUsuarios(VentanaPrincipal ventanaPadre) {
        ventana = new VentanaUsuarios(ventanaPadre, this);
        ventana.asignarModeloTabla(tabla);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
    
    /**
     * Consigue el texto en la barra de busqueda y actualiza la tabla 
     * para mostrar los usuarios con apellido coincidente
     * Cuando la barra esta vacía, refresca la tabla para mostrar modificaciones
     */
    public void mostrarUsuariosBuscados(){
        String texto = ventana.verTextoDescripcion();
        String filtro = (texto != null)? texto.trim() : "";
        List<Usuario> usuarios = gu.buscarUsuarios(filtro);
        tabla.usuariosBuscados(usuarios);
    }

    @Override
    /**
     * Consigue el texto en la barra de busqueda y actualiza la tabla 
     * para mostrar los productos con descripcion coincidente
     * Cuando la barra esta vacía, refresca la tabla para mostrar modificaciones
     */
    public void btnBuscarClic(ActionEvent evt) {
        this.mostrarUsuariosBuscados();
    }

    @Override
    /**
     * Abre una ventana para crear un usuario
     */
    public void btnNuevoClic(ActionEvent evt) {
        IControladorAMUsuario controladorAM = new ControladorAMUsuario(this.ventana, null);
        this.mostrarUsuariosBuscados();
    }

    @Override
    /**
     * Abre una ventana para modificar el usuario seleccionado
     */
    public void btnModificarClic(ActionEvent evt) {
        int fila = ventana.verFilaSeleccionada();  
        if(fila<0){
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un usuario para modificar.", "Modificar usuario", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Usuario usuarioSeleccionado = tabla.verUsuarioPorFila(fila);
        IControladorAMUsuario controladorAM = new ControladorAMUsuario(this.ventana, usuarioSeleccionado);
        this.mostrarUsuariosBuscados();
    }

    @Override
    /**
     * Elimina el usuario seleccionado
     */
    public void btnBorrarClic(ActionEvent evt) {
        int fila = ventana.verFilaSeleccionada();
        if(fila<0){
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un usuario para borrar.", "Borrar usuario", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int opcion =JOptionPane.showConfirmDialog(this.ventana, "¿Desea borrar el usuario seleccionado?", "Confirmar borrado", JOptionPane.YES_NO_OPTION);
        if(opcion == JOptionPane.YES_OPTION){
            Usuario usuarioSeleccionado = tabla.verUsuarioPorFila(fila);
            String resultado = gu.borrarUsuario(usuarioSeleccionado);
            if(resultado.equals(IGestorUsuarios.EXITO))
                this.mostrarUsuariosBuscados();
            else
                JOptionPane.showMessageDialog(this.ventana, resultado, TITULO_VENTANA, JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    /**
     * Cierra la ventana
     */
    public void btnVolverClic(ActionEvent evt) {
        ventana.dispose();
    }

    @Override
    /**
     * Consigue el texto en la barra de busqueda y actualiza la tabla 
     * para mostrar los productos con descripcion coincidente
     * Cuando la barra esta vacía, refresca la tabla para mostrar modificaciones
     */
    public void txtApellidoPresionarEnter(KeyEvent evt) {
        if(evt.getKeyCode()==KeyEvent.VK_ENTER)
            this.mostrarUsuariosBuscados();
    }
}
