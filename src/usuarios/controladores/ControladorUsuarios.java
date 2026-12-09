/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.controladores;

import usuarios.modelos.UsuariosTabla;
import interfaces.IControladorUsuarios;
import interfaces.IGestorUsuarios;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import javax.swing.JOptionPane;
import principal.vistas.VentanaPrincipal;
import usuarios.modelos.GestorUsuarios;
import usuarios.modelos.Usuario;
import usuarios.vistas.VentanaUsuarios;

/**
 *
 * @author Usuario
 */
public class ControladorUsuarios implements IControladorUsuarios {

    private final VentanaUsuarios ventana;
    private final UsuariosTabla modeloTabla = new UsuariosTabla();
    private final IGestorUsuarios gestor = GestorUsuarios.instanciar();

    public ControladorUsuarios(VentanaPrincipal ventanaPadre) {
        this.ventana = new VentanaUsuarios(ventanaPadre, this);
        this.ventana.asignarModelo(this.modeloTabla);
        this.modeloTabla.verUsuarios(gestor.verUsuarios());
        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setVisible(true);
    }

    @Override
    public void btnBuscarClic(ActionEvent evt) {
        actualizarTabla();
    }

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        new ControladorAMUsuario(this.ventana, null);
        actualizarTabla();
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        Usuario seleccionado = ventana.ObtenerUsuarios();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(ventana,
                    IGestorUsuarios.USUARIO_INEXISTENTE,
                    "ERROR",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        new ControladorAMUsuario(this.ventana, seleccionado);
        actualizarTabla();
    }

    @Override
    public void btnBorrarClic(ActionEvent evt) {
        Usuario seleccionado = ventana.ObtenerUsuarios();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(ventana,
                    IGestorUsuarios.USUARIO_INEXISTENTE,
                    "ERROR",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        int opcion = JOptionPane.showOptionDialog(ventana,
                MENSAJE_CONFIRMACION,
                TITULO_VENTANA,
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                new Object[]{"Sí", "No"},
                "No");
        if (opcion == 0) {
            String resultado = gestor.borrarUsuario(seleccionado);
            int tipoMensaje = resultado.equals(IGestorUsuarios.EXITO)
                    ? JOptionPane.INFORMATION_MESSAGE
                    : JOptionPane.ERROR_MESSAGE;
            JOptionPane.showMessageDialog(ventana, resultado, TITULO_VENTANA, tipoMensaje);
            actualizarTabla();
        }
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        ventana.dispose();
    }

    @Override
    public void txtApellidoPresionarEnter(KeyEvent evt) {
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            actualizarTabla();
        }
    }

    private void actualizarTabla() {
        String filtro = ventana.verApellidoBuscado();
        modeloTabla.verUsuarios(gestor.buscarUsuarios(filtro));
    }
}
