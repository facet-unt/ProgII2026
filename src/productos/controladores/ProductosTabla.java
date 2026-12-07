/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.controladores;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import productos.modelos.Producto;

/**
 *
 * @author Usuario
 */
public class ProductosTabla extends AbstractTableModel{
    
    private final String [] columnas = {"Codigo", "Categoria", "Descripcion", "Precio", "Estado"};
    private final List<Producto> prods = new ArrayList<>(); 
    
    public void verProductos(List<Producto> nuevosProductos) {
        this.prods.clear();
        if (nuevosProductos != null) {
            this.prods.addAll(nuevosProductos);
        }
        fireTableDataChanged();
    }

    public Producto asignarProductos(int rowIndex) {
        if (rowIndex >= 0 && rowIndex < this.prods.size()) {
            return this.prods.get(rowIndex);
        }
        return null;
    }
    
    @Override
    public int getRowCount() {
       return this.prods.size();
    }

    @Override
    public int getColumnCount() {
       return this.columnas.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Producto u = this.prods.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> u.verCodigo();
            case 1 -> u.verCategoria();
            case 2 -> u.verDescripcion();
            case 3 -> u.verPrecio();
            case 4 -> u.verEstado();
            default -> null;
        };
    }
    
    @Override
    public String getColumnName(int column){
        return this.columnas[column];
    }
    
    @Override
     public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }
}
