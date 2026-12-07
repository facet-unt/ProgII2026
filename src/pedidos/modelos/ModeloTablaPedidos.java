/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productos.modelos;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;



public class ModeloTablaProductos extends AbstractTableModel {
    private List<Producto> productos = new ArrayList<>();
    private final String[] columnas = {"Código", "Categoría", "Descripción", "Precio", "Estado"};

    public ModeloTablaProductos(){}
    
    public void setProductos(List<Producto> productos) {
        this.productos = productos;
        fireTableDataChanged();               // avisa a la tabla que se redibuje
    }
    
    public Producto getProducto(int fila) {
    if (fila < 0 || fila >= productos.size()) {
        return null;
    }
    return productos.get(fila);
    }
    
    @Override
    public int getRowCount(){
        return productos.size();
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
        Producto p = productos.get(fila);
        switch (col) {
            case 0: return p.verCodigo();
            case 1: return p.verCategoria();
            case 2: return p.verDescripcion();
            case 3: return p.verPrecio();
            default: return p.verEstado();
        }
    }
}