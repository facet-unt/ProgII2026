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
 * @author user
 */
public class ModeloTablaProductosDelPedido extends AbstractTableModel {
    private static final String[] COLUMNAS = {"Producto", "Cantidad"};
    private List<ProductoDelPedido> productos = new ArrayList<>();

    public ModeloTablaProductosDelPedido(List<ProductoDelPedido> listaProductos) {
        if (listaProductos != null) {
            this.productos = listaProductos;
        }
    }

    public void actualizar(List<ProductoDelPedido> listaProductos) {
        if (listaProductos != null) {
            this.productos = listaProductos;
        } else {
            this.productos = new ArrayList<>();
        }
        fireTableDataChanged();
    }

    public ProductoDelPedido verProductoDelPedido(int fila) {
        if (fila >= 0 && fila < productos.size()) {
            return productos.get(fila);
        }
        return null;
    }

    @Override
    public int getRowCount() {
        return productos.size();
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
        ProductoDelPedido pdp = productos.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return pdp.verProducto().verDescripcion();
            case 1:
                return pdp.verCantidad();
            default:
                return null;
        }
    }
}
