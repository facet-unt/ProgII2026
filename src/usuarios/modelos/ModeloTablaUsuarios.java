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
 *
 * @author LUCRECIA
 */
public class ModeloTablaUsuarios extends AbstractTableModel{
    private IGestorUsuarios gu;
    private List<Usuario> usuarios =new ArrayList<>();

    public ModeloTablaUsuarios(IGestorUsuarios gu) {
        this.gu = gu;
        usuarios = gu.verUsuarios();
    }
    
    /**
     * Actualiza la tabla para mostrar los usuarios contenidos en el
     * List recibido
     * @param usuariosBuscados 
     */
    public void usuariosBuscados(List<Usuario> usuariosBuscados){
        this.usuarios = usuariosBuscados;
        fireTableDataChanged();
    }
    
    /**
     * Recibe la posicion de una fila y devuelve el usuario
     * ubicado en esa fila
     * @param fila
     * @return Usuario en la fila especificada 
     */
    public Usuario verUsuarioPorFila (int fila){
        if(fila<0 || fila>=usuarios.size())
            return null;
        String correo = (String)this.getValueAt(fila, 2);
        return gu.obtenerUsuario(correo);
    }
    
    @Override
    public int getRowCount() {
        return usuarios.size();
    }

    @Override
    public int getColumnCount() {
        return 5;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Usuario u = usuarios.get(rowIndex);
        switch (columnIndex) {
            case 0: return u.verApellido();
            case 1: return u.verNombre();
            case 2: return u.verCorreo();
            case 3: return u.verClave();
            default:
                if(u instanceof Cliente) return "Cliente";
                if(u instanceof Encargado) return "Encargado";
                else return "Empleado";
        }
    }
    
    @Override
    public String getColumnName(int column) {
        switch (column) {
            case 0: return "Apellido";
            case 1: return "Nombre";
            case 2: return "Correo";
            case 3: return "Clave";
            default: return "Tipo";
        }
    }
    
    
    
}
