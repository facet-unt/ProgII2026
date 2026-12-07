/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;



public class ModeloTablaProductoDelPedido extends AbstractTableModel {
    private List<ProductoDelPedido> productosDelPedido = new ArrayList<>();
    private final String[] columnas = {"Producto", "Cantidad"};

    public ModeloTablaProductoDelPedido(){}
    
    public void setProductoDelPedido(List<ProductoDelPedido> productosDelPedido) {
        this.productosDelPedido = productosDelPedido;
        fireTableDataChanged();               // avisa a la tabla que se redibuje
    }
    
    public ProductoDelPedido getProductoDelPedido(int fila) {
    if (fila < 0 || fila >= productosDelPedido.size()) {
        return null;
    }
    return productosDelPedido.get(fila);
    }
    
    @Override
    public int getRowCount(){
        return productosDelPedido.size();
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
        ProductoDelPedido p = productosDelPedido.get(fila);
        return switch (col) {
            case 0 -> p.verProducto();
            default -> p.verCantidad();
        };
    }
}