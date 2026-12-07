/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;



public class ModeloTablaPedidos extends AbstractTableModel {
    private List<Pedido> pedidos = new ArrayList<>();
    private final String[] columnas = {"Numero", "Fecha", "Hora", "Cliente", "Estado"};

    public ModeloTablaPedidos(){}
    
    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
        fireTableDataChanged();               // avisa a la tabla que se redibuje
    }
    
    public Pedido getPedido(int fila) {
    if (fila < 0 || fila >= pedidos.size()) {
        return null;
    }
    return pedidos.get(fila);
    }
    
    @Override
    public int getRowCount(){
        return pedidos.size();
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
        Pedido p = pedidos.get(fila);
        switch (col) {
            case 0: return p.verNumero();
            case 1: return p.verFechaHora().toLocalDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            case 2: return p.verFechaHora().toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm"));
            case 3: return p.verCliente();
            default: return p.verEstado();
        }
    }
}