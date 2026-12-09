/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.modelos;

import interfaces.IGestorUsuarios;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 * Modelo de tabla que gestiona y muestra los {@link Usuario usuarios}
 * registrados en {@link usuarios.vistas.VentanaUsuarios}, permitiendo filtrar
 * por apellido.
 *
 * @author foxeen
 */
public class ModeloTablaUsuarios extends AbstractTableModel {

    private final String[] columnas = {"Correo", "Apellido", "Nombre", "Perfil"};
    private List<Usuario> usuarios = new ArrayList<>();
    private final IGestorUsuarios gu = GestorUsuarios.instanciar();

    /**
     * {@inheritDoc}
     */
    @Override
    public int getRowCount() {
        return this.usuarios.size();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getColumnCount() {
        return 4;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getColumnName(int columna) {
        return this.columnas[columna];
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Object getValueAt(int indfila, int indcolumna) {
        Usuario u = this.usuarios.get(indfila);
        switch (indcolumna) {
            case 0 -> {
                return u.verCorreo();
            }
            case 1 -> {
                return u.verApellido();
            }
            case 2 -> {
                return u.verNombre();
            }
            case 3 -> {
                return u.verPerfil();
            }
        }
        return "";
    }

    /**
     * Devuelve el {@link Usuario} ubicado en la fila indicada.
     *
     * @param fila índice de la fila en la tabla
     * @return usuario correspondiente a esa fila
     */
    public Usuario verUsuario(int fila) {
        return this.usuarios.get(fila);
    }

    /**
     * Actualiza el listado de usuarios filtrando por apellido o mostrando todos
     * si es {@code null} o vacío.
     *
     * @param apellido texto de búsqueda por apellido, o {@code null} para
     * listar todos
     */
    public void actualizar(String apellido) {
        if (apellido == null || apellido.isBlank()) {
            this.usuarios = this.gu.verUsuarios();
        } else {
            this.usuarios = this.gu.buscarUsuarios(apellido);
        }
        this.fireTableDataChanged();
    }
}
