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
 * @author Usuario
 */
public class ProductosDelPedidoTabla extends AbstractTableModel {
        private final String[] columnas = {"Producto", "Cantidad"};
    private final List<ProductoDelPedido> productos = new ArrayList<>();

    public void verProductos(List<ProductoDelPedido> nuevosProductos) {
        this.productos.clear();
        if (nuevosProductos != null) {
            this.productos.addAll(nuevosProductos);
        }
        fireTableDataChanged();
    }

    public ProductoDelPedido asignarProducto(int rowIndex) {
        if (rowIndex >= 0 && rowIndex < this.productos.size()) {
            return this.productos.get(rowIndex);
        }
        return null;
    }

    @Override
    public int getRowCount() {
        return this.productos.size();
    }

    @Override
    public int getColumnCount() {
        return this.columnas.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ProductoDelPedido pdp = this.productos.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> pdp.verProducto().verDescripcion();
            case 1 -> pdp.verCantidad();
            default -> null;
        };
    }

    @Override
    public String getColumnName(int column) {
        return this.columnas[column];
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }
}
