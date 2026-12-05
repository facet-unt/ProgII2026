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
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import usuarios.modelos.Empleado;
import usuarios.modelos.Encargado;
import usuarios.modelos.GestorUsuarios;
import usuarios.modelos.Perfil;
import usuarios.modelos.Usuario;
import usuarios.vistas.VentanaUsuarios;

public class ControladorUsuarios implements IControladorUsuarios {

    private VentanaUsuarios ventana;
    private IGestorUsuarios gestorUsuarios;
    private DefaultTableModel modeloTabla;
    private List<Usuario> usuariosEnTabla;

    public ControladorUsuarios(Frame ventanaPadre) {
        this.gestorUsuarios = GestorUsuarios.instanciar();
        this.usuariosEnTabla = new ArrayList<>();

        this.ventana = new VentanaUsuarios(ventanaPadre, true);
        this.ventana.asignarControlador(this);
        this.ventana.setTitle(TITULO_VENTANA);
        this.ventana.setResizable(false);

        configurarTabla();
        cargarTabla(this.gestorUsuarios.verUsuarios());

        this.ventana.setLocationRelativeTo(ventanaPadre);
        this.ventana.setVisible(true);
    }

    private void configurarTabla() {
        String[] columnas = {"Correo", "Apellido", "Nombre", "Perfil"};
        this.modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        this.ventana.verTablaUsuarios().setModel(this.modeloTabla);
        this.ventana.verTablaUsuarios().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    private void cargarTabla(List<Usuario> lista) {
        this.modeloTabla.setRowCount(0);
        this.usuariosEnTabla.clear();

        if (lista != null) {
            for (Usuario u : lista) {
                this.usuariosEnTabla.add(u);
                Object[] fila = {
                    u.verCorreo(),
                    u.verApellido(),
                    u.verNombre(),
                    obtenerPerfilTexto(u)
                };
                this.modeloTabla.addRow(fila);
            }
        }
    }

    private String obtenerPerfilTexto(Usuario u) {
        if (u instanceof Empleado) {
            return Perfil.EMPLEADO.toString();
        } else if (u instanceof Encargado) {
            return Perfil.ENCARGADO.toString();
        }
        return Perfil.CLIENTE.toString();
    }

    @Override
    public void btnBuscarClic(ActionEvent evt) {
        String apellido = this.ventana.verApellido();
        List<Usuario> resultado = this.gestorUsuarios.buscarUsuarios(apellido);
        cargarTabla(resultado);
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
        int fila = this.ventana.verTablaUsuarios().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un usuario para modificar", TITULO_VENTANA, JOptionPane.WARNING_MESSAGE);
            return;
        }
        Usuario seleccionado = this.usuariosEnTabla.get(fila);
        IControladorAMUsuario controlador = new ControladorAMUsuario(this.ventana, seleccionado);
        btnBuscarClic(null);
    }

    @Override
    public void btnBorrarClic(ActionEvent evt) {
        int fila = this.ventana.verTablaUsuarios().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this.ventana, "Debe seleccionar un usuario para borrar", TITULO_VENTANA, JOptionPane.WARNING_MESSAGE);
            return;
        }

        int opcion = JOptionPane.showConfirmDialog(
                this.ventana,
                MENSAJE_CONFIRMACION,
                TITULO_VENTANA,
                JOptionPane.YES_NO_OPTION);

        if (opcion == JOptionPane.YES_OPTION) {
            Usuario seleccionado = this.usuariosEnTabla.get(fila);
            String resultado = this.gestorUsuarios.borrarUsuario(seleccionado);
            JOptionPane.showMessageDialog(this.ventana, resultado, TITULO_VENTANA, JOptionPane.INFORMATION_MESSAGE);
            btnBuscarClic(null);
        }
    }

    @Override
    public void btnVolverClic(ActionEvent evt) {
        this.ventana.dispose();
    }
}