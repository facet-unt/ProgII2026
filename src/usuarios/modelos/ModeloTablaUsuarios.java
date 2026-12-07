/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios.modelos;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;



public class ModeloTablaUsuarios extends AbstractTableModel {
    private List<Usuario> productos = new ArrayList<>();
    private final String[] columnas = {"Perfil", "Apellido", "Nombre", "Correo"};

    public ModeloTablaUsuarios(){}
    
    public void setUsuarios(List<Usuario> productos) {
        this.productos = productos;
        fireTableDataChanged();               // avisa a la tabla que se redibuje
    }
    
    public Usuario getUsuario(int fila) {
    if (fila < 0 || fila >= productos.size()) {
        return null;
    }
    return productos.get(fila);
    }
    
    @Override
    public int getRowCount(){
        return productos.size();
    }
    @Override
    public int getColumnCount() {
        return columnas.length; 
    }
    @Override
    public String getColumnName(int c) {
        return columnas[c];
    }

    @Override
    public Object getValueAt(int fila, int col) {
        Usuario u = productos.get(fila);
        return switch (col) {
            case 0 -> u.verPerfil();
            case 1 -> u.verApellido();
            case 2 -> u.verNombre();
            default -> u.verCorreo();
        };
    }
}