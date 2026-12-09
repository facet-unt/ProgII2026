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
 * Modelo de tabla que muestra los
 * {@link ProductoDelPedido productos y cantidades} asociados al pedido en
 * edición dentro de {@link pedidos.vistas.VentanaAMPedido}.
 *
 * @author tinytuber2
 */
public class ModeloTablaProductoDelPedido extends AbstractTableModel {

    private final String[] columnas = {"Producto", "Cantidad"};
    private List<ProductoDelPedido> listaProductos = new ArrayList<>();

    /**
     * Inicializa el modelo con una lista vacía de productos del pedido.
     */
    public ModeloTablaProductoDelPedido() {
    }

    //======================
    //      Metodos
    //======================
    /**
     * Reemplaza los renglones mostrados por la lista indicada y refresca la
     * tabla.
     *
     * @param lp nueva lista de {@link ProductoDelPedido} a mostrar
     */
    public void actualizarLista(List<ProductoDelPedido> lp) {
        if (lp != null) {
            this.listaProductos = new ArrayList<>(lp);
        } else {
            this.listaProductos = new ArrayList<>();
        }
        fireTableDataChanged();
    }

    /**
     * Devuelve el {@link ProductoDelPedido} ubicado en la fila indicada.
     *
     * @param fila índice de la fila en la tabla
     * @return renglón correspondiente, o {@code null} si el índice es inválido
     */
    public ProductoDelPedido getProductoEnFila(int fila) {
        if (fila < 0 || fila >= listaProductos.size()) {
            return null;
        }
        return this.listaProductos.get(fila);
    }

    /**
     * Devuelve la lista actual de {@link ProductoDelPedido} cargados en la
     * tabla.
     *
     * @return lista de renglones del pedido
     */
    public List<ProductoDelPedido> productosLista() {
        return this.listaProductos;
    }
    //======================
    //      Overrited
    //======================

    /**
     * {@inheritDoc}
     */
    @Override
    public int getRowCount() {
        return this.listaProductos.size();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getColumnCount() {
        return this.columnas.length;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getColumnName(int column) {
        return columnas[column];
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false; // Evita edición directa en la tabla si se gestionan cambios con los botones
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ProductoDelPedido u = this.listaProductos.get(rowIndex);
        return switch (columnIndex) {
            case 0 ->
                u.verProducto();
            case 1 ->
                u.verCantidad();
            default ->
                null;
        };
    }

}
