/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.controladores;

import interfaces.IControladorUsuarios;
import interfaces.IGestorUsuarios;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import javax.swing.JOptionPane;
import usuarios.modelos.GestorUsuarios;
import usuarios.modelos.ModeloTablaUsuarios;
import usuarios.modelos.Usuario;
import usuarios.vistas.VentanaUsuarios;

/**
 * Controlador encargado de gestionar la {@link VentanaUsuarios} y coordinar las
 * operaciones de búsqueda, alta, modificación y baja de usuarios.
 *
 * @author foxeen
 */
public class ControladorUsuarios implements IControladorUsuarios {

    private VentanaUsuarios ventanaUsuarios;
    private ModeloTablaUsuarios modeloTabla;
    private IGestorUsuarios gu = GestorUsuarios.instanciar();

    /**
     * Inicializa la {@link VentanaUsuarios} con su {@link ModeloTablaUsuarios}
     * y la muestra centrada respecto a la ventana padre.
     *
     * @param ventanaPadre ventana principal desde la cual se abre el diálogo
     */
    public ControladorUsuarios(Frame ventanaPadre) {
        this.ventanaUsuarios = new VentanaUsuarios(ventanaPadre, this);
        this.modeloTabla = new ModeloTablaUsuarios();
        this.ventanaUsuarios.verTablaUsuarios().setModel(modeloTabla);
        this.modeloTabla.actualizar(null);

        ventanaUsuarios.setTitle(TITULO_VENTANA);
        ventanaUsuarios.setLocationRelativeTo(ventanaPadre);
        ventanaUsuarios.setVisible(true);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnBuscarClic(ActionEvent evt) {
        String apellido = this.ventanaUsuarios.verTxtApellido().getText().trim();
        this.modeloTabla.actualizar(apellido);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnNuevoClic(ActionEvent evt) {
        new ControladorAMUsuario(this.ventanaUsuarios, null);
        this.modeloTabla.actualizar(null);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnModificarClic(ActionEvent evt) {
        int fila = this.ventanaUsuarios.verTablaUsuarios().getSelectedRow();
        if (fila != -1) {
            Usuario u = this.modeloTabla.verUsuario(fila);
            new ControladorAMUsuario(this.ventanaUsuarios, u);
            this.modeloTabla.actualizar(null);
        } else {
            JOptionPane.showMessageDialog(ventanaUsuarios, "Selecciona una fila Antes de Continuar ", "Ninguna Fila Seleccionada", JOptionPane.ERROR_MESSAGE);
        }

    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnBorrarClic(ActionEvent evt) {
        int fila = this.ventanaUsuarios.verTablaUsuarios().getSelectedRow();
        if (fila != -1) {
            int opcion = JOptionPane.showConfirmDialog(
                    this.ventanaUsuarios,
                    MENSAJE_CONFIRMACION,
                    TITULO_VENTANA,
                    JOptionPane.YES_NO_OPTION
            );
            if (opcion == JOptionPane.YES_OPTION) {
                Usuario u = this.modeloTabla.verUsuario(fila);
                String resultado = this.gu.borrarUsuario(u);
                if (!resultado.equals(IGestorUsuarios.EXITO)) {
                    JOptionPane.showMessageDialog(this.ventanaUsuarios, resultado, TITULO_VENTANA, JOptionPane.ERROR_MESSAGE);
                }
                this.ventanaUsuarios.verTxtApellido().setText("");
                this.modeloTabla.actualizar(null);
            }
        } else {
            JOptionPane.showMessageDialog(ventanaUsuarios, "Selecciona una fila Antes de Continuar ", "Ninguna Fila Seleccionada", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventanaUsuarios.dispose();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void txtApellidoPresionarEnter(KeyEvent evt) {
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            this.btnBuscarClic(null);
        }
    }

}
