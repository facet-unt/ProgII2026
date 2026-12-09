package productos.modelos;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import interfaces.IGestorProductos;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 * Modelo de tabla que gestiona y muestra los {@link Producto productos} del
 * menú en {@link productos.vistas.VentanaProductos}.
 *
 * @author tinytuber2
 */
public final class ModeloTablaProductos extends AbstractTableModel {

    private final String[] columnas = {"Codigo", "Descripcion", "Categoria", "Estado", "Precio"};
    private final IGestorProductos gp = GestorProductos.instanciar();
    private List<Producto> listaProductos;

    /**
     * Inicializa el modelo cargando el menú actual de productos.
     */
    public ModeloTablaProductos() {
        this.actualizarLista();
    }

    //======================
    //      Metodos
    //======================
    /**
     * Recarga la tabla con el menú completo desde {@link GestorProductos}.
     */
    public void actualizarLista() {
        List<Producto> listaActualizada = gp.menu();
        this.listaProductos = (listaActualizada != null) ? new ArrayList<>(listaActualizada) : new ArrayList<>();
        fireTableDataChanged();
    }

    /**
     * Reemplaza los productos mostrados por la lista indicada y refresca la
     * tabla.
     *
     * @param lp nueva lista de {@link Producto productos} a mostrar
     */
    public void actualizarLista(List<Producto> lp) {
        this.listaProductos = (lp != null) ? new ArrayList<>(lp) : new ArrayList<>();
        fireTableDataChanged();
    }

    /**
     * Devuelve el {@link Producto} ubicado en la fila indicada.
     *
     * @param fila índice de la fila en la tabla
     * @return producto correspondiente, o {@code null} si el índice es inválido
     */
    public Producto getProductoEnFila(int fila) {
        if (fila < 0 || fila >= listaProductos.size()) {
            return null;
        }
        return this.listaProductos.get(fila);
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
        Producto u = listaProductos.get(rowIndex);
        return switch (columnIndex) {
            case 0 ->
                u.verCodigo();
            case 1 ->
                u.verDescripcion();
            case 2 ->
                u.verCategoria();
            case 3 ->
                u.verEstado();
            case 4 ->
                u.verPrecio();
            default ->
                null;
        };
    }
}
