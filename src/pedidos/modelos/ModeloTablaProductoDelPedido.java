/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import pedidos.modelos.ProductoDelPedido;

public class ModeloTablaProductoDelPedido extends AbstractTableModel {

    private List<ProductoDelPedido> productos;
    private final List<String> columnas = new ArrayList<>();

    public ModeloTablaProductoDelPedido(List<ProductoDelPedido> productos) {
        this.productos = productos != null ? productos : new ArrayList<>();
        columnas.add("Producto");
        columnas.add("Cantidad");
    }

    @Override
    public int getRowCount() {
        return this.productos.size();
    }

    @Override
    public int getColumnCount() {
        return this.columnas.size();
    }

    @Override
    public String getColumnName(int columna) {
        return this.columnas.get(columna);
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        ProductoDelPedido pdp = this.productos.get(fila);
        return switch (columna) {
            case 0 ->
                pdp.verProducto();
            case 1 ->
                pdp.verCantidad();
            default ->
                throw new IndexOutOfBoundsException("La columna " + columna + " no existe");
        };
    }

    @Override
    public boolean isCellEditable(int fila, int columna) {
        return false;
    }

    /**
     * Obtiene un producto del pedido.
     * @param fila
     * @return 
     */
    public ProductoDelPedido obtenerProductoDelPedido(int fila) {
        return this.productos.get(fila);
    }

    /**
     * Actualiza la tabla desoues de realizar cambios sobre la misma.
     * @param productos 
     */
    public void actualizarTabla(List<ProductoDelPedido> productos) {
        this.productos = productos != null ? productos : new ArrayList<>();
        fireTableDataChanged();
    }
}
