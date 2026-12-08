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
    private IGestorUsuarios gestorUsuarios;
    private List<Usuario> usuarios =new ArrayList<>();

    /**
     * Crea una nueva instancia del modelo de tabla cargando todos los usuarios
     * registrados desde el gestor.
     * @param gestorUsuarios el gestor de usuarios del cual se obtienen los datos.
     */
    public ModeloTablaUsuarios(IGestorUsuarios gestorUsuarios) {
        this.gestorUsuarios = gestorUsuarios;
        usuarios = gestorUsuarios.verUsuarios();
    }
    
    /**
     * Actualiza la tabla para mostrar los usuarios contenidos en la lista recibida
     * y notifica a la vista para refrescar los datos.
     * @param usuariosBuscados la lista de usuarios filtrados a mostrar.
     */
    public void usuariosBuscados(List<Usuario> usuariosBuscados){
        this.usuarios = usuariosBuscados;
        fireTableDataChanged();
    }
    
    /**
     * Recibe la posición de una fila y devuelve el usuario ubicado en esa fila.
     * @param fila el índice de la fila seleccionada en la tabla.
     * @return el usuario ubicado en la fila especificada, o null
     *         si el índice está fuera de rango.
     */
    public Usuario verUsuarioPorFila (int fila){
        if(fila<0 || fila>=usuarios.size())
            return null;
        String correo = (String)this.getValueAt(fila, 2);
        return gestorUsuarios.obtenerUsuario(correo);
    }
    
    @Override
    public int getRowCount() {
        return usuarios.size();
    }

    @Override
    public int getColumnCount() {
        return 4;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Usuario u = usuarios.get(rowIndex);
        switch (columnIndex) {
            case 0: return u.verApellido();
            case 1: return u.verNombre();
            case 2: return u.verCorreo();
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
            default: return "Tipo";
        }
    }
    
    
    
}
