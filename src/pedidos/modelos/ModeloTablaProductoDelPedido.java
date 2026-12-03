/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidos.modelos;

import interfaces.IGestorPedidos;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import productos.modelos.Producto;

/**
 *
 * @author tinytuber2
 */
public class ModeloTablaProductoDelPedido extends AbstractTableModel{
    private final String[] columnas = {"Codigo", "Cantidad"};
    private final IGestorPedidos gp = GestorPedidos.instanciar();
    private  List<Pedido> listaPedidos;
    private List<ProductoDelPedido> listaProductos;
    
    
    public ModeloTablaProductoDelPedido (){
        this.actualizarLista();
    }
    
    //======================
    //      Metodos
    //======================
    //Actualiza la lista con los datos actuales de gestor de productos
    public void actualizarLista() {
        List<Pedido> listaActualizada = gp.verPedidos();
        this.listaPedidos = (listaActualizada != null)? new ArrayList<>(listaActualizada) : new ArrayList<>();
        fireTableDataChanged();
    }
    
    public void actualizarLista(List<ProductoDelPedido>  lp) {
        this.listaProductos = (lp != null)? new ArrayList<>(lp) : new ArrayList<>();
        fireTableDataChanged();
    }
    
    public ProductoDelPedido getProductoEnFila(int fila) {
        if (fila < 0 || fila >= listaProductos.size()) {
            return null;
        }
        return this.listaProductos.get(fila);
    }
    
    public List<ProductoDelPedido> productosLista(){
        return this.listaProductos;
    }
    //======================
    //      Overrited
    //======================
    
    @Override
    public int getRowCount() {
        return this.listaPedidos.size();
    }

    @Override
    public int getColumnCount() {
        return this.columnas.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnas[column];
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false; // Evita edición directa en la tabla si se gestionan cambios con los botones
    }
    
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ProductoDelPedido u = this.listaProductos.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> u.verProducto();
            case 1 -> u.verCantidad();
            default -> null;
        };
    }

    
}
