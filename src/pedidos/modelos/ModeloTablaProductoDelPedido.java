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
 * @author MARYPAZ
 */
public class ModeloTablaProductoDelPedido extends AbstractTableModel {
    private List<ProductoDelPedido> productosDelPedido=new ArrayList<>();

    /**
     * Crea una nueva instancia del modelo de tabla a partir de la lista de ítems del pedido.
     * @param productosDelPedido la lista a mostrar en la tabla.
     */
    public ModeloTablaProductoDelPedido(List<ProductoDelPedido> productosDelPedido) {
        if(productosDelPedido!=null){
            this.productosDelPedido = productosDelPedido;
        }
    }
    
    /**
     * Notifica a la vista que los datos en la lista cambiaron para refrescar el contenido de la tabla.
     */
    public void refrescar(){
        fireTableDataChanged();
    }
    
    /**
     * Devuelve el ítem del pedido ubicado en la fila especificada en la tabla.
     * @param fila el índice de la fila seleccionada.
     * @return el producto del pedido correspondiente a la fila o null si el índice está fuera de rango.
     */
    public ProductoDelPedido verProductoDelPedidoPorFila (int fila){
        if(fila < 0 || fila >=productosDelPedido.size())
           return null;
       return productosDelPedido.get(fila);
    }
    
    @Override
    public int getRowCount() {
        return productosDelPedido.size();
    }

    @Override
    public int getColumnCount() {
        return 2;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ProductoDelPedido item = productosDelPedido.get(rowIndex);
        switch (columnIndex) {
            case 0: return item.verUnProducto();
            default: return item.verCantidad();
        }
    }
    
    @Override
    public String getColumnName(int column) {
        switch (column) {
            case 0: return "Producto";
            default: return "Cantidad";
        }
    }  
    
}
