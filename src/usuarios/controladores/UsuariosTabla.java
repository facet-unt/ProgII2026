/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.controladores;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import usuarios.modelos.Usuario;

/**
 *
 * @author Usuario
 */
public class UsuariosTabla extends AbstractTableModel{
    
    private final String [] columnas = {"Codigo", "Categoria", "Descripcion", "Precio", "Estado"};
    private final List<Usuario> usuarios = new ArrayList<>(); 
    
    public void verUsuarios(List<Usuario> nuevosUsuario) {
        this.usuarios.clear();
        if (nuevosUsuario != null) {
            this.usuarios.addAll(nuevosUsuario);
        }
        fireTableDataChanged();
    }

    public Usuario asignarUsuario(int rowIndex) {
        if (rowIndex >= 0 && rowIndex < this.usuarios.size()) {
            return this.usuarios.get(rowIndex);
        }
        return null;
    }
    
    @Override
    public int getRowCount() {
       return this.usuarios.size();
    }

    @Override
    public int getColumnCount() {
       return this.columnas.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Usuario u = this.usuarios.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> u.verCorreo();
            case 1 -> u.verApellido();
            case 2 -> u.verNombre();
            case 3 -> u.verPerfil();
            default -> null;
        };
    }
    
    @Override
    public String getColumnName(int column){
        return this.columnas[column];
    }
    
    @Override
     public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }
}
