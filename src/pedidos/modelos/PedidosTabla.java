/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import usuarios.controladores.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import usuarios.modelos.Usuario;

/**
 *
 * @author Usuario
 */
public class PedidosTabla extends AbstractTableModel{
    
    private final String [] columnas = {"Número", "Fecha", "Hora", "Cliente", "Estado"};
    private final List<Pedido> pedidos = new ArrayList<>(); 
    
    public void verUsuarios(List<Pedido> nuevoPedido) {
        this.pedidos.clear();
        if (nuevoPedido != null) {
            this.pedidos.addAll(nuevoPedido);
        }
        fireTableDataChanged();
    }

    public Pedido asignarUsuario(int rowIndex) {
        if (rowIndex >= 0 && rowIndex < this.pedidos.size()) {
            return this.pedidos.get(rowIndex);
        }
        return null;
    }
    
    @Override
    public int getRowCount() {
       return this.pedidos.size();
    }

    @Override
    public int getColumnCount() {
       return this.columnas.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Pedido p = this.pedidos.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> p.verNumero();
            case 1 -> p.verFecha();
            case 2 -> p.verHora();
            case 3 -> p.verCliente();
            case 4 -> p.verEstado();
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
