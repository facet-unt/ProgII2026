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
 * @author tobias150
 */
public class ModeloTablaUsuarios extends AbstractTableModel{
    private GestorUsuarios gu = GestorUsuarios.instanciar();
    private List<Usuario> usuarios = new ArrayList<>();
    private String[] columnasTablas = {"Correo", "Apellido", "Nombre", "Perfil"};
    
    public ModeloTablaUsuarios(){
        this.actualizarTabla();
    }

    @Override
    public int getRowCount() {
        return this.usuarios.size();
    }

    @Override
    public int getColumnCount() {
        return this.columnasTablas.length;
    }

    @Override
    public Object getValueAt(int i, int j) {
        Usuario u = this.usuarios.get(i);
        
        switch(j) {
            case 0 :
                return u.verCorreo();
            case 1 :
                return u.verApellido();
            case 2 :
                return u.verNombre();
            case 3 :
                return u.verPerfil();
            default :
                return null;               
        }
    }
    
    public void actualizarTabla(){
        this.usuarios = gu.verUsuarios();
        fireTableDataChanged();
    }
    
    public void actualizarTabla(List<Usuario> lista){
        this.usuarios = lista;
        fireTableDataChanged();
    }

    @Override
    public String getColumnName(int column) {
        return columnasTablas[column]; 
    }
    
    public Usuario obtenerUsuarioSeleccionado(int fila){
        return this.usuarios.get(fila);
    }
}
