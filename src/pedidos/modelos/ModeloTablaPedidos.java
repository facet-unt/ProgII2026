/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author ramir
 */
public class ModeloTablaPedidos extends AbstractTableModel {
    private static final String[] COLUMNAS = {"Numero", "Fecha", "Hora", "Cliente", "Estado"};
    private List<Pedido> pedido = new ArrayList<>();

    public ModeloTablaPedidos(List<Pedido> pedido) {
        if (pedido != null) {
            this.pedido = pedido;
        }
    }

    public void actualizar(List<Pedido> usuarios) {
        this.pedido = (pedido != null) ? pedido : new ArrayList<>();
        fireTableDataChanged();
    }

    public Pedido verProducto(int fila) {
        if (fila >= 0 && fila < pedido.size()) {
            return pedido.get(fila);
        }
        return null;
    }

    @Override
    public int getRowCount() {
        return pedido.size();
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
        Pedido p = pedido.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return p.verNumero();
            case 1:
                return p.verFecha();
            case 2:
                return p.verHora();
            case 3:
                return p.verCliente();
            case 4:
                return p.verEstado();
            default:
                return null;
        }
    }
}

