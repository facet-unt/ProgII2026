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
 * @author tobias150
 */
public class ModeloTablaProductoDelPedido extends AbstractTableModel{
    private List<ProductoDelPedido> productosDelPedido = new ArrayList<>();
    private String[] columnasTablas = {"Producto", "Cantidad"};
    
    
    public ModeloTablaProductoDelPedido(){
        this.actualizarTabla(productosDelPedido);
    }
    
    @Override
    public int getRowCount() {
        return this.productosDelPedido.size();
    }

    @Override
    public int getColumnCount() {
        return columnasTablas.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnasTablas[column]; 
    }
      
    @Override
    public Object getValueAt(int i, int j) {
        ProductoDelPedido pdp = this.productosDelPedido.get(i);
        
        switch(j){
            case 0 :
                return pdp.verProducto().verDescripcion();
            case 1 :
                return pdp.verCantidad();
            default :
                return null;
        }
    }
    
    public ProductoDelPedido obtenerProductoDelPedido(int fila){
        return this.productosDelPedido.get(fila);
    }
    
    public void actualizarTabla(List<ProductoDelPedido> productos){
        this.productosDelPedido = productos;
        fireTableDataChanged();
    }
    
    public void actualizarTabla(){
        
    }
    
}
