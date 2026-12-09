/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.modelos;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author ramayo
 */
public class ModeloTablaProductos extends AbstractTableModel {
    private static final String[] COLUMNAS = {"Código", "Descripción", "Categoría", "Precio", "Estado"};
    private List<Producto> productos = new ArrayList<>();

    public ModeloTablaProductos(List<Producto> listaProductos) {
        if (listaProductos != null) {
            this.productos = listaProductos;
        }
    }

    public void actualizar(List<Producto> listaProductos) {
        if (listaProductos != null) {
            this.productos = listaProductos;
        } else {
            this.productos = new ArrayList<>();
        }
        fireTableDataChanged();
    }

    public Producto verProducto(int fila) {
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
        Producto p = productos.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return p.verCodigo();
            case 1:
                return p.verDescripcion();
            case 2:
                return p.verCategoria();
            case 3:
                return p.verPrecio();
            case 4:
                return p.verEstado();
            default:
                return null;
        }
    }
}
