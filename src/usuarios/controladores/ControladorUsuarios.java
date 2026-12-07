/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.controladores;

import interfaces.IControladorAMUsuario;
import interfaces.IControladorUsuarios;
import interfaces.IGestorUsuarios;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import usuarios.modelos.GestorUsuarios;
import usuarios.modelos.Usuario;
import usuarios.vistas.ModeloTablaUsuarios;
import usuarios.vistas.VentanaUsuarios;

public class ControladorUsuarios implements IControladorUsuarios {

    private VentanaUsuarios ventana;
    private IGestorUsuarios gestorUsuarios;
    private ModeloTablaUsuarios modelo;    

    public ControladorUsuarios(Frame ventanaPadre) {
        gestorUsuarios = GestorUsuarios.instanciar();
        this.ventana = new VentanaUsuarios(ventanaPadre, true);
        this.ventana.asignarControlador(this);
        this.ventana.setTitle(TITULO_VENTANA);
        this.ventana.setResizable(false);
        this.modelo = new ModeloTablaUsuarios(this.gestorUsuarios.verUsuarios());
        this.ventana.asignarModeloTablaUsuarios(this.modelo);
      
        
        this.ventana.setLocationRelativeTo(null);
        this.ventana.setVisible(true);
       
    }

    @Override
    public void btnBuscarClic(ActionEvent evt) {
        String apellido = this.ventana.verApellido();
        List<Usuario> resultado = this.gestorUsuarios.buscarUsuarios(apellido);
        modelo.actualizarTabla(resultado);
    }

    @Override
    public void txtApellidoPresionarEnter(KeyEvent evt) {
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            btnBuscarClic(null);
        }
    }

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        IControladorAMUsuario controlador = new ControladorAMUsuario(this.ventana);
        btnBuscarClic(null);
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        Usuario elegido = this.ventana.obtenerUsuarioSeleccionado();
        if (elegido == null) {
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un usuario para modificar", TITULO_VENTANA, JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        IControladorAMUsuario controlador = new ControladorAMUsuario(this.ventana, elegido);
        btnBuscarClic(null);
    }

    @Override
    public void btnBorrarClic(ActionEvent evt) {
        Usuario elegido = this.ventana.obtenerUsuarioSeleccionado();
        if (elegido == null) {
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un usuario para borrar", TITULO_VENTANA, JOptionPane.WARNING_MESSAGE);
            return;
        }

        int opcion = JOptionPane.showConfirmDialog(this.ventana, MENSAJE_CONFIRMACION,TITULO_VENTANA,JOptionPane.YES_NO_OPTION);

        if (opcion == JOptionPane.YES_OPTION) {
            String resultado = this.gestorUsuarios.borrarUsuario(elegido);
            JOptionPane.showMessageDialog(this.ventana, resultado, TITULO_VENTANA, JOptionPane.INFORMATION_MESSAGE);
            btnBuscarClic(null);
        }
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }
}