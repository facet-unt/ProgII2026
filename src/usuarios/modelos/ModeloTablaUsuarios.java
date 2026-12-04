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
 * @author Arebalo
 */
public class ModeloTablaUsuarios extends AbstractTableModel{
    private static final String[] COLUMNAS = {"Correo", "Apellido", "Nombre", "Perfil"};
    private List<Usuario> usuarios = new ArrayList<>();

    public ModeloTablaUsuarios(List<Usuario> usuarios) {
        if (usuarios != null) {
            this.usuarios = usuarios;
        }
    }
    @Override
    public int getRowCount() {
        return this.usuarios.size();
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
        Usuario u = this.usuarios.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return u.verCorreo();
            case 1:
                return u.verApellido();
            case 2:
                return u.verNombre();
            case 3:
                if (u instanceof Cliente) return Perfil.CLIENTE;
                if (u instanceof Empleado) return Perfil.EMPLEADO;
                if (u instanceof Encargado) return Perfil.ENCARGADO;
                return "";
            default:
                return "";
        }
    }

    public Usuario verUsuario(int fila) {
        if (fila >= 0 && fila < this.usuarios.size()) {
            return this.usuarios.get(fila);
        }
        return null;
    }

    public void actualizar(List<Usuario> usuarios) {
        this.usuarios = (usuarios != null) ? usuarios : new ArrayList<>();
        this.fireTableDataChanged();
    }
    
}
