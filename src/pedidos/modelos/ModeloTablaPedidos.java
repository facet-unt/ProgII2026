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
    private static final String[] COLUMNAS = {"Número", "Fecha", "Hora", "Cliente", "Estado"};
    private List<Pedido> pedidos = new ArrayList<>();

    public ModeloTablaPedidos(List<Pedido> listaPedidos) {
        if (listaPedidos != null) {
            this.pedidos = listaPedidos;
        }
    }

    public void actualizar(List<Pedido> listaPedidos) {
        if (listaPedidos != null) {
            this.pedidos = listaPedidos;
        } else {
            this.pedidos = new ArrayList<>();
        }
        fireTableDataChanged();
    }

    public Pedido verPedido(int fila) {
        if (fila >= 0 && fila < pedidos.size()) {
            return pedidos.get(fila);
        }
        return null;
    }

    @Override
    public int getRowCount() {
        return pedidos.size();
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
        Pedido p = pedidos.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return p.verNumero();
            case 1:
                return p.convertirFecha();
            case 2:
                return p.convertirHora();
            case 3:
                if (p.verCliente() != null) {
                    return p.verCliente().verApellido() + ", " + p.verCliente().verNombre();
                }
                return "";
            case 4:
                return p.verEstado();
            default:
                return null;
        }
    }
}
