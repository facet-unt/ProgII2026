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
 * @author Arebalo
 */
public class ModeloTablaProductos extends AbstractTableModel{
    private static final String[] COLUMNAS = {"Código", "Categoría", "Descripción", "Precio", "Estado"};
    private List<Producto> productos = new ArrayList<>();

    public ModeloTablaProductos(List<Producto> productos) {
        if (productos != null) {
            this.productos = productos;
        }
    }

    @Override
    public int getRowCount() {
        return this.productos.size();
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
        Producto p = this.productos.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return p.verCodigo();
            case 1:
                return p.verCategoria();
            case 2:
                return p.verDescripcion();
            case 3:
                return p.verPrecio();
            case 4:
                return p.verEstado();
            default:
                return "";
        }
    }

    public Producto verProducto(int fila) {
        if (fila >= 0 && fila < this.productos.size()) {
            return this.productos.get(fila);
        }
        return null;
    }

    public void actualizar(List<Producto> productos) {
        this.productos = (productos != null) ? productos : new ArrayList<>();
        this.fireTableDataChanged();
    }
    
}
