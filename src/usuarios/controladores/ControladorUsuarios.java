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
 * @author ramayo
 */
public class ControladorUsuarios implements IControladorUsuarios {
    private VentanaUsuarios ventana;
    private IGestorUsuarios gestorUsuarios;

    public ControladorUsuarios(VentanaPrincipal ventanaPadre) {
        this.gestorUsuarios = GestorUsuarios.instanciar();
        this.ventana = new VentanaUsuarios(ventanaPadre, this);
        this.ventana.cargarTabla(this.gestorUsuarios.verUsuarios());
        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setVisible(true);
    }

    @Override
    public void btnBuscarClic(ActionEvent evt) {
        String apellido = this.ventana.verTextoBusqueda();
        List<Usuario> resultado = this.gestorUsuarios.buscarUsuarios(apellido);
        this.ventana.cargarTabla(resultado);
    }

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        IControladorAMUsuario controladorAM = new ControladorAMUsuario(this.ventana, null);
        this.ventana.cargarTabla(this.gestorUsuarios.verUsuarios());
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        int fila = this.ventana.verTablaUsuarios().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un usuario para modificar", TITULO_VENTANA, JOptionPane.WARNING_MESSAGE);
            return;
        }
        ModeloTablaUsuarios modelo = (ModeloTablaUsuarios) this.ventana.verTablaUsuarios().getModel();
        Usuario usuarioSeleccionado = modelo.verUsuario(fila);
        IControladorAMUsuario controladorAM = new ControladorAMUsuario(this.ventana, usuarioSeleccionado);
        this.ventana.cargarTabla(this.gestorUsuarios.verUsuarios());
    }

    @Override
    public void btnBorrarClic(ActionEvent evt) {
        int fila = this.ventana.verTablaUsuarios().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un usuario para borrar", TITULO_VENTANA, JOptionPane.WARNING_MESSAGE);
            return;
        }
        int opcion = JOptionPane.showOptionDialog(
                this.ventana,
                MENSAJE_CONFIRMACION,
                TITULO_VENTANA,
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                new Object[]{"Si", "No"},
                "No");
        if (opcion == 0) {
            ModeloTablaUsuarios modelo = (ModeloTablaUsuarios) this.ventana.verTablaUsuarios().getModel();
            Usuario usuarioSeleccionado = modelo.verUsuario(fila);
            String resultado = this.gestorUsuarios.borrarUsuario(usuarioSeleccionado);
            JOptionPane.showMessageDialog(this.ventana, resultado, TITULO_VENTANA, JOptionPane.INFORMATION_MESSAGE);
            this.ventana.cargarTabla(this.gestorUsuarios.verUsuarios());
        }
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }

    @Override
    public void txtApellidoPresionarEnter(KeyEvent evt) {
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            btnBuscarClic(null);
        }
    }
}