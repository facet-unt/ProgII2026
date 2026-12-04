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
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import usuarios.modelos.GestorUsuarios;
import usuarios.modelos.ModeloTablaUsuarios;
import usuarios.modelos.Usuario;
import usuarios.vistas.VentanaUsuarios;

/**
 *
 * @author Arebalo
 */
public class ControladorUsuarios implements IControladorUsuarios{
    private VentanaUsuarios ventana;
    private ModeloTablaUsuarios modeloTabla;

    public ControladorUsuarios(Frame ventanaPadre) {
        this.ventana = new VentanaUsuarios(ventanaPadre, this);
        this.ventana.setTitle(TITULO_VENTANA);

        IGestorUsuarios gu = GestorUsuarios.instanciar();
        this.modeloTabla = new ModeloTablaUsuarios(gu.verUsuarios());
        this.ventana.verTablaUsuarios().setModel(this.modeloTabla);
        this.ventana.verTablaUsuarios().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setVisible(true);
    }

    private void refrescarTabla() {
        IGestorUsuarios gu = GestorUsuarios.instanciar();
        String filtro = this.ventana.verTxtApellido().getText();
        List<Usuario> lista = gu.buscarUsuarios(filtro);
        this.modeloTabla.actualizar(lista);
    }

    private Usuario obtenerUsuarioSeleccionado() {
        int fila = this.ventana.verTablaUsuarios().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un usuario", TITULO_VENTANA, JOptionPane.WARNING_MESSAGE);
            return null;
        }
        return this.modeloTabla.verUsuario(fila);
    }

    @Override
    public void btnBuscarClic(ActionEvent evt) {
        this.refrescarTabla();
    }

    @Override
    public void txtApellidoPresionarEnter(KeyEvent evt) {
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            this.refrescarTabla();
        }
    }

    @Override
    public void btnNuevoClic(ActionEvent evt) {
        IControladorAMUsuario camu = new ControladorAMUsuario(this.ventana, null);
        this.refrescarTabla();
    }

    @Override
    public void btnModificarClic(ActionEvent evt) {
        Usuario seleccionado = this.obtenerUsuarioSeleccionado();
        if (seleccionado != null) {
            IControladorAMUsuario camu = new ControladorAMUsuario(this.ventana, seleccionado);
            this.refrescarTabla();
        }
    }

    @Override
    public void btnBorrarClic(ActionEvent evt) {
        Usuario seleccionado = this.obtenerUsuarioSeleccionado();
        if (seleccionado != null) {
            int opcion = JOptionPane.showConfirmDialog(
                    this.ventana,
                    MENSAJE_CONFIRMACION,
                    TITULO_VENTANA,
                    JOptionPane.YES_NO_OPTION
            );
            if (opcion == JOptionPane.YES_OPTION) {
                IGestorUsuarios gu = GestorUsuarios.instanciar();
                String resultado = gu.borrarUsuario(seleccionado);
                JOptionPane.showMessageDialog(this.ventana, resultado, TITULO_VENTANA, JOptionPane.INFORMATION_MESSAGE);
                this.refrescarTabla();
            }
        }
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }
    
}
