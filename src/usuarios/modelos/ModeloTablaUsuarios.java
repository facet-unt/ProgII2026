/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.modelos;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author user
 */
public class ModeloTablaUsuarios extends AbstractTableModel {
    private static final String[] COLUMNAS = {"Correo", "Apellido", "Nombre", "Perfil"};
    private List<Usuario> usuarios = new ArrayList<>();

    public ModeloTablaUsuarios(List<Usuario> usuarios) {
        if (usuarios != null) {
            this.usuarios = usuarios;
        }
    }

    public void actualizar(List<Usuario> usuarios) {
        this.usuarios = (usuarios != null) ? usuarios : new ArrayList<>();
        fireTableDataChanged();
    }

    public Usuario verUsuario(int fila) {
        if (fila >= 0 && fila < usuarios.size()) {
            return usuarios.get(fila);
        }
        return null;
    }

    @Override
    public int getRowCount() {
        return usuarios.size();
    }

    @Override
    public int getColumnCount() {
        return COLUMNAS.length;
    }

    @Override
    public String getColumnName(int column) {
        return COLUMNAS[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Usuario u = usuarios.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return u.verCorreo();
            case 1:
                return u.verApellido();
            case 2:
                return u.verNombre();
            case 3:
                if (u instanceof Empleado) {
                    return "Empleado";
                }
                if (u instanceof Encargado) {
                    return "Encargado";
                }
                return "Cliente";
            default:
                return null;
        }
    }
}
