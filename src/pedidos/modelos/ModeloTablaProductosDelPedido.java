/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import productos.modelos.Producto;

/**
 *
 * @author Arebalo
 */
public class ModeloTablaProductosDelPedido extends AbstractTableModel{
    private static final String[] COLUMNAS = {"Producto", "Cantidad"};
    private List<ProductoDelPedido> productosDelPedido = new ArrayList<>();

    public ModeloTablaProductosDelPedido(List<ProductoDelPedido> productosDelPedido) {
        if (productosDelPedido != null) {
            this.productosDelPedido = productosDelPedido;
        }
    }

    @Override
    public int getRowCount() {
        return this.productosDelPedido.size();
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
        ProductoDelPedido pdp = this.productosDelPedido.get(rowIndex);
        switch (columnIndex) {
            case 0:
                Producto prod = pdp.verProducto();
                if (prod != null) {
                    return "[" + prod.verCodigo() + "] " + prod.verDescripcion() + " ($" + prod.verPrecio() + ")";
                }
                return "";
            case 1:
                return pdp.verCantidad();
            default:
                return "";
        }
    }

    public ProductoDelPedido verProductoDelPedido(int fila) {
        if (fila >= 0 && fila < this.productosDelPedido.size()) {
            return this.productosDelPedido.get(fila);
        }
        return null;
    }

    public void actualizar(List<ProductoDelPedido> productosDelPedido) {
        this.productosDelPedido = (productosDelPedido != null) ? productosDelPedido : new ArrayList<>();
        this.fireTableDataChanged();
    }
    
}
