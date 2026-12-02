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
 * @author foxeen
 */
public class ModeloTablaUsuarios extends AbstractTableModel{
    private final String[] columnas = {"Correo", "Apellido", "Nombre", "Perfil"};
    private List<Usuario> usuarios = new ArrayList<>();
    private final IGestorUsuarios gu = GestorUsuarios.instanciar();

    @Override
    public int getRowCount() {
       return this.usuarios.size();
    }

    @Override
    public int getColumnCount() {
        return 4;
    }
    
    @Override
    public String getColumnName(int columna) {
        return this.columnas[columna];
    }
    @Override
    public Object getValueAt(int indfila, int indcolumna) {
       Usuario u = this.usuarios.get(indfila);
       switch(indcolumna){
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
    
     public Usuario verUsuario(int fila) {
        return this.usuarios.get(fila);
    }
     
    public void actualizar(String apellido) {
        if (apellido == null || apellido.isBlank()) {
            this.usuarios = this.gu.verUsuarios();
        } else {
            this.usuarios = this.gu.buscarUsuarios(apellido);
        }
        this.fireTableDataChanged();
    }
}
